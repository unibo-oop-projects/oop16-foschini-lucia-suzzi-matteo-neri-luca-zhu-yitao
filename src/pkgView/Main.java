package src.pkgView;
import src.pkgController.*;
import src.pkgModel.pkgLevels.LogInModelImpl;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//PlumberController c = PlumberControllerImpl.getControllerInstance();
		LogInControllerImpl c = LogInControllerImpl.getLICController();
		LogInModelImpl model = new LogInModelImpl();
		LogInWindow lw = new LogInWindow();
		
		c.addModel(model);
		c.addView(lw);
		model.addObserver(lw);
		//LogInController c = LogInController.getLICController();
	}

}

