package src.pkgController;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import src.pkgModel.pkgLevels.GameLevel;
import src.pkgModel.pkgLevels.GameWindowModelImpl;
import src.pkgModel.pkgLevels.PlumberModel;
import src.pkgModel.pkgLevels.PlumberModelImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.GameWindow;

/**
 * PlumberController interface implementation.
 * 
 * 
 *
 */
public final class PlumberControllerImpl implements PlumberController {

    private static final PlumberControllerImpl SINGLETON = new PlumberControllerImpl();

    private PlumberModelImpl pl;
    private Player currentPlayer;

    private final GameWindowControllerImpl contr = GameWindowControllerImpl.getSingleton();

    private PlumberControllerImpl() {

    }

    /**
     * method that returns the current controller instance.
     * 
     * @return controller instance
     */
    public static PlumberControllerImpl getControllerInstance() {
        return PlumberControllerImpl.SINGLETON;
    }

    @Override
    public String readGameRules(final String input) {
        String readString = "";
        final File gameplay = new File(
                System.getProperty("user.dir") + System.getProperty("file.separator") + "gameplayInfo.txt");
        String readed = "";
        try (FileReader read = new FileReader(gameplay); BufferedReader br = new BufferedReader(read)) {

            while ((readed = br.readLine()) != null) {
                if (readed.equals("")) { // empty line
                    readString += "<br>" + " "; // add carriage return
                } else {
                    readString += " " + readed;
                }

            }
            readString += "</html>"; // close html tag

        } catch (final FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (final IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return readString;
    }

    @Override
    public ActionListener modelSolutionListener() {
        return pl.solutionListener();
    }

    @Override
    public void addModel(final PlumberModel model) {
        this.pl = (PlumberModelImpl) model;
    }

    @Override
    public void setPlayer(final Player p) {
        // this.pl.pl=p;
        currentPlayer = p;
    }

    @Override
    public Player getPlayer() {
        return this.currentPlayer;
    }

    @Override
    public PlumberModel getModel() {
        return this.pl;
    }

    @Override
    public GameWindow getView() {
        return GameWindowControllerImpl.getSingleton().getView();
    }

    @Override
    public void enableView() {
        GameWindowControllerImpl.getSingleton().enableWindow();
    }

    @Override
    public GameLevel getLevel() {
        return this.pl.getGameLev();
    }

    @Override
    public GameWindowModelImpl getGameWindowModel() {
        return contr.getModel();
    }

    /**
     * Method that sets the new location of the GUI.
     * 
     * 
     * @param frame
     *            window to center
     */
    public static void centreWindow(final Window frame) {
        final Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        final int x = (int) ((dimension.getWidth() - frame.getWidth()) / 2);
        final int y = (int) ((dimension.getHeight() - frame.getHeight()) / 2);
        frame.setLocation(x, y);
    }
}
