package pkgview;

import pkgcontroller.LogInControllerImpl;
import pkgmodel.pkglevels.ImageLoaderImpl;
import pkgmodel.pkglevels.LogInModelImpl;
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
        
        final ImageLoaderImpl loader = ImageLoaderImpl.getLoaderInstance();
        final LogInControllerImpl c = LogInControllerImpl.getLICController();
        final LogInModelImpl model = new LogInModelImpl();
        final LogInWindow lw = new LogInWindow();

        c.addModel(model);
        //c.addView(lw);
        //model.addObserver(lw);

    }

}
