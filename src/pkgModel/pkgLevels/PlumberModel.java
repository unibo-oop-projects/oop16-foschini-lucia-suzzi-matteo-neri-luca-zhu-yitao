package src.pkgModel.pkgLevels;

import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JPanel;

import src.pkgModel.pkgPlayer.Player;
import src.pkgModel.pkgPlayer.PlayerImpl;

public interface PlumberModel {
	public void saveUserInfo();
	//public void loadImages();
	public boolean isALvlNumber(final String s);
	public int readTopTenScores( String levelNumber,final File f);
	public void saveLevelsScores();
	public  void readSolutions(final File f);
	public  void createLevelDesign(final int lines, final int columns, final JPanel panel);
	//public Pipe getTube(String tubeType);
	public ActionListener solutionListener();
	public ActionListener basicButtonListener();
	public void inizializeCountersStatistics();
	public void checkIncreaseLevel(final Player p);
	public void accessNextLevel(String title,String message);
	public  void showFailureOptions(String title,String message);
	public int getLines();
	public int getColumns();
	
	

}
