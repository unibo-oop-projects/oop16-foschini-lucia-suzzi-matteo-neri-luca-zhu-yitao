package src.pkgModel.pkgLevels;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgView.*;

import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;



public class LevelStats extends UtilityClass {

	GameLevelImpl gl = (GameLevelImpl) PlumberControllerImpl.getControllerInstance().getLevel();
	String levelToRead = "";
	String message,title;
	List<Pair<String,Integer>> levelsStatsList = new ArrayList<>();
	public LevelStats(Object o,int level, boolean custom,String message, String title ) {
		
		super(o, "Exit Stats Window");
		
		if(o instanceof GameLevelImpl)
			gl=(GameLevelImpl) o;
		if(custom){
			levelToRead = "C"+level;
		}else{
			levelToRead = ""+level;
		}
		
		readLevelStats();
		orderScores();
		this.message=message;
		this.title=title;
		//super.scrollPane = new JScrollPane(tx);
		
		super.utilityLabel.setText(readString);
		SwingUtilities.updateComponentTreeUI(this);
		// TODO Auto-generated constructor stub
	}
	
	void readLevelStats(){
		
		File gameplay = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
		String readed="";
		String splitted[]=null;
		boolean completed=false;
		try( 	FileReader read = new FileReader(gameplay);
	            BufferedReader br = new BufferedReader(read)){;
	            while((readed=br.readLine())!=null && !completed){
	            	if(PlumberControllerImpl.getControllerInstance().getModel().isALvlNumber(readed) && readed.equals(levelToRead))
					{
						while((readed=br.readLine()) != null && !PlumberControllerImpl.getControllerInstance().getModel().isALvlNumber(readed)/*readedString.length()!=2*/){
							splitted = readed.split(" ");
							Pair<String,Integer> pair = new Pair<String, Integer>(splitted[0], Integer.parseInt(splitted[1]));
							levelsStatsList.add(pair);
 							//super.readString+= readed + "<br>";
						}
						completed=true;
					}
	            			
	            	
	            	
	            }
	            
	            
	            
	            
	            } catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}
	@Override
	protected
	ActionListener buttonListener(){
		return e-> {
			this.dispose();
			
			//PlumberControllerImpl.getControllerInstance().pl.gameLev.setEnabled(true);
			//PlumberControllerImpl.getControllerInstance().pl.gameLev.setVisible(true);
			gl.setEnabled(true);
			gl.setVisible(true);
			//PlumberControllerImpl.getControllerInstance().pl.accessNextLevel(title,message);
			PlumberControllerImpl.getControllerInstance().getModel().accessNextLevel(title, message);
			
		};
	}
	@Override
	protected void closeWindow(){
		this.dispose();
		gl.setEnabled(true);
		gl.setVisible(true);
		//PlumberControllerImpl.getControllerInstance().pl.accessNextLevel(title,message);
		PlumberControllerImpl.getControllerInstance().getModel().accessNextLevel(title, message);
		
	}
	void orderScores(){
		
		int maxScore=levelsStatsList.get(0).getY();
		int copied=0,length=levelsStatsList.size();
		int foundIndex=0;
		boolean foundMax = false;
		List<Pair<String,Integer>> tempList = new ArrayList<>();
		super.readString+= "Position    Name    Score" + "<br>";
		for(int i=0, j=1; copied< length ;i++){
			if(i>=levelsStatsList.size() && copied != length){
				
					Pair<String,Integer> p = new Pair<String, Integer>(levelsStatsList.get(foundIndex).getX(), maxScore);
					tempList.add(p);
					copied++;
					super.readString+= j+")  "+p.getX() + " " + p.getY() + "<br><br>";
					j++;
					levelsStatsList.remove(foundIndex);
				
				i=0;
				foundIndex=0;
				if(copied!=length)
				maxScore=levelsStatsList.get(0).getY();
			}
			
			if(copied!=length && i<levelsStatsList.size()&&maxScore < levelsStatsList.get(i).getY() ){
				maxScore = levelsStatsList.get(i).getY();
				foundIndex=i;
				
			}
			
			
			
			
		}
		
		levelsStatsList=tempList;
		super.readString += "</html>";
		
	}

}
