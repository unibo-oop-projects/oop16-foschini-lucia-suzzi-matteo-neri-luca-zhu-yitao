package src.pkgModel.pkgLevels;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

public class PipeImpl implements Pipe{
	private ImageIcon style;
	private ImageIcon full;
	private ImageIcon emptyPipe;
	private String type;
	private int direction;
	private int input;
	private int output;
	
	private PipeImpl nextTube;
	private List<ImageIcon> pipesOne = new ArrayList<>();
	private List<ImageIcon> pipesTwo = new ArrayList<>();
	public PipeImpl( final ImageIcon img, final ImageIcon fullT, final int dir, final String type, final int i, final int o,List<ImageIcon> p1, List<ImageIcon> p2){
		this.style = img;
		this.emptyPipe=img;
		this.direction = dir;
		this.type=type;
		this.full = fullT;
	    this.input=i;
	    this.output=o;
	    this.pipesOne = p1;
	    this.pipesTwo = p2;
		
	}
	@Override
	public void changeIconOnSolution( final int nextIn,final int dir,final int numb){
		
		
		
		if( dir ==1){
			if(nextIn==3){
				this.style = pipesOne.get(numb);
			}else{
				this.style = pipesTwo.get(numb);
			}
				
		}else if(dir == 2){
			this.style = pipesOne.get(numb);
		}else if(dir == 3){
			this.style=pipesTwo.get(numb);
			
		}else{
			if((nextIn==0||nextIn==1)&&!this.getType().equals("CU")){
				this.style=pipesOne.get(numb);
			}else{
				this.style=pipesTwo.get(numb);
			}
		}
		
		
	}
	@Override
	public ImageIcon getImg(){
		
		return this.style;
	}
	@Override
	public ImageIcon getNextImg(int n){
		
		
		return nextTube.getImg();
	}
	@Override
	public ImageIcon getEmptyPipe(){
		this.style=emptyPipe;
		return this.emptyPipe;
		
	}
	@Override
	public int getDir(){
		return this.direction;
	}
	@Override
	public String getType(){
		return this.type;
	}
	@Override
	public Pipe getNextTube(){
		
		
		return nextTube;
	}
	@Override
	public void addPipes(Pipe t){
		
		this.nextTube=(PipeImpl) t;
		
		
	}
	@Override
	public int getInput(){
		return this.input;
	}
	@Override
	public int getOutput(){
		return this.output;
	}
	@Override
	public void switchIO(){
		int tmp = this.getInput();
		this.input=this.getOutput();
		this.output=tmp;
	}
	public void resetNextPipe(){
		this.nextTube=null;
	}
}
