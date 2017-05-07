package src;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.Timer;





public class GameLevel extends JFrame{
	private static final long serialVersionUID = 1L;
	private boolean isACustomLevel = false;
	int nArrivati=0;
	int nMosse=0,contDefaultTube=0;
	int entered=0;
	int currentLevel;
	int currentLevelScore=0;
	int currentLvlMinScore=0;
	boolean disabled=false;
	Timer timer;
	int righe,colonne;
	 ActionListener progressBarListener;
	 
	
	Map<Pair<JButton,Tube2>,Pair<Integer,Integer>> sol2= new HashMap<>(); //contiene tutti i bottoni della griglia
	
	Map<JButton,Tube2> test = new HashMap<>();//contiene il bottone con il rispettivo tubo
	
	Map<Pair<Pair<String,Integer>,Pair<Integer,Integer>>,Pair<Integer,Integer>> readedSolution = new HashMap<>();//contiene le soluzioni lette dal file
	
	Map<Pair<Tube2,Integer>,Pair<Integer,Integer>> testRead = new HashMap<>();
	
	
	List<Tube2> allTubes = new ArrayList<>();
	List<JButton> pressedButtons = new ArrayList<>();
	boolean wrongTube = false;
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,VALVE;
	File logInFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	//File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	File scoreFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
	Tube2 t0,t1,t2,t3,t4,t5,t6;

	int x;
	int y;
	int correct=0;
	int joptionResult=0;
	JLabel lblContMosse;
    JLabel lblMosse;
    JProgressBar progress;
    JPanel mainPanel;
    JPanel gameGrid;
    JPanel north;
    JPanel south;
    JPanel labelPanel;
    private GameWindow gm;
    private PlayerImpl pl;
    private int curr;
    
    public GameLevel(){
    	loadImages();
    }
	//public GameLevel( int lines,  int columns, final PlayerImpl player,final GameWindow game,final int currLvl){
    public GameLevel(final PlayerImpl player,final GameWindow game,final int currLvl,boolean custom){
		   	
		this.gm=game;
		this.curr=currLvl;
		pl=player;
		this.isACustomLevel=custom;
		 loadImages();
		 if(!isACustomLevel){
			 readSolutions(gm.getFixedFile());
		 }else{
			 readSolutions(gm.getCustomFile());
		 }
		
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(righe*120, colonne*120);
        mainPanel = new JPanel(new BorderLayout());
        gameGrid = new JPanel(new GridLayout(righe,colonne));
        
        north = new JPanel(new BorderLayout());
        south = new JPanel(new BorderLayout());
        labelPanel = new JPanel(new FlowLayout());
        lblContMosse = new JLabel();
        lblMosse = new JLabel("N° mosse eseguite: ");
        progress = new JProgressBar();
        progress.setStringPainted(true);
        this.getContentPane().add(BorderLayout.CENTER,gameGrid);
       
        //readSolutions(solutionsFile, this.curr);
        
        createLevelDesign(righe, colonne, gameGrid);
        
		
		
        
      
        progressBarListener = (pb)->{
        	if(progress.getValue()<100){
        		progress.setValue(progress.getValue()+5);
        	}else{
        		showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        		
        	}
        };
        timer=new Timer(1000,progressBarListener);
       
        
        
 
 timer.start();
 JButton jb = new JButton();
 JButton btn1 = new JButton(); 	
 
 jb.setIcon(START);
 
 
 btn1.setIcon(FINISH);
 jb.addActionListener(solutionListener());
 labelPanel.add(lblMosse);
 labelPanel.add(lblContMosse);
 
 labelPanel.add(progress);
 north.add(jb,BorderLayout.WEST);
 north.add(labelPanel,BorderLayout.CENTER);
 south.add(btn1,BorderLayout.EAST);

 mainPanel.add(north,BorderLayout.NORTH); 
 mainPanel.add(gameGrid,BorderLayout.CENTER);
 mainPanel.add(south,BorderLayout.SOUTH);
 inizializeCountersStatistics();
 this.getContentPane().add(mainPanel);
 		
        	
 		
        this.setVisible(true);
    
	}
	private void saveUserSolution(){
		String readed,name,newString="";
		String newL = new String(""+pl.getLevel()); 
		String[] line;
		/*currentLevelScore = nMosse*(100-progress.getValue());
		pl.updateScore(currentLevelScore);*/
		File temp = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "tempLogin.txt");
		
