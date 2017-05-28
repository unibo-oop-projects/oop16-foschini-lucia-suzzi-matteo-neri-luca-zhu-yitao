package src.pkgModel.pkgLevels;

import java.awt.GridBagConstraints;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

public interface GameLevel {
	 public void setStartAndFinish(JButton button, ImageIcon img, int lines, int columns, GridBagConstraints gbc,JPanel p,int newX, int newY);
	 public void loadImages();
	 public void closeWindow();
	 public Pipe getTube(String pipeType);
	 public void updateBtnIcon(JButton b, ImageIcon i);
	 

}
