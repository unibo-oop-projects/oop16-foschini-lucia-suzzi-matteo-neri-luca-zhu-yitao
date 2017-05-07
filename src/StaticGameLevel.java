package src;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.Arrays;

import javax.swing.JPanel;

public class StaticGameLevel extends GameLevel {
JPanel gameGrid = new JPanel();
	//public StaticGameLevel(int lines, int columns, PlayerImpl player, GameWindow game, int currLvl) {
	public StaticGameLevel(PlayerImpl player, GameWindow game, int currLvl,boolean custom) {
		super(player, game, currLvl,custom);
		//super.readSolutions();
		//super.createLevelDesign(lines, columns, gameGrid);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void loadImages(){
		super.loadImages();
		Tube2 t5 = super.getTube("SV");
		Tube2 t6 = super.getTube("SO");
		t4.addTubes(super.t1);
		t5.addTubes(t6);
		t6.addTubes(t5);
		super.allTubes.addAll(Arrays.asList(t5,t6));
	}
	/*@Override
	ActionListener basicButtonListener(){
		super.nMosse++;
    	super.lblContMosse.setText(" "+nMosse);
    	return super.basicButtonListener();
	}*/

}
