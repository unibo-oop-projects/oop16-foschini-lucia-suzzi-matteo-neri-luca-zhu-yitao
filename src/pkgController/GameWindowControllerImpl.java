package src.pkgController;

import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import src.pkgModel.pkgLevels.GameWindowModelImpl;
import src.pkgView.GameWindow;

/**
 * GameWindow controller class.
 */
public class GameWindowControllerImpl {
    private GameWindow gw;
    private GameWindowModelImpl model;
    private static final GameWindowControllerImpl SINGLETON = new GameWindowControllerImpl();

    /**
     * 
     * @return the private instance of the class
     */

    public static GameWindowControllerImpl getSingleton() {
        return SINGLETON;
    }

    /**
     * Method that adds model&view to the controller.
     * 
     * 
     * @param m
     *            gameWindow model
     * @param g
     *            view
     */
    public void addItems(final GameWindowModelImpl m, final GameWindow g) {
        this.model = m;
        this.gw = g;
        model.addObserver(gw);
    }

    /**
     * Method that returns the current view.
     * 
     * 
     * @return the gameWindow view
     */
    public GameWindow getView() {
        return this.gw;
    }

    /**
     * Method that obtains the button behaviour.
     * 
     * 
     * @return the action listener of the button
     */
    public ActionListener customLevelListener() {
        return model.customLevelClicked();
    }

    /**
     * This method use the model method to build the menu layout.
     * 
     * 
     * @param inputPanel
     *            panel that contains the buttons
     * @param inputMap
     *            map of buttons and values
     * @param inputLevelList
     *            buttonList
     * @param inputFile
     *            file from which the program reads the levels
     * @param isCustom
     *            bool that specify if is creating the customLevel menu
     */
    public void createMenu(final JPanel inputPanel, final Map<JButton, Integer> inputMap,
            final List<Integer> inputLevelList, final File inputFile, final boolean isCustom) {
        model.createLevelsButton(inputPanel, inputMap, inputLevelList, inputFile, isCustom);

    }

    /**
     * Method that enables the current view.
     * 
     */
    public void enableWindow() {
        model.enableWindow();
    }

    /**
     * Method that returns the current model.
     * 
     * 
     * @return GameWindow model instance
     */
    public GameWindowModelImpl getModel() {
        return this.model;
    }

}
