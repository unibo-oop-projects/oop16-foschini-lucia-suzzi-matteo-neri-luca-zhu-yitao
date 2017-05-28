package src.pkgView;
import src.pkgModel.pkgPlayer.*;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgLevels.*;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

import src.pkgController.*;

public class GameWindow extends JFrame implements Observer{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JPanel levelsPanel;
	Map<JButton,Integer> levelMap = new HashMap<>();
	Map<JButton,Integer>  customLevelMap = new HashMap<>();
	private File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	private File customSolutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");
	private Player p1;
	private List<Integer> fixedLevelNumbers = new ArrayList<>();
	private List<Integer> customLevelNumbers = new ArrayList<>();
	private int customCounter=0;
	
	JPanel customP;
	JPanel customLevelPanel;
	JLabel userBestScore;
	private JButton logOut;
	private GameWindowControllerImpl contr = GameWindowControllerImpl.getSingleton();
	
	
	
	/**
	 * Class constructor
	 * 
	 * @param player current player
	 */
	public GameWindow(final Player player){
		p1=player;
		contr.addItems(new GameWindowModelImpl(p1), this);
		this.setSize(700, 700);
		JPanel mainPanel = new JPanel(new BorderLayout());
		JPanel southPanel = new JPanel(new BorderLayout());
		JPanel northPanel = new JPanel(new BorderLayout());
		JLabel customLabel = new JLabel("CUSTOM LEVELS");
		JLabel standardLabel = new JLabel("STANDARD LEVELS");
		JPanel userPanel = new JPanel(new FlowLayout());
		JPanel centralPanel = new JPanel(new BorderLayout());
		 customP = new JPanel(new FlowLayout());
		
		levelsPanel = new JPanel(new FlowLayout());
		 customLevelPanel = new JPanel(new FlowLayout());
		JLabel usernameLbl = new JLabel("User: " +player.getName());
		 userBestScore = new JLabel("     Best score:  "+p1.getBestScore());
		JButton tutorial = new JButton("How to play");
		JButton createCustom = new JButton("Create custom level");
		logOut = new JButton("logout");
		 customP.add(createCustom);
		this.getContentPane().add(mainPanel);
		contr.createMenu(levelsPanel,levelMap,fixedLevelNumbers,solutionsFile,false);
		northPanel.add(standardLabel,BorderLayout.NORTH);
		northPanel.add(levelsPanel,BorderLayout.SOUTH);
		southPanel.add(customLabel,BorderLayout.NORTH);
		southPanel.add(customLevelPanel,BorderLayout.SOUTH);
		
		centralPanel.add(northPanel,BorderLayout.NORTH);
		
		centralPanel.add(southPanel,BorderLayout.SOUTH);
		
		userPanel.add(usernameLbl);
		userPanel.add(userBestScore);
		userPanel.add(tutorial);
		userPanel.add(logOut);
		mainPanel.add(userPanel,BorderLayout.NORTH);
		mainPanel.add(centralPanel,BorderLayout.CENTER);
		mainPanel.add(customP,BorderLayout.SOUTH);
		this.addWindowListener(new WindowAdapter() {
			 public void windowClosing(WindowEvent e) {
					// TODO Auto-generated method stub
					logOut.doClick();
					
				}
		});
		/*createCustom.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				BlockWindow();
				StartCustomLevel();
				
			}
		});*/
		createCustom.addActionListener(contr.customLevelListener());
		logOut.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				closeWindow();
				
			}
		});
		tutorial.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				tutorialWindow();
			}
		});
		this.getContentPane().add(mainPanel);
		this.setEnabled(true);
		this.setVisible(true);
		PlumberControllerImpl.centreWindow(this);
		contr.createMenu(customLevelPanel, customLevelMap,customLevelNumbers,customSolutionsFile,true);
		//EnableWindow();
	}/*
	private void createLevelsButton(JPanel inputPanel,Map<JButton,Integer> inputMap,List<Integer> inputLevelList,File inputFile,boolean isCustom){
		int i = 1;
		if(!isCustom){
			fixedLevelNumbers=readLevels(inputFile);
			inputLevelList=fixedLevelNumbers;
			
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
							BlockWindow();
							 final JButton bt1 = (JButton)e.getSource();
							 
								StartGameLevel(Integer.parseInt(bt1.getText()),isCustom);
						};
						bt.addActionListener(al);
					}
					
					
				}
			
			
			
		
		
	}*/
	/*
	void checkPassedLevel(final Player p12){
		//for(Map.Entry<Pair<JButton,Integer>, Pair<Integer,Integer>> entry : levelMap.entrySet()){
		for(Map.Entry<JButton,Integer> entry : levelMap.entrySet()){
			if(entry.getValue() > p12.getLevel()){
				entry.getKey().setEnabled(false);
			}else{
				entry.getKey().setEnabled(true);
			}
			
		}
	}*/
	void BlockWindow(){
		this.setEnabled(false);
	}
	/*public void EnableWindow(){
		this.setEnabled(true);
		this.setVisible(true);
		PlumberControllerImpl.centreWindow(this);
		//UpdateWithCustomLelvels();
		readLevels(customSolutionsFile);
		createLevelsButton(customLevelPanel, customLevelMap,customLevelNumbers,customSolutionsFile,true);
		checkPassedLevel(p1);
		SwingUtilities.updateComponentTreeUI(this);
			
		
	}*/
	public void closeWindow(){
		this.dispose();
		new LogInWindow();
	}/*
	public void StartGameLevel(final int lvl,final boolean custom){
		new StandardGameLevel(p1, this,lvl,custom);
	}
	public void StartCustomLevel(){
		customCounter++;
		new CustomGameLevelCreator(this,customCounter);
	}*/
	public void tutorialWindow(){
		this.setEnabled(false);
		new TutorialWindow(this);
	}
	
	
	/*public List<Integer> readLevels(final File inputFile){
		List<Integer> tempL = new ArrayList<>();
		String readedString="";
		int levelNumber = 0;
		String readedLine[];
		userBestScore.setText("     Best score:  "+p1.getBestScore());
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
		
	}*/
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
	public void updateCustomPanel(){
		contr.createMenu(customLevelPanel, customLevelMap,customLevelNumbers,customSolutionsFile,true);
	}
	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
		userBestScore.setText("     Best score:  "+p1.getBestScore());
		SwingUtilities.updateComponentTreeUI(this);
	}
	

}
