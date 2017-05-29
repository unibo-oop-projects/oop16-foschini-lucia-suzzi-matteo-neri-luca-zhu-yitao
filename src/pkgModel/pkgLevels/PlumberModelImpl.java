package src.pkgModel.pkgLevels;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;


import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import javafx.event.EventDispatcher;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgModel.pkgPlayer.PlayerImpl;
import src.pkgView.GameWindow;

public class PlumberModelImpl extends  java.util.Observable implements PlumberModel  {
	private static final long serialVersionUID = 1L;
	private boolean isACustomLevel = false;
	int nArrivati=0;
	int nMosse=0,contDefaultTube=0;
	int entered=0;
	int currentLevel;
	int currentLevelScore=0;
	int currentLvlMinScore=0;
	boolean isSolutionTesting=false,scoreSaved=false;
	int nextLine = 0;
	 int oldLine=0;
	 int oldColumn=0;
	int nextColumn = 0;
	boolean error=false;
	int lastOutput=-1;
	int nextInput=2;
	
	boolean correctT=true;
	boolean switched=false;
	
	public int righe,colonne;
	 ActionListener progressBarListener;
	
	 
	Map<Pair<JButton,Pipe>,Pair<Integer,Integer>> sol2= new HashMap<>(); //contiene tutti i bottoni della griglia
	
	Map<JButton,Pipe> test = new HashMap<>();//contiene il bottone con il rispettivo tubo
	
	Map<Pair<Pair<String,Integer>,Pair<Integer,Integer>>,Pair<Integer,Integer>> readedSolution = new HashMap<>();//contiene le soluzioni lette dal file
	
	Map<Pair<Pipe,Integer>,Pair<Integer,Integer>> testRead = new HashMap<>();
	
	//Map<Pair<JButton,Pipe>, Pair<Integer,Integer>> customMap = new HashMap<>();
	List<PipeImpl> allTubes = new ArrayList<>();
	List<JButton> pressedButtons = new ArrayList<>();
	boolean wrongTube = false;
	
	File logInFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	//File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	File scoreFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
	JButton btnToChange=null,lastButton=null;
	ImageIcon img=null;

	int x;
	int y;
	int correct=0;
	int joptionResult=0;
	int timeLeft=0;
    public GameWindow gm;
    public Player pl;
    private int curr;
    public GameLevelImpl gameLev;
    CustomGameLevelCreator customG;
    PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();
     public PlumberModelImpl(final GameLevelImpl glvl, final int i) {
		// TODO Auto-generated constructor stub
    	 gameLev=glvl;
    	 
    	 this.curr = i;
    	 
    	 
	}
     public PlumberModelImpl(final CustomGameLevelCreator g, final int i, final int r, final int c){
    	 
    	 customG=g;
    	 gameLev=customG;
    	 isACustomLevel=true;
    	 this.righe=r;
    	 this.colonne=c;
    	 this.curr=i;
    	 
     }
	@Override
	public void saveUserInfo() {
		// TODO Auto-generated method stub
		String readed,name,newString="";
		String newL = new String(""+pl.getLevel()); 
		String[] line;
		
		File temp = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "tempLogin.txt");
		
		try( 	FileWriter fr = new FileWriter(temp);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			
			FileReader read = new FileReader(logInFile);
            BufferedReader br = new BufferedReader(read);
            while((readed=br.readLine())!=null){
            	
            	line = readed.split(" ");
            	name=line[1];
            	int oldScore = Integer.parseInt(line[3]);
            	int index;
            	
            	index=readed.indexOf(line[0]);
            	if(name.equals(pl.getName())){
            		
            		if(currentLevelScore>oldScore){
            			newString = newL +readed.substring(index+1, readed.length() - line[3].length())+ currentLevelScore;
            		}else{
            			
            			newString = newL + readed.substring(index+1, readed.length());
            		}
            		
            		bfw.write(newString);
            		bfw.newLine();
            		
            	}else{
            		bfw.write(readed);
            		bfw.newLine();
            	}
            }
            br.close();
            logInFile.delete();
           
           
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 temp.renameTo(logInFile);
		 scoreSaved=true;

	}


	@Override
	public boolean isALvlNumber(String s) {
		boolean isLevel = false;
		String splitted[] = s.split(" ");
		if(splitted.length == 1){
			isLevel=true;
		}
		return isLevel;
	}

