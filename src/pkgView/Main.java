package src.pkgView;
import src.pkgController.*;
import src.pkgModel.pkgLevels.LogInModelImpl;
public class Main {

	public static void main(String[] args) {
		
		
		
		
		LogInControllerImpl c = LogInControllerImpl.getLICController();
		LogInModelImpl model = new LogInModelImpl();
		LogInWindow lw = new LogInWindow();
		
		c.addModel(model);
		c.addView(lw);
		model.addObserver(lw);
		
	}

}

