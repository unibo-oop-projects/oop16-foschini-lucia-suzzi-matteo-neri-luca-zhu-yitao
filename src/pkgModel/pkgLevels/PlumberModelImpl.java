package src.pkgModel.pkgLevels;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.Player;

/**
 * Model class for the game.
 * 
 * 
 *
 */
public class PlumberModelImpl extends java.util.Observable implements PlumberModel {
    private boolean isACustomLevel;

    private int nMosse, contDefaultTube;

    private int currentLevel;
    private int currentLevelScore;
    private int currentLvlMinScore;
    private boolean isSolutionTesting, scoreSaved;
    private int nextLine;

    private int nextColumn;
    private boolean error;
    private int lastOutput = -1;
    private int nextInput = 2;

    private boolean correctT = true;
    private int righe, colonne;
    private final Map<Pair<JButton, Pipe>, Pair<Integer, Integer>> sol2 = new HashMap<>(); // contiene
    // tutti
    // i
    // bottoni
    // della
    // griglia

    private final Map<JButton, Pipe> test = new HashMap<>(); // contiene il bottone
                                                       // con il
    // rispettivo tubo

    private final Map<Pair<Pair<String, Integer>, Pair<Integer, Integer>>, Pair<Integer, Integer>> readedSolution = new HashMap<>(); // contiene
    // le
    // soluzioni
    // lette
    // dal
    // file

    private final Map<Pair<Pipe, Integer>, Pair<Integer, Integer>> testRead = new HashMap<>();