	@Override
	public int readTopTenScores(String levelNumber, File f) {
		int counter=0;
		int minScore=0;
		int tempScore;
		String readedString;
		String[] line;
		boolean readCompleted=false;
		if(gameLev.isACustomLevel){
			levelNumber = "C"+levelNumber;
		}
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfw = new BufferedReader(fr)){
			
				while(!readCompleted&&(readedString=bfw.readLine())!=null){
					
					
					
					if(isALvlNumber(readedString) && readedString.equals(levelNumber))
					{
						while((readedString=bfw.readLine()) != null&& !isALvlNumber(readedString)){
							line=readedString.split(" ");
							tempScore=Integer.parseInt(line[1]);
							if(minScore==0){
								minScore=tempScore;
							}
							else if(tempScore<minScore){
								minScore=tempScore;
							}
							
							counter++;
							
								
								
							
						}
						readCompleted=true;
					}
					
					
					
				}
			
			
			
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		this.currentLvlMinScore=minScore;
		return counter;
	}

	@Override
	public void saveLevelsScores() {
		
				int numberOfPlayer = readTopTenScores(this.currentLevel+"", scoreFile);
				String readed,newString="";
				 		String[] line;
				boolean insertedScore=false;
				File temp = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "tmpScore.txt");
				if(numberOfPlayer == 0){
					
					try( 	FileWriter fr = new FileWriter(scoreFile,true);
							BufferedWriter bfw = new BufferedWriter(fr)){
								
						if(gameLev.isACustomLevel){
							bfw.write("C"+this.currentLevel);
							
						}else{
							bfw.write(""+this.currentLevel);
						}
						bfw.newLine();
						bfw.write(pl.getName() + " " + currentLevelScore);
						bfw.newLine();
						
						
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
				}
				else{
					
				
				try( 	FileWriter fr = new FileWriter(temp);
						BufferedWriter bfw = new BufferedWriter(fr)){
					
					FileReader read = new FileReader(scoreFile);
		           BufferedReader br = new BufferedReader(read);
		           
		           
		           String level = "",adaptedLevel="";
		           if(gameLev.isACustomLevel){
		        	   adaptedLevel = "C"+this.currentLevel;
		           }else{
		        	   adaptedLevel=""+this.currentLevel;
		           }
		           while((readed=br.readLine())!=null){
		           	
		           	
		        	   if(isALvlNumber(readed)){
		           		bfw.write(readed);
		           		bfw.newLine();
		           		
		           		level=readed;
		           		readed=br.readLine();
		           		
		           	}
		           	
		           	if(level.equals(adaptedLevel)){
		           		
		           		line = readed.split(" ");
		               	
		               	
		               	
		               		
		               		if(numberOfPlayer<10&&!insertedScore){
		               			newString = pl.getName() + " " + currentLevelScore;
		               			bfw.write(newString);
		                   		bfw.newLine();
		                   		bfw.write(readed);
		                   		bfw.newLine();
		               			insertedScore=true;
		               			
		               		}else if(numberOfPlayer==10){
		               			//cerca il punteggio minimo e sostituisci
		               			if(Integer.parseInt(line[1])==this.currentLvlMinScore && this.currentLevelScore>currentLvlMinScore){
		               				newString = pl.getName() + " " + currentLevelScore;
		                   			bfw.write(newString);
		                       		bfw.newLine();
		                       		
		                   			insertedScore=true;
		               			}else{
		               				bfw.write(readed);
		                       		bfw.newLine();
		               			}
		               		}else{
		               			bfw.write(readed);
		                   		bfw.newLine();
		               		}
		               		        		
		               	
		               		
		               	
		           	}else{
		           		
		           			bfw.write(readed);
		           			bfw.newLine();
		           		
		           	
		           	}
		           }
		         
		           br.close();
		           scoreFile.delete();
		          
		          
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				
				 
				}
				
				temp.renameTo(scoreFile);
				scoreSaved=true;
				}

	}

