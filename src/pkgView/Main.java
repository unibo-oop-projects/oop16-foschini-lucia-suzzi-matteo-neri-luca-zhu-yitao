package src.pkgView;
import src.pkgController.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//new TEST(3, 3);
		//new TEST2(3,3,System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
		//new TEST2(3, 3,1);
		//new TEST3(3,3,1);
		//new FixedGameLevel(3,3,1);
		//new LogInWindow();
		PlumberController c = PlumberControllerImpl.getControllerInstance();
	}

}

