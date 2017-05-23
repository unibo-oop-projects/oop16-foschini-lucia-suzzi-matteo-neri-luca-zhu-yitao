package src.pkgModel.pkgLevels;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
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
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import javafx.event.EventDispatcher;
import src.pkgModel.pkgPlayer.PlayerImpl;
import src.pkgView.GameWindow;

public class PlumberModelImpl implements PlumberModel {
	private static final long serialVersionUID = 1L;
	private boolean isACustomLevel = false;
	int nArrivati=0;
	int nMosse=0,contDefaultTube=0;
	int entered=0;
	int currentLevel;
	int currentLevelScore=0;
	int currentLvlMinScore=0;
	boolean disabled=false,scoreSaved=false;
	
	int righe,colonne;
	 ActionListener progressBarListener;
	 T1 t1 = new T1();
	 
	 
	Map<Pair<JButton,Pipe>,Pair<Integer,Integer>> sol2= new HashMap<>(); //contiene tutti i bottoni della griglia
	
	Map<JButton,Pipe> test = new HashMap<>();//contiene il bottone con il rispettivo tubo
	
	Map<Pair<Pair<String,Integer>,Pair<Integer,Integer>>,Pair<Integer,Integer>> readedSolution = new HashMap<>();//contiene le soluzioni lette dal file
	
	Map<Pair<Pipe,Integer>,Pair<Integer,Integer>> testRead = new HashMap<>();
	
	
	List<Pipe> allTubes = new ArrayList<>();
	List<JButton> pressedButtons = new ArrayList<>();
	boolean wrongTube = false;
	
	File logInFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	//File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	File scoreFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
	JButton btnToChange=null;
	ImageIcon img=null;

	int x;
	int y;
	int correct=0;
	int joptionResult=0;
	int timeLeft=0;
    private GameWindow gm;
    PlayerImpl pl;
    private int curr;
    public GameLevel gameLev;
    
     public PlumberModelImpl(final GameLevel glvl, final int i) {
		// TODO Auto-generated constructor stub
    	 gameLev=glvl;
    	 this.curr = i;
    	 
    	 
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
/*
	@Override
	public void loadImages() {
		 try {
			    LE = new ImageIcon("tubi/LE.png");
			    RE = new ImageIcon("tubi/RE.png");
			    UE = new ImageIcon("tubi/UE.png");
			    DE = new ImageIcon("tubi/SE.png");
			    LF = new ImageIcon("tubi/LF.png");
			    UF = new ImageIcon("tubi/UF.png");
			    RF = new ImageIcon("tubi/RF.png");
			    DF = new ImageIcon("tubi/DF.png");
			    START	 = new ImageIcon("tubi/Beginning.png");
			    FINISH = new ImageIcon("tubi/FINISH.png");
			    VALVE = new ImageIcon("tubi/VALVE.png");
			     t1 = new Pipe(LE,LF, 0,"CL",2,-1);
			     t2 = new Pipe(UE,UF, 1,"CU",1,2);
			     t3 = new Pipe(RE,RF, 2,"CR",-2,1);
			     t4 = new Pipe(DE,DF, 3,"CD",-1,-2);
			    
			    
			     t1.addTubes(t2);
			     t2.addTubes(t3);
			     t3.addTubes(t4);
			    // t4.addTubes(t1);
			    VE = new ImageIcon("tubi/VE.png");
			    VF = new ImageIcon("tubi/VF.png");
			    OE = new ImageIcon("tubi/OE.png");
			    OF = new ImageIcon("tubi/OF.png");
			     t5 = new Pipe(VE,VF, 0,"SV",1,-1);
			     t6 = new Pipe(OE,OF, 1,"SO",2,-2);
			   
			    // t5.addTubes(t6);
			    // t6.addTubes(t5);
			     //t4.addTubes(t5);
			    allTubes.addAll(Arrays.asList(t1,t2,t3,t4));
			    
			  } catch (Exception ex) {
			    System.out.println(ex);
			  }

	}*/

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
					
					
					//if(readedString.length()==1 && Integer.parseInt(readedString)==levelNumber)
					//if(readedString.length()<3 && readedString.equals(levelNumber))
					if(isALvlNumber(readedString) && readedString.equals(levelNumber))
					{
						while((readedString=bfw.readLine()) != null&& !isALvlNumber(readedString)/*readedString.length()!=2*/){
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
		//int numberOfPlayer = readTopTenScores(this.currentLevel, scoreFile);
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
		           		;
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
		                       		//readed=br.readLine();
		                   			insertedScore=true;
		               			}else{
		               				bfw.write(readed);
		                       		bfw.newLine();
		               			}
		               		}else{
		               			bfw.write(readed);
		                   		bfw.newLine();
		               		}
		               		
		               		/*bfw.write(readed);
		               		bfw.newLine();*/
		               		
		               	
		               		
		               	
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

	@Override
	public void createLevelDesign(int lines, int columns, JPanel panel) {
		// TODO Auto-generated method stub
		GridLayout gl = new GridLayout(lines,columns);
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
        					 jb.setIcon(gameLev.allTubes.get(j).getImg());
        					 test.put(jb, gameLev.allTubes.get(j));
            				 
            				 sol2.put(new Pair<JButton,Pipe>(jb,gameLev.allTubes.get(j)), new Pair<Integer,Integer>(x, y));
            				 //jb.addActionListener(al);
        				 }else{
        					 int j= r.nextInt(2);
        					 jb.setIcon(gameLev.allTubes.get(j+4).getImg());
        					 test.put(jb, gameLev.allTubes.get(j+4));
            				
            				 sol2.put(new Pair<JButton,Pipe>(jb,gameLev.allTubes.get(j+4)), new Pair<Integer,Integer>(x, y));
            				// jb.addActionListener(al);
        				 }
        			 }else{ 
        				 //jb.setPreferredSize(new Dimension(67, 64));
        				 //jb.setMaximumSize(new Dimension(67, 64));
        				 int i = r.nextInt(6);
        			
        				 jb.setIcon(gameLev.allTubes.get(i).getImg());
        				 
        				
        				
        				 test.put(jb, gameLev.allTubes.get(i));
        				
        				 sol2.put(new Pair<JButton,Pipe>(jb,gameLev.allTubes.get(i)), new Pair<Integer,Integer>(x, y));
        				 
        			 }
        			  
        			 
        			 jb.addActionListener(basicButtonListener());
        			 jb.setPreferredSize(new Dimension(67, 64));
    				 //c.insets = new Insets(4, 4, 4, 8);
    				 gb.weightx=0;
    				 
