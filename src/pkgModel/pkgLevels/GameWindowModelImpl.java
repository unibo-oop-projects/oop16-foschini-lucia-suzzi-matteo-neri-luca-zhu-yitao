package src.pkgModel.pkgLevels;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;

import javax.swing.JButton;
import javax.swing.JPanel;

import src.pkgController.GameWindowControllerImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.LogInWindow;
import src.pkgView.TutorialWindow;

/**
 * Implementation GameWindow interface.
 * 
 * 
 *
 */
public class GameWindowModelImpl extends Observable {
    private final GameWindowControllerImpl controller = GameWindowControllerImpl.getSingleton();
    private Map<JButton, Integer> levelMap = new HashMap<>();

    private final File solutionsFile = new File(
            System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
    private final File customSolutionsFile = new File(
            System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");

    private List<Integer> fixedLevelNumbers = new ArrayList<>();
    private List<Integer> customLevelNumbers = new ArrayList<>();
    private int customCounter;
    private final Player p;

    /**
     * Constructor of the class.
     * 
     * @param p1
     *            current player
     */
    public GameWindowModelImpl(final Player p1) {
        this.p = p1;
    }

    /**
     * MEthod that starts a standard level.
     * 
     * @param lvl
     *            level number
     * @param custom
     *            state if it's a custom level
     */
    public void startGameLevel(final int lvl, final boolean custom) {
        new StandardGameLevel(p, controller.getView(), lvl, custom);

    }

    /**
     * Method that checks the playable levels for the current user.
     * 
     * @param p12
     */
    private void checkPassedLevel(final Player p12) {

        for (final Map.Entry<JButton, Integer> entry : levelMap.entrySet()) {
            if (entry.getValue() > p12.getLevel()) {
                entry.getKey().setEnabled(false);
            } else {
                entry.getKey().setEnabled(true);
            }

        }
        setChanged();
        notifyObservers();
    }

    /**
     * Gets the custom file reference which contains the custom solutions.
     * 
     * @return custom file
     */
    public File getCustomFile() {
        return this.customSolutionsFile;
    }

    /**
     * Gets the file reference which contains the solutions.
     * 
     * @return standard file
     */
    public File getFixedFile() {
        return this.solutionsFile;
    }

    /**
     * Return the max level number, used to build the menù panel.
     * 
     * @param custom
     *            is a custom level
     * @return max level
     */
    public int getMaxLevel(final boolean custom) {
        if (!custom) {
            return this.fixedLevelNumbers.size();
        } else {
            return this.customLevelNumbers.size();
        }

    }

    /**
     * Closes the view associated to this model.
     * 
     */
    public void closeWindow() {
        controller.getView().dispose();
        new LogInWindow();
    }

    /**
     * Starts the custom level creator.
     * 
     */
    public void startCustomLevel() {
        customCounter++;
        new CustomGameLevelCreator(controller.getView(), customCounter);
    }

    /**
     * Starts the tutorial GUI.
     * 
     */
    public void tutorialWindow() {
        controller.getView().setEnabled(false);
        new TutorialWindow();
    }

    /**
     * Action listeners for the customLevel button.
     * 
     * @return the action listener
     */
    public ActionListener customLevelClicked() {
        return e -> {
            controller.getView().setEnabled(false);
            startCustomLevel();
        };
    }

    /**
     * MEthod used to create the button level list in the panel given.
     * 
     * @param inputPanel
     *            where to put the buttons
     * @param inputMap
     *            which will contains the pair of buttons and values
     * @param inputLevelList
     *            list of level numbers
     * @param inputFile
     *            file that contains the levels
     * @param isCustom
     *            is a custom level
     */
    public void createLevelsButton(final JPanel inputPanel, final Map<JButton, Integer> inputMap,
            List<Integer> inputLevelList, final File inputFile, final boolean isCustom) {
        int i = 1;

        if (!isCustom) {
            fixedLevelNumbers = readLevels(inputFile);
            inputLevelList = fixedLevelNumbers;
            this.levelMap = inputMap;
        } else {
            customLevelNumbers = readLevels(inputFile);
            inputLevelList = readLevels(inputFile);
            customCounter = inputLevelList.size();
        }

        JButton bt;
        for (; i <= inputLevelList.size(); i++) {
            if (!inputMap.containsValue(i)) {
                bt = new JButton("" + i);

                inputMap.put(bt, i);
                inputPanel.add(bt);

                final ActionListener al = (e) -> {
                    controller.getView().setEnabled(false);
                    final JButton bt1 = (JButton) e.getSource();

                    startGameLevel(Integer.parseInt(bt1.getText()), isCustom);
                };
                bt.addActionListener(al);
            }

        }
        checkPassedLevel(p);
        setChanged();
        notifyObservers();

    }

    /**
     * Method used to read all level numbers in the file, both custom and fixed.
     * 
     * @param inputFile
     *            file to read
     * @return the list that contains all level numbers
     */
    public List<Integer> readLevels(final File inputFile) {
        final List<Integer> tempL = new ArrayList<>();
        String readedString = "";
        int levelNumber = 0;
        String[] readedLine;

        try (FileReader fr = new FileReader(inputFile); BufferedReader bfw = new BufferedReader(fr)) {

            while ((readedString = bfw.readLine()) != null && readedString.length() >= 1) {
                readedLine = readedString.split(" ");
                if (readedLine.length < 4) {

                    levelNumber = Integer.parseInt(readedLine[0]);

                    tempL.add(levelNumber);

                }

            }

        } catch (final FileNotFoundException e) {

            e.printStackTrace();
        } catch (final IOException e) {

            e.printStackTrace();
        }
        return tempL;

    }

    /**
     * Enables the view associated.
     * 
     */
    public void enableWindow() {
        checkPassedLevel(p);
        controller.getView().updateCustomPanel();

        controller.getView().setEnabled(true);
        controller.getView().setVisible(true);

    }

}
