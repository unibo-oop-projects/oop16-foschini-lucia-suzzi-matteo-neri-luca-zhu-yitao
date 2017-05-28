package src.pkgModel.pkgLevels;

import javax.swing.ImageIcon;

public interface Pipe {
	public void changeIconOnSolution( final int nextIn,final int dir,final int numb);
	public ImageIcon getImg();
	public ImageIcon getNextImg(int n);
	public ImageIcon getEmptyPipe();
	public int getDir();
	public String getType();
	public Pipe getNextTube();
	public void addPipes(Pipe t);
	public int getInput();
	public int getOutput();
	public void switchIO();

}