    // Map<Pair<JButton,Pipe>, Pair<Integer,Integer>> customMap = new
    // HashMap<>();
    // private List<PipeImpl> allTubes = new ArrayList<>();
    private final List<JButton> pressedButtons = new ArrayList<>();
    private final File logInFile = new File(
            System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
    private final File scoreFile = new File(
            System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
    private JButton btnToChange;
    private ImageIcon img;

    private int x;
    private int y;
    private int joptionResult;
    private final Player pl;
    private int curr;
    private final GameLevelImpl gameLev;
    private CustomGameLevelCreator customG;
    private final PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();

    /**
     * Standard levels constructor.
     * 
     * @param glvl
     *            game level view
     * @param i
     *            current level index
     */
    public PlumberModelImpl(final GameLevelImpl glvl, final int i) {
        // TODO Auto-generated constructor stub
        gameLev = glvl;
        pl = PlumberControllerImpl.getControllerInstance().getPlayer();
        this.curr = i;

    }

    /**
     * Class constructor.
     * 
     * @param g
     *            level creator window
     * @param i
     *            level creator counter
     * @param r
     *            lines
     * @param c
     *            columns
     */
    public PlumberModelImpl(final CustomGameLevelCreator g, final int i, final int r, final int c) {

        customG = g;
        pl = PlumberControllerImpl.getControllerInstance().getPlayer();
        gameLev = customG;
        isACustomLevel = true;
        this.righe = r;
        this.colonne = c;
        this.curr = i;

    }

    /**
     * Get the current level.
     * 
     * @return current level
     */
    public GameLevel getGameLev() {
        return this.gameLev;
    }

    @Override
    public void saveUserInfo() {

        String readed, name, newString = "";
        final String newL = new String("" + pl.getLevel());
        String[] line;

        final File temp = new File(
                System.getProperty("user.dir") + System.getProperty("file.separator") + "tempLogin.txt");

        try (FileWriter fr = new FileWriter(temp); BufferedWriter bfw = new BufferedWriter(fr)) {

            final FileReader read = new FileReader(logInFile);
            final BufferedReader br = new BufferedReader(read);
            while ((readed = br.readLine()) != null) {

                line = readed.split(" ");
                name = line[1];
                final int oldScore = Integer.parseInt(line[3]);
                int index;

                index = readed.indexOf(line[0]);
                if (name.equals(pl.getName())) {

                    if (currentLevelScore > oldScore) {
                        newString = newL + readed.substring(index + 1, readed.length() - line[3].length())
                                + currentLevelScore;
                    } else {

                        newString = newL + readed.substring(index + 1, readed.length());
                    }

                    bfw.write(newString);
                    bfw.newLine();

                } else {
                    bfw.write(readed);
                    bfw.newLine();
                }
            }
            br.close();
            logInFile.delete();

        } catch (final IOException e) {

            e.printStackTrace();
        }
        temp.renameTo(logInFile);
        scoreSaved = true;

    }

    @Override
    public boolean isALvlNumber(final String s) {
        boolean isLevel = false;
        final String[] splitted = s.split(" ");
        if (splitted.length == 1) {
            isLevel = true;
        }
        return isLevel;
    }

    @Override
    public int readTopTenScores(final String lNumber, final File f) {
        int counter = 0;
        int minScore = 0;
        int tempScore;
        String readedString;
        String[] line;
        String levelNumber = lNumber;
        boolean readCompleted = false;
        if (gameLev.isCustom()) {
            levelNumber = "C" + levelNumber;
        }
        try (FileReader fr = new FileReader(f); BufferedReader bfw = new BufferedReader(fr)) {

            while (!readCompleted && (readedString = bfw.readLine()) != null) {

                if (isALvlNumber(readedString) && readedString.equals(levelNumber)) {
                    while ((readedString = bfw.readLine()) != null && !isALvlNumber(readedString)) {
                        line = readedString.split(" ");
                        tempScore = Integer.parseInt(line[1]);
                        if (minScore == 0) {
                            minScore = tempScore;
                        } else if (tempScore < minScore) {
                            minScore = tempScore;
                        }

                        counter++;

                    }
                    readCompleted = true;
                }

            }

        } catch (final FileNotFoundException e) {

            e.printStackTrace();
        } catch (final IOException e) {

            e.printStackTrace();
        }

        this.currentLvlMinScore = minScore;
        return counter;
    }

    @Override
    public void saveLevelsScores() {

        final int numberOfPlayer = readTopTenScores(this.currentLevel + "", scoreFile);
        String readed, newString = "";
        String[] line = null;
        boolean insertedScore = false;
        final File temp = new File(
                System.getProperty("user.dir") + System.getProperty("file.separator") + "tmpScore.txt");
        if (numberOfPlayer == 0) {

            try (FileWriter fr = new FileWriter(scoreFile, true); BufferedWriter bfw = new BufferedWriter(fr)) {

                if (gameLev.isCustom()) {
                    bfw.write("C" + this.currentLevel);

                } else {
                    bfw.write("" + this.currentLevel);
                }
                bfw.newLine();
                bfw.write(pl.getName() + " " + currentLevelScore);
                bfw.newLine();

            } catch (final IOException e) {
                e.printStackTrace();
            }

        } else {

            try (FileWriter fr = new FileWriter(temp); BufferedWriter bfw = new BufferedWriter(fr)) {

                final FileReader read = new FileReader(scoreFile);
                final BufferedReader br = new BufferedReader(read);

                String level = "", adaptedLevel = "";
                if (gameLev.isCustom()) {
                    adaptedLevel = "C" + this.currentLevel;
                } else {
                    adaptedLevel = "" + this.currentLevel;
                }
                while ((readed = br.readLine()) != null) {

                    if (isALvlNumber(readed)) {
                        bfw.write(readed);
                        bfw.newLine();

                        level = readed;
                        readed = br.readLine();

                    }

                    if (level.equals(adaptedLevel)) {
                        if (readed != null) {
                            line = readed.split(" ");
                        }

                        if (numberOfPlayer < 10 && !insertedScore) {
                            newString = pl.getName() + " " + currentLevelScore;
                            bfw.write(newString);
                            bfw.newLine();
                            bfw.write(readed);
                            bfw.newLine();
                            insertedScore = true;

                        } else if (numberOfPlayer == 10) {
                            // cerca il punteggio minimo e sostituisci
                            if (Integer.parseInt(line[1]) == this.currentLvlMinScore
                                    && this.currentLevelScore > currentLvlMinScore) {
                                newString = pl.getName() + " " + currentLevelScore;
                                bfw.write(newString);
                                bfw.newLine();

                                insertedScore = true;
                            } else {
                                bfw.write(readed);
                                bfw.newLine();
                            }
                        } else {
                            bfw.write(readed);
                            bfw.newLine();
                        }

                    } else {

                        bfw.write(readed);
                        bfw.newLine();

                    }
                }

                br.close();
                scoreFile.delete();

            } catch (final IOException e) {
                e.printStackTrace();

            }

            temp.renameTo(scoreFile);
            scoreSaved = true;
        }

    }

    @Override
    public void readSolutions(final File f) {
        String style, readedString;
        int cont = 0;
        int dir, x, y;
        String[] line = null;
        boolean foundLevel = false;
        try (FileReader fr = new FileReader(f); BufferedReader bfw = new BufferedReader(fr)) {

            while (!foundLevel) {
                readedString = bfw.readLine();
                if (readedString != null) {
                    line = readedString.split(" ");
                }

                if (line.length < 4 && Integer.parseInt(line[0]) == this.curr) {

                    righe = Integer.parseInt(line[1]);
                    colonne = Integer.parseInt(line[2]);

                    foundLevel = true;
                }

            }

            while ((readedString = bfw.readLine()) != null && ((line = readedString
                    .split(" ")).length > 3)/* readedString.length()>6 */) {
                style = readedString.substring(2, 4);

                dir = Integer.parseInt(readedString.substring(0, 1));

                x = Integer.parseInt(readedString.substring(5, 6));

                y = Integer.parseInt(readedString.substring(7, 8));

                final Pair<Integer, Integer> p = new Pair<>(x, y);
                final Pair<String, Integer> p1 = new Pair<>(style, dir);
                final Pair<Pipe, Integer> tubePair = new Pair<>(gameLev.getTube(style), cont++);
                testRead.put(tubePair, p);
                readedSolution.put(new Pair<Pair<String, Integer>, Pair<Integer, Integer>>(p1, p), p);

            }

        } catch (final IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        foundLevel = false;

    }

    /**
     * Method used to set the basic configuration for buttons and panel.
     * 
     * @param index
     *            index in the image list
     * @param btnToset
     *            button to change image
     * @param gb
     *            contraint for inserting in the grid
     * @param p
     *            panel that contains the buttons
     * @param setX
     *            grid's x position
     * @param setY
     *            grid's y position
     * @param newX
     *            new dimension(width)
     * @param newY
     *            new dimension(height)
     */
    public void setLevelStartConfig(final int index, final JButton btnToset, final GridBagConstraints gb,
            final JPanel p, final int setX, final int setY, final int newX, final int newY) {
        final ImageIcon i = ImageLoaderImpl.resizeIcon(gameLev.getAllTubes().get(index).getEmptyPipe(), newX, newY);
        // btnToset.setIcon(gameLev.allTubes.get(index).getEmptyPipe());
        btnToset.setIcon(i);
        test.put(btnToset, gameLev.getAllTubes().get(index));

        sol2.put(new Pair<JButton, Pipe>(btnToset, gameLev.getAllTubes().get(index)),
                new Pair<Integer, Integer>(setX, setY));
        btnToset.addActionListener(basicButtonListener());
        btnToset.setPreferredSize(new Dimension(newX, newY));
        if (newX < 67) {
            gb.weightx = 1;
            gb.weighty = 1;
        }
        gb.fill = GridBagConstraints.REMAINDER;
        gb.gridheight = 1;
        gb.gridwidth = 1;

        gb.gridx = setY;
        gb.gridy = setX + 1;
        p.add(btnToset, gb);
    }

    @Override
    public void createLevelDesign(final int lines, final int columns, final JPanel panel, final int newX,
            final int newY) {
        final GridBagConstraints gb = new GridBagConstraints();

        JButton jb;
        for (x = 0; x < lines; x++) {

            for (y = 0; y < columns; y++) {
                gb.gridwidth = GridBagConstraints.HORIZONTAL;
                final Random r = new Random();
                jb = new JButton();
                if (readedSolution.containsValue(new Pair<Integer, Integer>(x, y))) {

                    if (readedSolution.entrySet().stream().anyMatch(z -> z.getValue().getX() == x
                            && z.getValue().getY() == y && z.getKey().getX().getX().substring(0, 1).equals("C"))) {
                        final int j = r.nextInt(4);

                        setLevelStartConfig(j, jb, gb, panel, x, y, newX, newY);

                    } else {
                        final int j = r.nextInt(2);
                        setLevelStartConfig(j + 4, jb, gb, panel, x, y, newX, newY);

                    }
                } else {

                    final int i = r.nextInt(6);
                    setLevelStartConfig(i, jb, gb, panel, x, y, newX, newY);

                }

            }
        }

    }

    @Override
    public ActionListener solutionListener() {
        // TODO Auto-generated method stub
        return (s) -> {
            if (!isACustomLevel && !(gameLev instanceof CustomGameLevelCreator)) {
                gameLev.getTimer().stop();
            }
            isSolutionTesting = true;

            if (!sol2.isEmpty()) {

                while (correctT) {

                    for (final Map.Entry<Pair<JButton, Pipe>, Pair<Integer, Integer>> t : sol2.entrySet()) {

                        if (t.getValue().getX() == nextLine && t.getValue().getY() == nextColumn && correctT) {

                            btnToChange = t.getKey().getX();

                            if ((lastOutput + t.getKey().getY().getInput() == 0
                                    || lastOutput + t.getKey().getY().getOutput() == 0)) {

                                changeButtonImages(t);
                                if (isACustomLevel) {
                                    final int tubeX = t.getValue().getX();
                                    final int tubeY = t.getValue().getY();
                                    final Pipe pipe = t.getKey().getY();
                                    final JButton bt = t.getKey().getX();
                                    final Pair<Integer, Integer> coordPair = new Pair<>(tubeX, tubeY);
                                    final Pair<JButton, Pipe> tubeSpec = new Pair<>(bt, pipe);
                                    customG.getMap().put(tubeSpec, coordPair);
                                }

                                if (lastOutput + t.getKey().getY().getOutput() == 0) {

                                    t.getKey().getY().switchIO();
                                }

                                lastOutput = t.getKey().getY().getOutput();

                                solutionSwitch();

                            } else {
                                error = true;
                            }

                        }

                    }

                    if ((nextLine == righe && nextColumn == colonne - 1)) {

                        if (!isACustomLevel) {
                            gameLev.getFinish().setIcon(ImageLoaderImpl.getLoaderInstance().getFinishImage());
                            while (contDefaultTube < testRead.size()) {
                                contDefaultTube++;
                                nMosse++;
                            }
                            currentLevelScore = (100 * (100 - gameLev.getProgressValue())) / nMosse;
                            pl.updateScore(currentLevelScore);

                            accessNextLevel("Level Completed",
                                    "Congratulazioni hai vinto, puoi passare oltre......Punteggio: "
                                            + this.currentLevelScore);
                        } else {
                            customG.getFinish().setIcon(ImageLoaderImpl.getLoaderInstance().getFinishImage());
                            JOptionPane.showMessageDialog(gameLev, "Livello completato, puoi salvare");
                            customG.getSaveButt().setEnabled(true);

                        }
                        correctT = false;
                        resetInputs();

                    }

                    if ((((nextColumn == this.colonne || nextColumn < 0 || nextLine == this.righe || nextLine < 0))
                            || error) && correctT) {

                        if (!isACustomLevel) {

                            showFailureOptions("Level failure", "Hai creato una inondazione");
                        } else {
                            //customG.getMap() = new HashMap<>();
                            customG.setNewMap();
                            JOptionPane.showMessageDialog(gameLev, "Hai creato una inondazione");
                            resetInputs();

                        }

                        correctT = false;
                    }
                }

            }

            for (final Map.Entry<Pair<JButton, Pipe>, Pair<Integer, Integer>> t : sol2.entrySet()) {

                t.getKey().getX().setIcon(t.getKey().getY().getEmptyPipe());
            }

            correctT = true;

        };

        // return fixedLevelSolution;
    }

    /**
     * Method used to change the button image and replace it with the "flowing
     * water images".
     * 
     * @param t
     *            map element that contains the button and the pipe
     */
    public void changeButtonImages(final Map.Entry<Pair<JButton, Pipe>, Pair<Integer, Integer>> t) {
        int i = 0;
        isSolutionTesting = true;
        btnToChange = t.getKey().getX();
        while (i <= 3) {

            t.getKey().getY().changeIconOnSolution(t.getKey().getY().getDir(), nextInput, i);
            img = t.getKey().getY().getImg();
            t.getKey().getX().doClick();
            try {
                Thread.sleep(100);
            } catch (final InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            i++;

        }
    }

    /**
     * Computes the next movement on the grid.
     * 
     * @param direction
     */
    public void solutionSwitch() {
        switch (lastOutput) {
        case 1:
            nextInput = 1;
            nextLine--;
            break;
        case -1:
            nextInput = 2;
            nextLine++;
            break;
        case 2:
            nextInput = 3;
            nextColumn--;
            break;
        case -2:
            nextColumn++;
            nextInput = 4;
            break;
        default:
            break;

        }
    }

    private void resetInputs() {
        isSolutionTesting = false;
        nextInput = 2;
        lastOutput = -1;
        nextLine = 0;
        nextColumn = 0;
    }

    @Override
    public void inizializeCountersStatistics() {
        // TODO Auto-generated method stub
        gameLev.setProgressValue(0);
        isSolutionTesting = false;
        error = false;
        gameLev.update("0");
        resetInputs();
        nMosse = 0;

    }

    @Override
    public ActionListener basicButtonListener() {
        // TODO Auto-generated method stub
        return (e) -> {

            // if(gameLev.timer.isRunning()){
            if (!isSolutionTesting) {
                nMosse++;

                if (!(gameLev instanceof CustomGameLevelCreator)) {
                    gameLev.update("" + nMosse);
                }

                final JButton bt = (JButton) e.getSource();

                final Pipe t = test.get(bt);
                // PipeImpl next = (PipeImpl) t.getNextTube();
                final PipeImpl next = (PipeImpl) ImageLoaderImpl.getLoaderInstance().getTube(t.getType()).getNextTube();
                if (!pressedButtons.contains(bt)) {
                    pressedButtons.add(bt);
                    contDefaultTube++;

                }

                // Pair<Integer,Integer> p = test2.get(bt);
                final Pair<Integer, Integer> p2 = sol2.get(new Pair<JButton, Pipe>(bt, t));

                try {

                    // bt.setIcon(t.getNextImg(0));
                    bt.setIcon(next.getEmptyPipe());
                    if (test.containsKey(bt)) {
                        test.remove(bt, t);
                        sol2.remove(new Pair<JButton, Pipe>(bt, t), p2);

                        test.put(bt, next);

                        sol2.put(new Pair<JButton, Pipe>(bt, next), p2);

                    }

                } catch (final Exception ex) {
                    System.out.println(ex);
                }

            } else {

                btnToChange.setIcon(img);
                SwingUtilities.updateComponentTreeUI(gameLev);

            }
        };

        // return al;
    }

    @Override
    public void checkIncreaseLevel(final Player p) {
        // TODO Auto-generated method stub
        if (curr == p.getLevel() && !isACustomLevel) {
            p.setLevel(curr + 1);
            curr++;
        } else {
            curr++;
        }

    }

    @Override
    public void accessNextLevel(final String title, final String message) {
        if (this.curr == controller.getGameWindowModel()
                .getMaxLevel(gameLev.isCustom())/* || isACustomLevel */) {
            // JOptionPane.showMessageDialog(gameLev, "Hai raggiunto il massimo
            // dei livelli, torna al menù");
            if (!scoreSaved) {
                currentLevel = this.curr;
                saveUserInfo();

                saveLevelsScores();
            }
            joptionResult = JOptionPane.showOptionDialog(gameLev, "Hai raggiunto il massimo dei livelli, torna al menù",
                    title, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null,
                    new Object[] { "Quit to menu", "Show Level Stats" }, null);

            // checkIncreaseLevel(pl);
            switch (joptionResult) {
            case 0:
                // gameLev.gm.EnableWindow();
                controller.enableView();
                // controller.getView().dispose();
                gameLev.dispose();
                break;
            case 1:
                gameLev.setEnabled(false);
                new LevelStats(this.currentLevel, gameLev.isCustom(), message, title);
                break;
            default:
                accessNextLevel(title, message);

            }

        } else {
            if (!scoreSaved) {
                currentLevel = this.curr;
                checkIncreaseLevel(pl);

                saveUserInfo();

                saveLevelsScores();
            }

            joptionResult = JOptionPane.showOptionDialog(gameLev, message, title, JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE, null, new Object[] { "Next level", "Quit to menu", "Show Level Stats" },
                    null);

            switch (joptionResult) {
            case 0:
                gameLev.dispose();
                new StandardGameLevel(this.pl, this.gameLev.getWindow(), curr, gameLev.isCustom());
                break;
            case 1:
                /* gameLev.gm.EnableWindow(); */
                gameLev.dispose();
                controller.enableView();
                // controller.getView().dispose();
                break;
            case 2:
                gameLev.setEnabled(false);
                new LevelStats(this.currentLevel, gameLev.isCustom(), message, title);
                break;
            default:
                accessNextLevel(title, message);

            }

        }

    }

    @Override
    public void showFailureOptions(final String title, final String message) {
        joptionResult = JOptionPane.showOptionDialog(gameLev, message, title, JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE, null, new Object[] { "Restart level", "Quit to menu" }, null);

        switch (joptionResult) {
        case 0:
            inizializeCountersStatistics();
            gameLev.getTimer().start();
            break;
        case 1:
            gameLev.getTimer().stop();
            controller.enableView();
            gameLev.dispose();
            break;
        default:
            showFailureOptions(title, message);

        }

    }

    @Override
    public int getLines() {
        return this.righe;
    }

    @Override
    public int getColumns() {
        return this.colonne;
    }

}
