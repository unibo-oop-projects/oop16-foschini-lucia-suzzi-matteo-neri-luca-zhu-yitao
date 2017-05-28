package src.pkgController;

import java.awt.Window;
import java.awt.event.ActionListener;
import java.io.File;

import src.pkgModel.pkgLevels.GameLevel;
import src.pkgModel.pkgLevels.GameLevelImpl;
import src.pkgModel.pkgLevels.PlumberModel;
import src.pkgModel.pkgLevels.PlumberModelImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgModel.pkgPlayer.PlayerImpl;

public interface PlumberController {
	
	
	
	
	//public boolean readPlayerData(final String matchName, final String matchPw,boolean isChecking, final File f);
	//public boolean checkInput(final PlayerImpl user);
	//public boolean registerPlayerData(final Player registerPlayer);
	//public boolean notifyAction(boolean status, boolean alreadyRegistered,final PlayerImpl player);
	public String readGameRules(String readString);
	public ActionListener modelSolutionListener();
	public void addModel(PlumberModel model);
	public Player setPlayer(Player p);
	public PlumberModel getModel();
	public GameLevel getLevel();
	
	
}
