package src.pkgModel.pkgLevels;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;

import javax.swing.JButton;
import javax.swing.JPanel;


import src.pkgController.GameWindowControllerImpl;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgView.LogInWindow;
import src.pkgView.TutorialWindow;

public class GameWindowModelImpl extends Observable {
	private GameWindowControllerImpl controller = GameWindowControllerImpl.getSingleton();
	Map<JButton,Integer> levelMap = new HashMap<>();
	//Map<JButton,Integer>  customLevelMap = new HashMap<>();
	private File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	private File customSolutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");
	
	private List<Integer> fixedLevelNumbers = new ArrayList<>();
	private List<Integer> customLevelNumbers = new ArrayList<>();
	private int customCounter=0;
	private Player p;
	public GameWindowModelImpl(Player p1){
		this.p=p1;
	}
	
	public void startGameLevel(final int lvl,final boolean custom){
		new StandardGameLevel(p, controller.getView(),lvl,custom);
		
	}
	private void checkPassedLevel(final Player p12){
		//for(Map.Entry<Pair<JButton,Integer>, Pair<Integer,Integer>> entry : levelMap.entrySet()){
		for(Map.Entry<JButton,Integer> entry : levelMap.entrySet()){
			if(entry.getValue() > p12.getLevel()){
				entry.getKey().setEnabled(false);
			}else{
				entry.getKey().setEnabled(true);
			}
			
		}
		setChanged();
		notifyObservers();
	}
	
	public File getCustomFile(){
		return this.customSolutionsFile;
	}
	public File getFixedFile(){
		return this.solutionsFile;
	}
	public int getMaxLevel(boolean custom){
		if(!custom){
			return this.fixedLevelNumbers.size();
		}else{
			return this.customLevelNumbers.size();
		}
		
	}
	public void closeWindow(){
		controller.getView().dispose();
		new LogInWindow();
	}
	
	public void startCustomLevel(){
		customCounter++;
		new CustomGameLevelCreator(controller.getView(),customCounter);
	}
	public void tutorialWindow(){
		controller.getView().setEnabled(false);
		new TutorialWindow();
	}
	public ActionListener customLevelClicked(){
		return e->{
			controller.getView().setEnabled(false);
			startCustomLevel();
		};
	}
	public void createLevelsButton(JPanel inputPanel,Map<JButton,Integer> inputMap,List<Integer> inputLevelList,File inputFile,boolean isCustom){
		int i = 1;
		
		if(!isCustom){
			fixedLevelNumbers=readLevels(inputFile);
			inputLevelList=fixedLevelNumbers;
			this.levelMap=inputMap;
		}else{
			customLevelNumbers=readLevels(inputFile);
			inputLevelList=readLevels(inputFile);
			customCounter = inputLevelList.size();
		}	
		
				JButton bt;
				for(;i<=inputLevelList.size();i++){
					if(!inputMap.containsValue(i)){
						bt=new JButton(""+i);
						
						inputMap.put(bt, i);
						inputPanel.add(bt);
						
						
						ActionListener al = (e)->{
							controller.getView().setEnabled(false);
							 final JButton bt1 = (JButton)e.getSource();
							 
								startGameLevel(Integer.parseInt(bt1.getText()),isCustom);
						};
						bt.addActionListener(al);
					}
					
					
				}
			checkPassedLevel(p);
			setChanged();
			notifyObservers();
			
		
		
	}
	public List<Integer> readLevels(final File inputFile){
		List<Integer> tempL = new ArrayList<>();
		String readedString="";
		int levelNumber = 0;
		String readedLine[];
		//userBestScore.setText("     Best score:  "+p1.getBestScore());
		try( 	FileReader fr = new FileReader(inputFile);
				BufferedReader bfw = new BufferedReader(fr)){
			
			while((readedString=bfw.readLine())!=null && readedString.length()>=1){
				readedLine=readedString.split(" ");
				if(readedLine.length<4){
						
						levelNumber = Integer.parseInt(readedLine[0]);
						//levelNumber=Integer.parseInt(readedString);
						tempL.add(levelNumber);
					
				}
				
			}
				
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return tempL;
		
	}
	public void enableWindow(){
		checkPassedLevel(p);
		controller.getView().updateCustomPanel();
		
		//PlumberControllerImpl.centreWindow(controller.getView());
		/*setChanged();
		notifyObservers();*/
		controller.getView().setEnabled(true);
		controller.getView().setVisible(true);
	
	
	}
	
}