	@Override
	public void readSolutions(File f) {
		String style,readedString;
		int cont=0;
		int dir,x,y;
		String[] line;
		boolean foundLevel=false;
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfw = new BufferedReader(fr)){
			
			
			
			
			while(!foundLevel){
				readedString=bfw.readLine();
				line=readedString.split(" ");
				
				if(line.length<4 && Integer.parseInt(line[0])==this.curr){
					
					righe=Integer.parseInt(line[1]);
					colonne=Integer.parseInt(line[2]);
					
					foundLevel=true;
				}
				
			}
			
				
			
				while((readedString=bfw.readLine())!=null && readedString.length()>6){
					 style=readedString.substring(2,4);
					 
					 dir = Integer.parseInt(readedString.substring(0, 1));
					 
					 x = Integer.parseInt(readedString.substring(5, 6));
					
					 y = Integer.parseInt(readedString.substring(7, 8));
					
					 Pair<Integer,Integer> p = new Pair<>(x,y);
					 Pair<String,Integer> p1 = new Pair<>(style,dir);
					 Pair<Pipe,Integer> tubePair= new Pair<>(gameLev.getTube(style), cont++);
					 testRead.put(tubePair, p);
					 readedSolution.put(new Pair<Pair<String,Integer>,Pair<Integer,Integer>>(p1,p), p);
					
			
				
			}
					
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		foundLevel=false;

	}
	public void setLevelStartConfig(final int index, JButton btnToset,GridBagConstraints gb,JPanel p,final int setX, final int setY,int newX,int newY){
		ImageIcon i = ImageLoader.resizeIcon(gameLev.allTubes.get(index).getEmptyPipe(), newX, newY);
		//btnToset.setIcon(gameLev.allTubes.get(index).getEmptyPipe());
		btnToset.setIcon(i);
		 test.put(btnToset, gameLev.allTubes.get(index));
		 
		 sol2.put(new Pair<JButton,Pipe>(btnToset,gameLev.allTubes.get(index)), new Pair<Integer,Integer>(setX, setY));
		 btnToset.addActionListener(basicButtonListener());
		 btnToset.setPreferredSize(new Dimension(newX, newY));
		 if(newX<67){
		 gb.weightx=1;
		 gb.weighty=1;
		 }
		 gb.fill = GridBagConstraints.REMAINDER;
		 gb.gridheight=1;
		 gb.gridwidth=1;
		 
		 
		
		 gb.gridx = setY;
		 gb.gridy = setX+1;
		 p.add(btnToset,gb);
	}
	@Override
	public void createLevelDesign(int lines, int columns, JPanel panel,final int newX, final int newY) {
		GridBagConstraints gb = new GridBagConstraints();
		
		JButton jb;
		for ( x=0;x<lines;x++){
    		
        	for (  y=0;y<columns;y++){
        		gb.gridwidth = GridBagConstraints.HORIZONTAL;
        			Random r = new Random();
        			 jb=new JButton();
        			  if(readedSolution.containsValue(new Pair<Integer,Integer>(x,y))){
        				 
        				 
        				 if(readedSolution.entrySet().stream().anyMatch(z->z.getValue().getX() ==x && z.getValue().getY()==y && z.getKey().getX().getX().substring(0, 1).equals("C"))){
        					 int j= r.nextInt(4);
        					
        					 setLevelStartConfig(j, jb, gb,panel,x,y,newX,newY);
            				 
        				 }else{
        					 int j= r.nextInt(2);
        					 setLevelStartConfig(j+4, jb, gb,panel,x,y,newX,newY);
        					 
        				 }
        			 }else{ 
        				
        				 int i = r.nextInt(6);
        				 setLevelStartConfig(i, jb, gb,panel,x,y,newX,newY);
        				 
        			 }
        			  
        			 
        			
        			
        	}}

	}

	
	@Override
	public ActionListener solutionListener() {
		// TODO Auto-generated method stub
		ActionListener fixedLevelSolution = (s)->{
        	if(!isACustomLevel){
		       gameLev.timer.stop();
        	}
		       isSolutionTesting=true;
			 
		 	if(sol2.size()!=0){
		 		
		 		while(correctT){
		 			entered=0;
		 			
		 				for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 						
		 							if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn && correctT ){
				     				
				     				btnToChange=t.getKey().getX();
				     				
				     					entered++;
				     					if((lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0) ){
				     						
				     						changeButtonImages(t);
				     						if(isACustomLevel){
				     							int tubeX = t.getValue().getX();
					        					int tubeY = t.getValue().getY();
				     							Pipe pipe = t.getKey().getY();
					        					JButton bt = t.getKey().getX();
					        					Pair<Integer,Integer> coordPair = new Pair<>(tubeX, tubeY);
					        					Pair<JButton,Pipe> tubeSpec = new Pair<>(bt, pipe);
					        					customG.customMap.put(tubeSpec, coordPair);
				     						}
				     						
				     						
					     						
				     							if(lastOutput+t.getKey().getY().getOutput()==0){
				     								
				     								
					     							t.getKey().getY().switchIO();
					     							
					     							switched=true;
					     						}
					     						
					     						
					     						lastOutput=t.getKey().getY().getOutput();
					     						
					     						
					     						
					     						solutionSwitch(t.getKey().getY().getDir());
					     						
					     						switched=false;
				     						
					     					
				     						}else{
				     							error=true;
				     						}
				     						
				     					}
				     					
				     					
		 							}
				     			
				     				if((nextLine==righe && nextColumn==colonne-1)){
				     					
				     					if(!isACustomLevel){
				     						gameLev.btn1.setIcon(ImageLoader.getLoaderInstance().FINISH);
				     						while(contDefaultTube<testRead.size()){
				     							contDefaultTube++;
				     							nMosse++;
				     						}
				     						currentLevelScore = (100*(100-gameLev.progress.getValue()))/nMosse;
				     						pl.updateScore(currentLevelScore);
				     					
				     						accessNextLevel("Level Completed", "Congratulazioni hai vinto, puoi passare oltre......Punteggio: " + this.currentLevelScore);
				     					}else{
				     						customG.btnFinish.setIcon(ImageLoader.getLoaderInstance().FINISH);
				     						JOptionPane.showMessageDialog(gameLev, "Livello completato, puoi salvare");
				     						customG.save.setEnabled(true);
				     						
				     					}
				     				correctT=false;
				     				resetInputs();
				     				
				     			}
				     			
				     			if((( (nextColumn==this.colonne || nextColumn<0 || nextLine==this.righe||nextLine<0)) || error)&&correctT ){
				     				
				     	        	 if(!isACustomLevel){
				     	        	 
				     	        	 
				     				showFailureOptions("Level failure","Hai creato una inondazione");
				     	        	 }else{
				     	        		 customG.customMap= new HashMap<>();
				     	        		JOptionPane.showMessageDialog(gameLev, "Hai creato una inondazione");
				     	        		resetInputs();
				     	        		
				     	        	 }
				     				
				     				correctT=false;
				     			}
				 			}
				 		
		 				}
				 		
		 			
		 		
		 		
		 			
