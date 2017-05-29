package src.pkgController;

import java.awt.event.ActionListener;
import src.pkgModel.pkgLevels.GameLevel;
import src.pkgModel.pkgLevels.GameWindowModelImpl;
import src.pkgModel.pkgLevels.PlumberModel;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.GameWindow;

/**Inteface for the PlumberController.
 * 
 * 
 *
 */
public interface PlumberController {

    /**Method used to read the game rules.
     * 
     * 
     * @param readString
     *            string to visualize on screen
     * @return the complete string that contains the rules
     */
    String readGameRules(String readString);

    /** Method that call the model code for checking the level solution.
     *
     * 
     * @return the solution button behaviour
     */
    ActionListener modelSolutionListener();

    /** Method that adds a model to this controller.
     * 
     * 
     * @param model
     *            model to add
     */
    void addModel(PlumberModel model);

    /**Method that sets the current player to the parameter.
     * 
     * 
     * @param p
     *            player to set
     */
    void setPlayer(Player p);

    /**Return the model which is connected to the controller.
     * 
     * 
     * @return the current model
     */
    PlumberModel getModel();

    /**Method that returns the level.
     * 
     * 
     * @return get the current level
     */
    GameLevel getLevel();
    /**Return the current player.
     * 
     * @return current player
     */
    Player getPlayer(); 
    /**Return the gameWindow associated.
     * 
     * @return gamewindow
     */
    GameWindow getView();
    /**Method for enabling the gameWindow.
     * 
     */
    void enableView();
    /**Method that returns the gameWindowModel relative to the gameWindow.
     * 
     * @return model
     */
    GameWindowModelImpl getGameWindowModel();

}
