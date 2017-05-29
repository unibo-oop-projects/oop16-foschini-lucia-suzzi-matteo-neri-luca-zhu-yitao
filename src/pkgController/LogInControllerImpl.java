package src.pkgController;

import java.io.File;

import src.pkgModel.pkgLevels.ImageLoader;
import src.pkgModel.pkgLevels.LogInModelImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.LogInWindow;

/**
 * Controller for the LogInWindow class.
 * 
 * 
 *
 */
public final  class LogInControllerImpl {

    private static final LogInControllerImpl LIC_SINGLETON = new LogInControllerImpl();
    private LogInModelImpl model; // = new LogInModelImpl();

    /**
     * private constructor of the class, only accessible internally
     */
    private LogInControllerImpl() {
        // method of the loader for uploading the images
        ImageLoader.getLoaderInstance().loadImages(67, 64);
    }

    /**
     * Method that returns the Singleton.
     * 
     * 
     * @return the controller instance
     */
    public static LogInControllerImpl getLICController() {
        return LogInControllerImpl.LIC_SINGLETON;
    }

    /**
     * Method that checks the input parameter for login .
     * 
     * @param p
     *            current player
     * @return value that specify if the input is correct
     */
    public int check(final Player p) {
        return model.checkInput(p);
    }

    /**
     * Search the player in the file.
     * 
     * 
     * @param p player
     *            to search
     * 
     * @param status
     *            indicates if it is login or register fase
     * 
     * @param f
     *            File that contains the users
     * 
     */
    public void readData(final Player p, final boolean status, final File f) {
        model.readPlayerData(p, status, f);
    }

    /**
     * Method for adding a view to the controller.
     * 
     * 
     * @param w
     *            logInWindow to add
     */
    public void addView(final LogInWindow w) {
    }

    /**
     * Method for adding a model.
     * 
     * 
     * @param l
     *            Model to add
     */
    public void addModel(final LogInModelImpl l) {
        this.model = l;
    }

    /**
     * Method used in register fase to save a new player.
     * 
     * 
     * @param currentPlayer
     *            player to register
     * @param f
     *            file used for register operations
     * @return an interger that state the operation success or failure
     */
    public int registerPlayerData(final Player currentPlayer, final File f) {
        return this.model.registerPlayerData(currentPlayer, f);
    }

}