		 			for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 			      	
			        		t.getKey().getX().setIcon(t.getKey().getY().getEmptyPipe());
			        		}
		 			
		        	 
		        	 
		        	 entered=0;
					
		 			correctT=true;
		 		
		 		
		 		
		 	
		 };
		 
		 return fixedLevelSolution;
	}
	
	public void changeButtonImages(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t){
		int i=0;
		isSolutionTesting=true;
		btnToChange=t.getKey().getX();
		while(i<=3){
				
				t.getKey().getY().changeIconOnSolution(t.getKey().getY().getDir(), nextInput, i);
				img=t.getKey().getY().getImg();
				t.getKey().getX().doClick();
				try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
				i++;
				
			}
	}
	public void solutionSwitch(int direction){
		switch(lastOutput){
			case 1:{
			
				
				
					
					
				nextInput=1;
				nextLine--;
				break;
			}
			case -1:{
			
				
			
				nextInput=2;
				nextLine++;
				break;
			}
			case 2:{
				
			    	nextInput=3;
					  nextColumn--;
			    
				
				break;
			}
			case -2:{
			
				
				
				nextColumn++;
				nextInput=4;
				break;
			}
		
		}
	}
	private void resetInputs(){
		isSolutionTesting=false;
 		nextInput=2;
 		lastOutput=-1;
 		nextLine = 0;
   	 nextColumn = 0;
	}
	@Override
	public void inizializeCountersStatistics() {
		// TODO Auto-generated method stub
		gameLev.progress.setValue(0);
		isSolutionTesting=false;
		error=false;
		gameLev.update("0");
		resetInputs();
		nMosse=0;


	}

	@Override
	public ActionListener basicButtonListener() {
		// TODO Auto-generated method stub
		ActionListener al = (e)->{
			
				//if(gameLev.timer.isRunning()){
			if(!isSolutionTesting){
				nMosse++;
				
		    	
				if(!(gameLev instanceof CustomGameLevelCreator))
				gameLev.update(""+nMosse);
		    	
			
            final JButton bt = (JButton)e.getSource();
           
            Pipe t = test.get(bt);
           // PipeImpl next = (PipeImpl) t.getNextTube();
            PipeImpl next = (PipeImpl) ImageLoader.getLoaderInstance().getTube(t.getType()).getNextTube();
            if(!pressedButtons.contains(bt)){
            	pressedButtons.add(bt);
            	contDefaultTube++;
            	
            }
           
           
            //Pair<Integer,Integer> p = test2.get(bt);
            Pair<Integer,Integer> p2 = sol2.get(new Pair<JButton,Pipe>(bt,t));
            	
			
            		try {
    				   
    				   // bt.setIcon(t.getNextImg(0));
            			bt.setIcon(next.getEmptyPipe());
    				    if(test.containsKey(bt)){
    				    	test.remove(bt,t);
    				        sol2.remove(new Pair<JButton,Pipe>(bt,t), p2);
    				    	
    				    	test.put(bt,next);
    				    	
    				    	sol2.put(new Pair<JButton,Pipe>(bt,next), p2);
    				    	
    				    	
    				    	
    				    	
    				    }
    				    
    				  } catch (Exception ex) {
    				    System.out.println(ex);
    				  }
            	
			}else{
			
				btnToChange.setIcon(img);
				SwingUtilities.updateComponentTreeUI(gameLev);
			
		}
        };
		
        return al;
	}

	@Override
	public void checkIncreaseLevel(Player p) {
		// TODO Auto-generated method stub
		if(curr==p.getLevel()&&!isACustomLevel){
			p.setLevel(curr+1);
			curr++;
		}
		else{
			curr++;
		}
		
	}

	@Override
	public void accessNextLevel(String title, String message) {
		if(this.curr==controller.getGameWindowModel().getMaxLevel(gameLev.isACustomLevel)/*|| isACustomLevel*/){
			//JOptionPane.showMessageDialog(gameLev, "Hai raggiunto il massimo dei livelli, torna al menù");
			if(!scoreSaved){
				currentLevel=this.curr;
				saveUserInfo();
				
				saveLevelsScores();
			}
			joptionResult=JOptionPane.showOptionDialog(gameLev, "Hai raggiunto il massimo dei livelli, torna al menù", title, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Quit to menu","Show Level Stats"}, null);
			
			//checkIncreaseLevel(pl);
			switch(joptionResult){
			case 0:{
				
				//gameLev.gm.EnableWindow();
				controller.enableView();
				controller.getView().dispose();
				gameLev.dispose();
				
				break;
			}
			case 1:{
				
				
				gameLev.setEnabled(false);
				
				new LevelStats(this, this.currentLevel, gameLev.isACustomLevel,message,title);
				break;
				
			}default:{
				accessNextLevel(title, message);
			}
			
			
			}

			
			
			
				
			}else{
				if(!scoreSaved){
					currentLevel=this.curr;
					checkIncreaseLevel(pl);
					
					saveUserInfo();
					
					saveLevelsScores();
				}
				//JOptionPane.showConfirmDialog(this,null, message,title,JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE,null,new Object[]{"Next level","Quit to menu","Show Level Statistics"},null);
				joptionResult=JOptionPane.showOptionDialog(gameLev, message, title, JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Next level","Quit to menu","Show Level Stats"}, null);
				
				switch(joptionResult){
				case 0:{
					
					gameLev.dispose();
					
					new StandardGameLevel(this.pl, this.gameLev.gm,curr,gameLev.isACustomLevel);
					break;
				}
				case 1:{
					
					
						
					
					/*gameLev.gm.EnableWindow();*/
					gameLev.dispose();
					controller.enableView();
					//controller.getView().dispose();
					
					break;
				}
				case 2:{
					
					gameLev.setEnabled(false);
					
					new LevelStats(this, this.currentLevel, gameLev.isACustomLevel,message,title);
					break;
				}
				default:{
					accessNextLevel(title, message);
				}
				
				}

			}
		
	}

	@Override
	public void showFailureOptions(String title, String message) {
joptionResult=JOptionPane.showOptionDialog(gameLev, message, title, JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Restart level","Quit to menu"}, null);
		
		switch(joptionResult){
		case 0:{
			inizializeCountersStatistics();
			gameLev.timer.start();
			break;
		}
		case 1:{
			gameLev.timer.stop();
			
			//gameLev.gm.EnableWindow();
			controller.enableView();
			
			gameLev.dispose();
			
			
			break;
		}default:{
			showFailureOptions(title, message);
		}
		
		}
		
	}
	
	@Override
	public int getLines(){
		return this.righe;
	}
	@Override
	public int getColumns(){
		return this.colonne;
	}
	
	

}
