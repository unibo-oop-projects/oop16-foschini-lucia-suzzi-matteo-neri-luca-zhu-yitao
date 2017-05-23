package src.pkgModel.pkgLevels;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

public class Pipe {
	private ImageIcon style;
	private ImageIcon full;
	private String type;
	private int direction;
	private int input;
	private int output;
	private boolean pressed=false;
	private Pipe nextTube;
	private List<ImageIcon> pipesOne = new ArrayList<>();
	private List<ImageIcon> pipesTwo = new ArrayList<>();
	public Pipe( final ImageIcon img, final ImageIcon fullT, final int dir, final String type, final int i, final int o,List<ImageIcon> p1, List<ImageIcon> p2){
		this.style = img;
		this.direction = dir;
		this.type=type;
		this.full = fullT;
	    this.input=i;
	    this.output=o;
	    this.pipesOne = p1;
	    this.pipesTwo = p2;
		
	}
	public void changeIconOnSolution( boolean sw,final int dir,final int numb){
		
		
		//if(!sw && ((dir == this.output)||dir==this.input ||dir+this.input==0 || dir+this.output!=0 ||dir+this.input!=0)){
			//for(i=0; i< pipesOne.size();i++){
		//if(((dir == this.output)||dir==this.input ||dir+this.input==0 || dir+this.output!=0 ||dir+this.input!=0)){
		if( (dir ==1)){
				this.style = pipesOne.get(numb);
				
		}
		/*}else if(sw){
			
			//for(i=0; i< pipesTwo.size();i++){
				this.style = pipesOne.get(numb);
				
		}*/
		else{
			this.switchIO();
			this.style = pipesTwo.get(numb);
		}
		
	}
	public ImageIcon getImg(){
		this.pressed=false;
		return this.style;
	}
	public ImageIcon getNextImg(int n){
		
		
		return nextTube.getImg();
	}
	public ImageIcon getFullTube(){
		this.pressed=true;
		return full;
		
	}
	public int getDir(){
		return this.direction;
	}
	public String getType(){
		return this.type;
	}
	public Pipe getNextTube(){
		
		/*this.pressed=false;
		nextTube.pressed=true;*/
		return nextTube;
	}
	public void addTubes(Pipe t){
		
		this.nextTube=t;
		
		
	}
	public boolean isPressed(){
		return pressed;
	}
	public int getInput(){
		return this.input;
	}
	public int getOutput(){
		return this.output;
	}
	public void switchIO(){
		int tmp = this.getInput();
		this.input=this.getOutput();
		this.output=tmp;
	}
	
}
