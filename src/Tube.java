package src;
import javax.swing.ImageIcon;

public class Tube {
	private ImageIcon style;
	private ImageIcon full;
	private String type;
	private int direction;
	
	private boolean pressed=false;
	private Tube nextTube;
	
	public Tube( final ImageIcon img, final ImageIcon fullT, final int dir, final String type){
		this.style = img;
		this.direction = dir;
		this.type=type;
		this.full = fullT;
	    
		
	}
	public ImageIcon getImg(){
		return this.style;
	}
	public ImageIcon getNextImg(int n){
		
		
		return nextTube.getImg();
	}
	public ImageIcon getFullTube(){
		return full;
	}
	public int getDir(){
		return this.direction;
	}
	public String getType(){
		return this.type;
	}
	public Tube getNextTube(){
		
		this.pressed=false;
		nextTube.pressed=true;
		return nextTube;
	}
	public void addTubes(Tube t){
		
		this.nextTube=t;
		
		
	}
	public boolean isPressed(){
		return pressed;
	}
	
}
