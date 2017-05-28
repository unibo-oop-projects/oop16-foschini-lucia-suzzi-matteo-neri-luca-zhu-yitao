package src.pkgModel.pkgLevels;

import java.awt.GridBagConstraints;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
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
	public  void createLevelDesign(final int lines, final int columns, final JPanel panel,final int x, final int y);
	//public Pipe getTube(String tubeType);
	public ActionListener solutionListener();
	public ActionListener basicButtonListener();
	public void inizializeCountersStatistics();
	public void checkIncreaseLevel(final Player p);
	public void accessNextLevel(String title,String message);
	public  void showFailureOptions(String title,String message);
	public int getLines();
	public int getColumns();
	public void setLevelStartConfig(final int index, JButton btnToset,GridBagConstraints gb,JPanel p,final int setX, final int setY,int newX,int newY);
	

}
