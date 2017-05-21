package src.pkgController;

import java.io.File;

import src.pkgModel.pkgPlayer.PlayerImpl;

public interface PlumberController {
	
	
	
	
	public boolean readPlayerData(final String matchName, final String matchPw,boolean isChecking, final File f);
	public boolean checkInput(final PlayerImpl user);
	boolean registerPlayerData(final PlayerImpl registerPlayer);
}
