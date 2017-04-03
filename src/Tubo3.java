package src;


import javax.swing.ImageIcon;

public class Tubo3{
	private ImageIcon style;
	private ImageIcon full;
	private String type;
	private int direction;
	private int input;
	private int output;
	private boolean pressed=false;
	private int x, y;
	private Tube2 nextTube;
	
	public Tubo3( final ImageIcon img, final ImageIcon fullT, final int dir, final String type, final int i, final int o, final int xAscis, final int yAscis){
		this.style = img;
		this.direction = dir;
		this.type=type;
		this.full = fullT;
	    this.input=i;
	    this.output=o;
	    this.x=xAscis;
	    this.y=yAscis;
		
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
	public Tube2 getNextTube(){
		
		/*this.pressed=false;
		nextTube.pressed=true;*/
		return nextTube;
	}
	public void addTubes(Tube2 t){
		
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



