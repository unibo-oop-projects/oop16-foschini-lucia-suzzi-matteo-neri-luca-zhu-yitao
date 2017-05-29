package src.pkgModel.pkgLevels;

import src.pkgController.PlumberControllerImpl;
import src.pkgView.UtilityClass;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

/**Window that shows the current level statistics.
 * 
 * 
 *
 */
public class LevelStats extends UtilityClass {

    /**
     * 
     */
    private static final long serialVersionUID = -8557119656696510611L;
    private GameLevelImpl gl = (GameLevelImpl) PlumberControllerImpl.getControllerInstance().getLevel();
    private String levelToRead = "";
    private String message, title;
    private List<Pair<String, Integer>> levelsStatsList = new ArrayList<>();

    /**Constructor of the class.
     *
     * @param level current level
     * @param custom is a custom level or not
     * @param message message to show on the joptionpane
     * @param title title to show
     */
    public LevelStats(final int level, final boolean custom, final String message, final String title) {

        super("Exit Stats Window");

        gl = (GameLevelImpl) PlumberControllerImpl.getControllerInstance().getLevel();
        // gl=(GameLevelImpl) o;
        if (custom) {
            levelToRead = "C" + level;
        } else {
            levelToRead = "" + level;
        }

        readLevelStats();
        orderScores();
        this.message = message;
        this.title = title;
        // super.scrollPane = new JScrollPane(tx);

        //super.utilityLabel.setText(readString);
        super.getLabel().setText(super.getReadedString());
        SwingUtilities.updateComponentTreeUI(this);
    }

    void readLevelStats() {

        final File gameplay = new File(
                System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
        String readed = "";
        String[] splitted = null;
        boolean completed = false;
        try (FileReader read = new FileReader(gameplay); BufferedReader br = new BufferedReader(read)) {
            while ((readed = br.readLine()) != null && !completed) {
                if (PlumberControllerImpl.getControllerInstance().getModel().isALvlNumber(readed)
                        && readed.equals(levelToRead)) {
                    while ((readed = br.readLine()) != null && !PlumberControllerImpl.getControllerInstance().getModel()
                            .isALvlNumber(readed)/* readedString.length()!=2 */) {
                        splitted = readed.split(" ");
                        final Pair<String, Integer> pair = new Pair<String, Integer>(splitted[0],
                                Integer.parseInt(splitted[1]));
                        levelsStatsList.add(pair);
                        // super.readString+= readed + "<br>";
                    }
                    completed = true;
                }

            }

        } catch (final FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (final IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    protected ActionListener buttonListener() {
        return e -> {
            this.dispose();

            // PlumberControllerImpl.getControllerInstance().pl.gameLev.setEnabled(true);
            // PlumberControllerImpl.getControllerInstance().pl.gameLev.setVisible(true);
            gl.setEnabled(true);
            gl.setVisible(true);
            // PlumberControllerImpl.getControllerInstance().pl.accessNextLevel(title,message);
            PlumberControllerImpl.getControllerInstance().getModel().accessNextLevel(title, message);

        };
    }

    @Override
    protected void closeWindow() {
        this.dispose();
        gl.setEnabled(true);
        gl.setVisible(true);
        // PlumberControllerImpl.getControllerInstance().pl.accessNextLevel(title,message);
        PlumberControllerImpl.getControllerInstance().getModel().accessNextLevel(title, message);

    }
/**Method that orders the current level scores.
 * 
 */
    protected void orderScores() {

        int maxScore = levelsStatsList.get(0).getY();
        int copied = 0;
        final int length = levelsStatsList.size();
        int foundIndex = 0;
        final List<Pair<String, Integer>> tempList = new ArrayList<>();
        // super.readString+= "Position Name Score" + "<br>";
        super.setReadString(super.getReadedString() + "Position    Name    Score" + "<br>");
        for (int i = 0, j = 1; copied < length; i++) {
            if (i >= levelsStatsList.size() && copied != length) {

                final Pair<String, Integer> p = new Pair<String, Integer>(levelsStatsList.get(foundIndex).getX(),
                        maxScore);
                tempList.add(p);
                copied++;
                // super.readString+= j+") "+p.getX() + " " + p.getY() +
                // "<br><br>";
                super.setReadString(super.getReadedString() + j + ")  " + p.getX() + " " + p.getY() + "<br><br>");
                j++;
                levelsStatsList.remove(foundIndex);

                i = 0;
                foundIndex = 0;
                if (copied != length) {
                    maxScore = levelsStatsList.get(0).getY();
                }
            }

            if (copied != length && i < levelsStatsList.size() && maxScore < levelsStatsList.get(i).getY()) {
                maxScore = levelsStatsList.get(i).getY();
                foundIndex = i;

            }

        }

        levelsStatsList = tempList;
        // super.readString += "</html>";
        super.setReadString(super.getReadedString() + "</html>");

    }

}
