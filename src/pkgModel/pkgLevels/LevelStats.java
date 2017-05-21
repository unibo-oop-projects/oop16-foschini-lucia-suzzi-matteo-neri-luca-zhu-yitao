package src.pkgModel.pkgLevels;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgView.*;

import java.awt.Dimension;
import java.awt.event.ActionListener;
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

	GameLevel gl;
	String levelToRead = "";
	String message,title;
	List<Pair<String,Integer>> levelsStatsList = new ArrayList<>();
	public LevelStats(Object o,int level, boolean custom,String message, String title ) {
		
		super(o, "Exit Stats Window");
		
		if(o instanceof GameLevel)
			gl=(GameLevel) o;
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
	            	if(PlumberControllerImpl.getControllerInstance().pl.isALvlNumber(readed) && readed.equals(levelToRead))
					{
						while((readed=br.readLine()) != null && !PlumberControllerImpl.getControllerInstance().pl.isALvlNumber(readed)/*readedString.length()!=2*/){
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
			/*gl.setEnabled(true);
			gl.setVisible(true);*/
			PlumberControllerImpl.getControllerInstance().pl.gameLev.setEnabled(true);
			PlumberControllerImpl.getControllerInstance().pl.gameLev.setVisible(true);
			PlumberControllerImpl.getControllerInstance().pl.accessNextLevel(title,message);
			
		};
	}
	void orderScores(){
		
		int maxScore=levelsStatsList.get(0).getY();
		int copied=0,length=levelsStatsList.size();
		int foundIndex=0;
		boolean foundMax = false;
		List<Pair<String,Integer>> tempList = new ArrayList<>();
		for(int i=0; copied< length ;i++){
			if(i>=levelsStatsList.size() && copied != length){
				//if(!foundMax && i==levelsStatsList.size()){
					Pair<String,Integer> p = new Pair<String, Integer>(levelsStatsList.get(foundIndex).getX(), maxScore);
					tempList.add(p);
					copied++;
					super.readString+= p.getX() + " " + p.getY() + "<br>";
					levelsStatsList.remove(foundIndex);
				//}
				//foundMax=false;
				i=0;
				foundIndex=0;
				if(copied!=length)
				maxScore=levelsStatsList.get(0).getY();
			}
			
			if(copied!=length && i<levelsStatsList.size()&&maxScore < levelsStatsList.get(i).getY() ){
				maxScore = levelsStatsList.get(i).getY();
				foundIndex=i;
				/*Pair<String,Integer> p = new Pair<String, Integer>(levelsStatsList.get(i).getX(), maxScore);
				tempList.add(p);
				copied++;
				levelsStatsList.remove(i);
				foundMax=true;
				i=i-2;*/
			}
			
			
			
			
		}
		
		levelsStatsList=tempList;
		super.readString += "</html>";
		
	}

}
