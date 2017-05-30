package src.pkgView;

import src.pkgController.LogInControllerImpl;
import src.pkgModel.pkgLevels.LogInModelImpl;
/**Main class, launches the program.
 * 
 * 
 *
 */

public class Main {
    /**Main method.
     * 
     * @param args parameters passed
     */
    public static void main(final String[] args) {

        final LogInControllerImpl c = LogInControllerImpl.getLICController();
        final LogInModelImpl model = new LogInModelImpl();
        final LogInWindow lw = new LogInWindow();

        c.addModel(model);
        c.addView(lw);
        model.addObserver(lw);

    }

}
