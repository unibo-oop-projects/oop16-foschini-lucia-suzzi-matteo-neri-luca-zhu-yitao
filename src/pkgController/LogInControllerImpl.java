package src.pkgController;

import java.awt.event.ActionListener;
import java.io.File;

import src.pkgModel.pkgLevels.ImageLoader;
import src.pkgModel.pkgLevels.LogInModelImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.LogInWindow;

public class LogInControllerImpl {
	
	private static final LogInControllerImpl LIC_SINGLETON = new LogInControllerImpl();
	private LogInWindow lw;
	private LogInModelImpl model; //= new LogInModelImpl();
	private LogInControllerImpl(){
		//lw=new LogInWindow();
		ImageLoader.getLoaderInstance().loadImages(67,64);
	}
	public static LogInControllerImpl getLICController(){
		return LogInControllerImpl.LIC_SINGLETON;
	}
	
	public int check(Player p){
		return model.checkInput(p);
	}
	public void readData(final Player p, boolean status, File f){
		model.readPlayerData(p, status, f);
	}
	public void addView(LogInWindow w){
		this.lw=w;
	}
	public void addModel(LogInModelImpl l){
		this.model=l;
	}
	public int registerPlayerData(Player currentPlayer,File f){
		return this.model.registerPlayerData(currentPlayer, f);
	}

}
