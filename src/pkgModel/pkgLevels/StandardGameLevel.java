package src.pkgModel.pkgLevels;
import src.pkgModel.pkgPlayer.*;
import src.pkgView.*;
import java.util.Arrays;

import javax.swing.JPanel;

public class StandardGameLevel extends GameLevelImpl {
/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
JPanel gameGrid = new JPanel();
	
	public StandardGameLevel(Player player, GameWindow game, int currLvl,boolean custom) {
		super(player, game, currLvl,custom);
		
	}
	@Override
	public void loadImages(){
		super.loadImages();
		Pipe t5 = super.getTube("SV");
		Pipe t6 = super.getTube("SO");
		super.getTube("CD").addPipes(super.getTube("CL"));
		//super.t4.addTubes(super.t1);
		t5.addPipes(t6);
		t6.addPipes(t5);
		super.allTubes.addAll(Arrays.asList(t5,t6));
	}
	

}
