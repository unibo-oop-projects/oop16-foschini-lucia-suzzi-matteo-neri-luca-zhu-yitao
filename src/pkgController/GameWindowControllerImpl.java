package src.pkgController;

import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import src.pkgModel.pkgLevels.GameWindowModelImpl;
import src.pkgView.GameWindow;

public class GameWindowControllerImpl {
	private GameWindow gw;
	private GameWindowModelImpl model;
	private static final GameWindowControllerImpl SINGLETON = new GameWindowControllerImpl();
	
	public static GameWindowControllerImpl getSingleton(){
		return SINGLETON;
	}
	public void addItems(GameWindowModelImpl m, GameWindow g){
		this.model=m;
		this.gw=g;
		model.addObserver(gw);
	}
	public GameWindow getView(){
		return this.gw;
	}
	public ActionListener customLevelListener(){
		return model.customLevelClicked();
	}
	public void createMenu(JPanel inputPanel,Map<JButton,Integer> inputMap,List<Integer> inputLevelList,File inputFile,boolean isCustom){
		model.createLevelsButton(inputPanel, inputMap, inputLevelList, inputFile, isCustom);
		
	}
	public void enableWindow(){
		model.EnableWindow();
	}
	public GameWindowModelImpl getModel(){
		return this.model;
	}
	

}