    				 gb.fill = GridBagConstraints.REMAINDER;
    				 gb.gridheight=1;
    				 gb.gridwidth=1;
    				 
    				 //c.fill=GridBagConstraints.HORIZONTAL;
    				
    				 gb.gridx = y;
    				 gb.gridy = x+1;
         			//gamePanel.add(jb,c);
        			panel.add(jb,gb);
        			//p.add(jb);
        			//panel = p;
        	}}

	}

	
	@Override
	public ActionListener solutionListener() {
		// TODO Auto-generated method stub
		ActionListener fixedLevelSolution = (s)->{
        	
		       gameLev.timer.stop();
			 int nextLine = 0;
			 int oldLine=0;
			 int oldColumn=0;
		 	int nextColumn = 0;
		 	boolean error=false;
		 	int lastOutput=-1;
		 	int nextInput=1;
		 	int entered=0;
		 	boolean correctT=true;
		 	boolean switched=false;
		 	if(sol2.size()!=0){
		 		//saveUserSolution();
		 		while(correctT){
		 			entered=0;
		 			//for(Map.Entry<Pair<Pair<String,Integer>, Pair<Integer,Integer>>,Pair<Integer,Integer>> s1 : readedSolution.entrySet()){
		 				
		 			for(Map.Entry<Pair<Pipe,Integer>,Pair<Integer,Integer>> s1 : testRead.entrySet()){
		 				if(correctT && s1.getValue().getX()==nextLine && s1.getValue().getY()==nextColumn ){
		 				for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 						if(correctT && s1.getValue().getX()==nextLine && s1.getValue().getY()==nextColumn ){
		 							
		 							if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn && correctT ){
				     				
				     				btnToChange=t.getKey().getX();
				     				int i=0;
				     					entered++;
				     					if((lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0) ){
				     						//t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
				     						
				     						
				     						if((t.getKey().getY().getDir()==s1.getKey().getX().getDir() && t.getValue().getX()==s1.getValue().getX() && t.getValue().getY()==s1.getValue().getY())){
					     						
				     							if(lastOutput+t.getKey().getY().getOutput()==0){
				     								
				     								//nextInput=t.getKey().getY().getOutput();
					     							t.getKey().getY().switchIO();
					     							//
					     							switched=true;
					     						}
					     						
					     						
					     						lastOutput=t.getKey().getY().getOutput();
					     						//lastInput=t.getKey().getY().getInput();
					     						
					     						oldLine=nextLine;
					     						oldColumn=nextColumn;
					     						while(i<=3){
					     							
					     							t.getKey().getY().changeIconOnSolution(switched, nextInput, i);
					     							img=t.getKey().getY().getImg();
					     							t.getKey().getX().doClick();
					     							try {
														Thread.sleep(100);
													} catch (InterruptedException e) {
														// TODO Auto-generated catch block
														e.printStackTrace();
													}
					     							
					     							i++;
					     							
					     						}
					     						switch(t.getKey().getY().getOutput()){
					     							case 1:{
					     							
					     								
					     								
					     									
					     									if(t.getKey().getY().getDir()==0||t.getKey().getY().getDir()==3){
					     										nextInput=-1;
					     									}
					     								nextLine--;
					     								break;
					     							}
					     							case -1:{
					     							
					     								
					     								/*if(t.getKey().getY().getInput()){
					     									
					     										nextInput=-1;
					     										System.out.println("ciao");
					     									
					     								}else{*/
					     								if(t.getKey().getY().getDir()==0||t.getKey().getY().getDir()==1||t.getKey().getY().getDir()==2){
					     									nextInput=1;
					     								}
					     									
					     								nextLine++;
					     								break;
					     							}
					     							case 2:{
					     								if(oldColumn<nextColumn && t.getKey().getY().getDir()==1){
				     										nextInput=-1;
				     										nextColumn++;
				     									}else if(t.getKey().getY().getDir()==0){
				     									nextInput=1;
				     									nextColumn++;
				     									}
				     									else if(switched&& t.getKey().getY().getDir()==2){
					     									
					     									if(oldColumn<nextColumn){
					     										nextInput=1;
					     									}else{
					     									nextInput=-2;
					     									}nextColumn++;
					     								}else{
					     									  
					     									  if(oldColumn<nextColumn){
					     										  nextInput=1;
					     									  }else{
					     										  nextInput=-1;
					     									  }nextColumn--;
					     							    }
					     								
					     								break;
					     							}
					     							case -2:{
					     							
					     								
					     								if( t.getKey().getY().getDir()==1||t.getKey().getY().getDir()==3){
				     										nextInput=1;
				     									}else if(t.getKey().getY().getDir()==0){
				     										nextInput=1;
				     									}else{
				     										nextInput=-1;
				     									}
					     								nextColumn++;
					     								break;
					     							}
					     						
					     						}
					     						switched=false;
				     						
					     					
				     						}else{
				     							error=true;
				     						}
				     						
				     					}else{
				     						error=true;
							     				
							     			}
				     					
				     					
		 							}
				     			
				     				if((nextLine==righe && nextColumn==colonne-1)){
				     					while(contDefaultTube<testRead.size()){
				     						contDefaultTube++;
				     						nMosse++;
				     					}
				     					currentLevelScore = (100*(100-gameLev.progress.getValue()))/nMosse;
				     					pl.updateScore(currentLevelScore);
				     					
				     					accessNextLevel("Level Completed", "Congratulazioni hai vinto, puoi passare oltre......Punteggio: " + this.currentLevelScore);
				     					
				     				correctT=false;
				     				
				     				
				     			}
				     			// or error invece che and
				     			if((((nextColumn==colonne || nextColumn<0 || nextLine==righe||nextLine<0)/*||entered==colonne*righe-2*/) &&correctT/*&& !t.getKey().getY().isPressed()*/) || error /*|| entered==sol2.size()*/ ){
				     				
				     	        	 
				     	        	 
				     	        	 
				     				showFailureOptions("Level failure","Hai creato una inondazione");
				     				
				     				correctT=false;
				     			}
				 			}
				 		
		 				}
				 		}
		 			}
		 		}
		 		
		 			
		 			for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 			      
			        		t.getKey().getX().setIcon(t.getKey().getY().getImg());
			        		}
		 			inizializeCountersStatistics();
		 			nextLine = 0;
		        	 nextColumn = 0;
		        	 
		        	 
		        	 entered=0;
					
		 			correctT=true;
		 		}
		 		
		 		
		 	
		 };
		 return fixedLevelSolution;
	}

	@Override
	public void inizializeCountersStatistics() {
		// TODO Auto-generated method stub

	}

	@Override
	public ActionListener basicButtonListener() {
		// TODO Auto-generated method stub
		ActionListener al = (e)->{
			
				if(gameLev.timer.isRunning()){
				nMosse++;
				
		    	
				if(!(gameLev instanceof CustomGameLevelCreator))
				gameLev.update(""+nMosse);
		    	
			
            final JButton bt = (JButton)e.getSource();
           
            Pipe t = test.get(bt);
            Pipe next = t.getNextTube();
            
            if(!pressedButtons.contains(bt)){
            	pressedButtons.add(bt);
            	contDefaultTube++;
            	
            }
           
           
            //Pair<Integer,Integer> p = test2.get(bt);
            Pair<Integer,Integer> p2 = sol2.get(new Pair<JButton,Pipe>(bt,t));
            	
			
            		try {
    				   
    				    bt.setIcon(t.getNextImg(0));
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
	public void checkIncreaseLevel(PlayerImpl p) {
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
		if(this.curr==gameLev.gm.getMaxLevel(gameLev.isACustomLevel)/*|| isACustomLevel*/){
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
				
				gameLev.gm.EnableWindow();
				
				gameLev.dispose();
				
				break;
			}
			case 1:{
				
				
				gameLev.setEnabled(false);
				
				new LevelStats(this, this.currentLevel, gameLev.isACustomLevel,message,title);
				
				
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
					
					
						
					
					gameLev.gm.EnableWindow();
					
					gameLev.dispose();
					
					break;
				}
				case 2:{
					
					gameLev.setEnabled(false);
					
					new LevelStats(this, this.currentLevel, gameLev.isACustomLevel,message,title);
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
			
			gameLev.gm.EnableWindow();
			gameLev.dispose();
			
			
			break;
		}
		
		}
		
	}
	
	private class T1 extends Thread{
		private boolean stopped = false;
		public void run(){
			while(!stopped){
				System.out.println("ciao");
			this.setPriority(Thread.MAX_PRIORITY);
			SwingUtilities.invokeLater(()->{
				btnToChange.setIcon(img);
			});
			stopped=true;
			//btnToChange.repaint(btnToChange.getBounds());
			}
		}
		
		
	}

}