		try( 	FileWriter fr = new FileWriter(temp);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			
			FileReader read = new FileReader(logInFile);
            BufferedReader br = new BufferedReader(read);
            while((readed=br.readLine())!=null){
            	
            	line = readed.split(" ");
            	name=line[0];
            	int oldScore = Integer.parseInt(line[3]);
            	int index = readed.indexOf(line[2]);
            	if(name.equals(pl.getName())){
            		
            		if(currentLevelScore>oldScore){
            			newString = readed.substring(0, index) + newL +" "+ currentLevelScore;
            		}else{
            			//newString=readed.replace(line[2], newL);
            			newString = readed.substring(0, index) + newL +" "+ oldScore;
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
		
	}
	public int readTopTenScores(final int levelNumber,final File f){
		int counter=0;
		int minScore=0;
		int tempScore;
		String readedString;
		String[] line;
		boolean readCompleted=false;
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfw = new BufferedReader(fr)){
			
				while(!readCompleted&&(readedString=bfw.readLine())!=null){
					
					
					if(readedString.length()==1 && Integer.parseInt(readedString)==levelNumber)
					{
						while((readedString=bfw.readLine()) != null&& readedString.length()!=1){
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
	
	//TODO leggere il num di record x livello, se < 10 fai append del nuovo score, altrimenti cerca il minimo.
	public void saveLevelsScores(){
		int numberOfPlayer = readTopTenScores(this.currentLevel, scoreFile);
		String readed,newString="";
		 		String[] line;
		boolean insertedScore=false;
		File temp = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "tmpScore.txt");
		
		try( 	FileWriter fr = new FileWriter(temp);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			FileReader read = new FileReader(scoreFile);
           BufferedReader br = new BufferedReader(read);
           //readed=br.readLine();
           int level = 0;
           
           while((readed=br.readLine())!=null){
           	
           	if(readed.length()==1){
           		bfw.write(readed);
           		bfw.newLine();
           		level = Integer.parseInt(readed);
           		readed=br.readLine();
           		/*newString = readed;*/
           	}
           	if(level==this.currentLevel){
           		//readed=br.readLine();
           		line = readed.split(" ");
               	
               	
               	
               		
               		if(numberOfPlayer<2&&!insertedScore){
               			newString = pl.getName() + " " + currentLevelScore;
               			bfw.write(newString);
                   		bfw.newLine();
                   		bfw.write(readed);
                   		bfw.newLine();
               			insertedScore=true;
               			
               		}else if(numberOfPlayer>=2){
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
           	
           if(numberOfPlayer==0){
        	   
        	   bfw.write(""+currentLevel);
          		bfw.newLine();
          		bfw.write(pl.getName()+ " " + this.currentLevelScore);
          		bfw.newLine();
           }
           br.close();
           scoreFile.delete();
          
          
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		 
		}
		temp.renameTo(scoreFile);
		
	}
	public  void readSolutions(final File f){
		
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
					 Pair<Tube2,Integer> tubePair= new Pair<>(getTube(style), cont++);
					 testRead.put(tubePair, p);
					 readedSolution.put(new Pair<Pair<String,Integer>,Pair<Integer,Integer>>(p1,p), p);
					
			
				
			}
					
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		foundLevel=false;
		
		
	}
	public void loadImages(){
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
			     t1 = new Tube2(LE,LF, 0,"CL",2,-1);
			     t2 = new Tube2(UE,UF, 1,"CU",1,2);
			     t3 = new Tube2(RE,RF, 2,"CR",-2,1);
			     t4 = new Tube2(DE,DF, 3,"CD",-1,-2);
			    
			    
			     t1.addTubes(t2);
			     t2.addTubes(t3);
			     t3.addTubes(t4);
			    // t4.addTubes(t1);
			    VE = new ImageIcon("tubi/VE.png");
			    VF = new ImageIcon("tubi/VF.png");
			    OE = new ImageIcon("tubi/OE.png");
			    OF = new ImageIcon("tubi/OF.png");
			     t5 = new Tube2(VE,VF, 0,"SV",1,-1);
			     t6 = new Tube2(OE,OF, 1,"SO",2,-2);
			   
			    // t5.addTubes(t6);
			    // t6.addTubes(t5);
			     //t4.addTubes(t5);
			    allTubes.addAll(Arrays.asList(t1,t2,t3,t4));
			    
			  } catch (Exception ex) {
			    System.out.println(ex);
			  }
		
		
	}
	
	public  void createLevelDesign(final int lines, final int columns, final JPanel panel){
		JButton jb;
		for ( x=0;x<lines;x++){
    		
        	for (  y=0;y<columns;y++){
        			Random r = new Random();
        			 jb=new JButton();
        			  if(readedSolution.containsValue(new Pair<Integer,Integer>(x,y))){
        				 
        				 
        				 if(readedSolution.entrySet().stream().anyMatch(z->z.getValue().getX() ==x && z.getValue().getY()==y && z.getKey().getX().getX().substring(0, 1).equals("C"))){
        					 int j= r.nextInt(4);
        					 jb.setIcon(allTubes.get(j).getImg());
        					 test.put(jb, allTubes.get(j));
            				 
            				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(j)), new Pair<Integer,Integer>(x, y));
            				 //jb.addActionListener(al);
        				 }else{
        					 int j= r.nextInt(2);
        					 jb.setIcon(allTubes.get(j+4).getImg());
        					 test.put(jb, allTubes.get(j+4));
            				
            				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(j+4)), new Pair<Integer,Integer>(x, y));
            				// jb.addActionListener(al);
        				 }
        			 }else{ 
        				 jb.setSize(67, 64);
        				 int i = r.nextInt(6);
        			
        				 jb.setIcon(allTubes.get(i).getImg());
        				 
        				
        				
        				 test.put(jb, allTubes.get(i));
        				
        				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(i)), new Pair<Integer,Integer>(x, y));
        				 
        			 }
        			  
        			 /* ActionListener al = (e)->{
        		        	nMosse++;
        		        	lblContMosse.setText(" "+nMosse);
        		            final JButton bt = (JButton)e.getSource();
        		           
        		            Tube2 t = test.get(bt);
        		            Tube2 next = t.getNextTube();
        		            
        		            
        		           
        		           
        		            //Pair<Integer,Integer> p = test2.get(bt);
        		            Pair<Integer,Integer> p2 = sol2.get(new Pair<JButton,Tube2>(bt,t));
        		            	
        					
        		            		try {
        		    				   
        		    				    bt.setIcon(t.getNextImg(0));
        		    				    if(test.containsKey(bt)){
        		    				    	test.remove(bt,t);
        		    				        sol2.remove(new Pair<JButton,Tube2>(bt,t), p2);
        		    				    	
        		    				    	test.put(bt,next);
        		    				    	//next.switchIO();
        		    				    	sol2.put(new Pair<JButton,Tube2>(bt,next), p2);
        		    				    	
        		    				    	//System.out.print(sol2.size());
        		    				    	
        		    				    	
        		    				    }
        		    				    
        		    				  } catch (Exception ex) {
        		    				    System.out.println(ex);
        		    				  }
        		            	
        					
        		        };*/
        			 jb.addActionListener(basicButtonListener());
        			panel.add(jb);
        	}}
    	}
	
	ActionListener basicButtonListener(){
		
		ActionListener al = (e)->{
			if(!isACustomLevel){
				
				nMosse++;
				
		    	lblContMosse.setText(" "+nMosse);
		    	
			}
            final JButton bt = (JButton)e.getSource();
           
            Tube2 t = test.get(bt);
            Tube2 next = t.getNextTube();
            
            if(!pressedButtons.contains(bt)){
            	pressedButtons.add(bt);
            	contDefaultTube++;
            	
            }
           
           
            //Pair<Integer,Integer> p = test2.get(bt);
            Pair<Integer,Integer> p2 = sol2.get(new Pair<JButton,Tube2>(bt,t));
            	
			
            		try {
    				   
    				    bt.setIcon(t.getNextImg(0));
    				    if(test.containsKey(bt)){
    				    	test.remove(bt,t);
    				        sol2.remove(new Pair<JButton,Tube2>(bt,t), p2);
    				    	
    				    	test.put(bt,next);
    				    	//next.switchIO();
    				    	sol2.put(new Pair<JButton,Tube2>(bt,next), p2);
    				    	
    				    	//System.out.print(sol2.size());
    				    	
    				    	
    				    }
    				    
    				  } catch (Exception ex) {
    				    System.out.println(ex);
    				  }
            	
			
        };
        return al;
	}
	
	public Tube2 getTube(String tubeType){
		Tube2 tube=null;
		switch(tubeType){
			case "CL":{
				tube = t1;
				break;
			}
			case "CU":{
				tube = t2;
				break;
			}
			case "CR":{
				tube = t3;
				break;
			}
			case "CD":{
				tube = t4;
				break;
			}
			case "SV":{
				tube = t5;
				break;
			}
			case "SO":{
				tube = t6;
				break;
			}
		}
		return tube;
	}
	
	private ActionListener solutionListener(){
		 ActionListener fixedLevelSolution = (s)->{
        	
		       timer.stop();
			 int nextLine = 0;
		 	int nextColumn = 0;
		 	boolean error=false;
		 	int lastOutput=-1;
		 	int lastInput=1;
		 	int entered=0;
		 	boolean correctT=true;
		 	boolean switched=false;
		 	if(sol2.size()!=0){
		 		//saveUserSolution();
		 		while(correctT){
		 			entered=0;
		 			//for(Map.Entry<Pair<Pair<String,Integer>, Pair<Integer,Integer>>,Pair<Integer,Integer>> s1 : readedSolution.entrySet()){
		 				
		 			for(Map.Entry<Pair<Tube2,Integer>,Pair<Integer,Integer>> s1 : testRead.entrySet()){
		 				if(correctT && s1.getValue().getX()==nextLine && s1.getValue().getY()==nextColumn ){
		 				for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 						if(correctT && s1.getValue().getX()==nextLine && s1.getValue().getY()==nextColumn ){
		 							
		 							if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn && correctT ){
				     				
				     				
				     					entered++;
				     					if((lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0) ){
				     						t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
				     						if((t.getKey().getY().getDir()==s1.getKey().getX().getDir() && t.getValue().getX()==s1.getValue().getX() && t.getValue().getY()==s1.getValue().getY())){
					     						if(lastOutput+t.getKey().getY().getOutput()==0){
					     							t.getKey().getY().switchIO();
					     							switched=true;
					     						}
					     						
					     						
					     						lastOutput=t.getKey().getY().getOutput();
					     						lastInput=t.getKey().getY().getInput();
					     					
					     						switch(t.getKey().getY().getOutput()){
					     							case 1:{
					     							
					     								nextLine--;
					     							
					     								break;
					     							}
					     							case -1:{
					     							
					     								nextLine++;
					     								break;
					     							}
					     							case 2:{
					     								if(switched&& t.getKey().getY().getDir()==2){
					     									nextColumn++;
					     								}else{
					     									  nextColumn--;
					     							    }
					     								break;
					     							}
					     							case -2:{
					     							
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
				     					currentLevelScore = (30-nMosse)*(100-progress.getValue());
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
		 		
		 			
		 			for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
		 			      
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
	private void inizializeCountersStatistics(){
		
		progress.setValue(0);
		
		lblContMosse.setText("0");
		nMosse=0;
	}
	private void showFailureOptions(String title,String message){
		
		joptionResult=JOptionPane.showOptionDialog(this, message, title, JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Restart level","Quit to menu"}, null);
		
		switch(joptionResult){
		case 0:{
			inizializeCountersStatistics();
			timer.start();
			break;
		}
		case 1:{
			timer.stop();
			//saveUserSolution();
			gm.EnableWindow();
			this.dispose();
			
			
			break;
		}
		
		}
	}
	private void accessNextLevel(String title,String message){
		currentLevel=this.curr;
		if(curr==gm.getMaxLevel(this.isACustomLevel)/*|| isACustomLevel*/){
		JOptionPane.showMessageDialog(this, "Hai raggiunto il massimo dei livelli, torna al menù");
			//checkIncreaseLevel(pl);
		saveUserSolution();
		
		saveLevelsScores();
		this.dispose();
			//saveUserSolution();
			gm.EnableWindow();
		}/*else if(isACustomLevel){
			
		}*/else{
			joptionResult=JOptionPane.showOptionDialog(this, message, title, JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Next level","Quit to menu"}, null);
			
			switch(joptionResult){
			case 0:{
				//this.pl.setLevel(pl.getLevel()+1);
				this.dispose();
				//this.pl.setLevel(pl.getLevel()+1);
				//new TEST2(4, 4,System.getProperty("user.dir") + System.getProperty("file.separator") + "p2.txt");
				//new TEST2(righe+1, colonne+1,currentLevel+1);
				
				checkIncreaseLevel(pl);
				saveUserSolution();
				
				saveLevelsScores();
				
				//new StaticGameLevel(righe+1, colonne+1, this.pl, this.gm,curr);
				new StaticGameLevel(this.pl, this.gm,curr,isACustomLevel);
				break;
			}
			case 1:{
				
				checkIncreaseLevel(pl);
				
				saveUserSolution();
				saveLevelsScores();
				
				gm.EnableWindow();
				//this.pl.setLevel(this.pl.getLevel()+1);
				this.dispose();
				
				break;
			}
			
			}

		}
	}
	void checkIncreaseLevel(final PlayerImpl p){
		if(curr==p.getLevel()){
			p.setLevel(curr+1);
			curr++;
		}
		else{
			curr++;
		}
			
		
	}
	

}
