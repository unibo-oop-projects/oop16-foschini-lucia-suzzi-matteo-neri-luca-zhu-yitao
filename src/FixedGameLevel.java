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
import javax.swing.Timer;





public class FixedGameLevel extends JFrame{
	private static final long serialVersionUID = 1L;
	int nArrivati=0;
	int nMosse=0;
	int entered=0;
	int currentLevel;
	boolean disabled=false;
	Timer timer;
	int righe,colonne;
	 ActionListener progressBarListener;
	
	Map<Pair<JButton,Tube2>,Pair<Integer,Integer>> sol2= new HashMap<>(); //contiene tutti i bottoni della griglia
	
	Map<JButton,Tube2> test = new HashMap<>();//contiene il bottone con il rispettivo tubo
	
	Map<Pair<Pair<String,Integer>,Pair<Integer,Integer>>,Pair<Integer,Integer>> readedSolution = new HashMap<>();//contiene le soluzioni lette dal file
	
	Map<Pair<Tube2,Integer>,Pair<Integer,Integer>> testRead = new HashMap<>();
	//TODO aggiungere x e y ai tubi, rimuovere le mappe e sostituire con le liste
	
	List<Tube2> allTubes = new ArrayList<>();
	boolean wrongTube = false;
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,VALVE;
	File f = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumber.txt");
	File f1 = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	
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
    
	public FixedGameLevel( int lines,  int columns, int levelNumber){
		
		this.righe=lines;
		this.colonne=columns;
		
		this.currentLevel=levelNumber;
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(lines*120, columns*120);
        mainPanel = new JPanel(new BorderLayout());
        gameGrid = new JPanel(new GridLayout(lines,columns));
        north = new JPanel(new BorderLayout());
        south = new JPanel(new BorderLayout());
        labelPanel = new JPanel(new FlowLayout());
        lblContMosse = new JLabel();
        lblMosse = new JLabel("N° mosse eseguite: ");
        progress = new JProgressBar();
        progress.setStringPainted(true);
        this.getContentPane().add(BorderLayout.CENTER,gameGrid);
       
        
		
		
        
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
		     t4.addTubes(t1);
		    VE = new ImageIcon("tubi/VE.png");
		    VF = new ImageIcon("tubi/VF.png");
		    OE = new ImageIcon("tubi/OE.png");
		    OF = new ImageIcon("tubi/OF.png");
		     t5 = new Tube2(VE,VF, 0,"SV",1,-1);
		     t6 = new Tube2(OE,OF, 1,"SO",2,-2);
		   
		     t5.addTubes(t6);
		     t6.addTubes(t5);
		     //t4.addTubes(t5);
		    allTubes.addAll(Arrays.asList(t1,t2,t3,t4,t5,t6));
		    
		  } catch (Exception ex) {
		    System.out.println(ex);
		  }
        
         progressBarListener = (pb)->{
        	if(progress.getValue()<100){
        		progress.setValue(progress.getValue()+5);
        	}else{
        		showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        		
        	}
        };
        timer=new Timer(1000,progressBarListener);
       
        
        
        ActionListener al = (e)->{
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
            	
			
        };
        ActionListener customLevelSolution = (s)->{
        	
        	int nextLine = 1;
        	int nextColumn = 0;
        	
        	int lastInput=0;
        	int lastOutput=-1;
        	int entered=0;
        	boolean correctT=true;
        	boolean switched=false;
        	if(sol2.size()!=0){
        		saveUserSolution();
        		while(correctT){
        			entered=0;
        			
        		for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
        			if(correctT ){
	        			if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn ){
	        				entered++;
	        				
	        				
	        					if(lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0){
	        						if(lastOutput+t.getKey().getY().getOutput()==0){
	        							t.getKey().getY().switchIO();
	        							switched=true;
	        						}
	        					t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
	        					lastInput=t.getKey().getY().getInput();
	        					lastOutput=t.getKey().getY().getOutput();
	        					
	        					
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
		        				JOptionPane.showMessageDialog(this, "Hai creato una inondazione");
		        				nextLine = 1;
		        	        	 nextColumn = 0;
		        	        	 
		        	        	 lastInput=-1;
		        	        	 entered=0;
		        				correctT=false;
		        			}
	        					
	        			}
	        			
	        				if(nextLine==lines-1 && nextColumn==columns-1){
	        				JOptionPane.showMessageDialog(this, "Complimenti");
	        				nextLine = 1;
	        	        	 nextColumn = 0;
	        	        	 
	        	        	 lastInput=-1;
	        	        	 entered=0;
	        				correctT=false;
	        				
	        			}
	        			
	        			if(((nextColumn==columns || nextColumn<0 || nextLine==lines||nextLine<0)||entered==columns*lines-2) && !t.getKey().getY().isPressed() ){
	        				JOptionPane.showMessageDialog(this, "Hai creato una inondazione");
	        				nextLine = 1;
	        	        	 nextColumn = 0;
	        	        	 
	        	        	 lastInput=0;
	        	        	 entered=0;
	        				correctT=false;
	        			}
        			}
        		
        			
        		
        		}
        		}
        		
        			
        			for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
        			      
    	        		t.getKey().getX().setIcon(t.getKey().getY().getImg());
    	        		}
        			correctT=true;
        		}
        		
        		
        	
        };
        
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
 		saveUserSolution();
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
		     			
		     				if((nextLine==lines && nextColumn==columns-1)){
		     					accessNextLevel("Level Completed", "Congratulazioni hai vinto, puoi passare oltre");
		     					
		     				correctT=false;
		     				
		     				
		     			}
		     			
		     			if((((nextColumn==columns || nextColumn<0 || nextLine==lines||nextLine<0)||entered==columns*lines-2) && !t.getKey().getY().isPressed()) || error /*|| entered==sol2.size()*/ ){
		     				
		     	        	 
		     	        	 
		     	        	 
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
        		
        		
 readSolutions();
 timer.start();
 JButton jb = new JButton();
 JButton btn1 = new JButton(); 	
 
 jb.setIcon(START);
 
 
 btn1.setIcon(FINISH);
 jb.addActionListener(fixedLevelSolution);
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
 		
        	for ( x=0;x<lines;x++){
        		
            	for ( y=0;y<columns;y++){
            			Random r = new Random();
            			 jb=new JButton();
            			  if(readedSolution.containsValue(new Pair<Integer,Integer>(x,y))){
            				 
            				 
            				 if(readedSolution.entrySet().stream().anyMatch(z->z.getValue().getX() ==x && z.getValue().getY()==y && z.getKey().getX().getX().substring(0, 1).equals("C"))){
            					 int j= r.nextInt(4);
            					 jb.setIcon(allTubes.get(j).getImg());
            					 test.put(jb, allTubes.get(j));
                				 
                				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(j)), new Pair<Integer,Integer>(x, y));
                				 jb.addActionListener(al);
            				 }else{
            					 int j= r.nextInt(2);
            					 jb.setIcon(allTubes.get(j+4).getImg());
            					 test.put(jb, allTubes.get(j+4));
                				
                				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(j+4)), new Pair<Integer,Integer>(x, y));
                				 jb.addActionListener(al);
            				 }
            			 }else{ 
            				 jb.setSize(67, 64);
            				 int i = r.nextInt(6);
            			
            				 jb.setIcon(allTubes.get(i).getImg());
            				 
            				
            				
            				 test.put(jb, allTubes.get(i));
            				
            				 sol2.put(new Pair<JButton,Tube2>(jb,allTubes.get(i)), new Pair<Integer,Integer>(x, y));
            				 jb.addActionListener(al);
            			 }
        				 
            			gameGrid.add(jb);
            	}
        	}
        	
        this.setVisible(true);
    
	}
	private void saveUserSolution(){
		try( 	FileWriter fr = new FileWriter(f);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
				bfw.write(t.getKey().getY().getDir()+ " " + t.getKey().getY().getType() + " " + t.getValue().getX() + " " + t.getValue().getY());
				bfw.newLine();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	private  void readSolutions(){
		
		String style,readedString;
		int cont=0;
		int dir,x,y,levelNumber;
		
		boolean foundLevel=false;
		try( 	FileReader fr = new FileReader(f1);
				BufferedReader bfw = new BufferedReader(fr)){
			readedString=bfw.readLine();
			levelNumber=Integer.parseInt(readedString);
			
			while(!foundLevel){
				if(levelNumber==currentLevel){
					foundLevel=true;
				}else{
					readedString=bfw.readLine();
					if(readedString.length()==1){
						levelNumber=Integer.parseInt(readedString);
						;
					}
				}
				
			}
			
				
			
				while((readedString=bfw.readLine())!=null && readedString.length()>1){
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
	private Tube2 getTube(String tubeType){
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
			this.dispose();
			
			break;
		}
		
		}
	}
	private void accessNextLevel(String title,String message){
		
		joptionResult=JOptionPane.showOptionDialog(this, message, title, JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, new Object[]{"Next level","Quit to menu"}, null);
		
		switch(joptionResult){
		case 0:{
			
			this.dispose();
			
			//new TEST2(4, 4,System.getProperty("user.dir") + System.getProperty("file.separator") + "p2.txt");
			new TEST2(righe+1, colonne+1,currentLevel+1);
			
			break;
		}
		case 1:{
			this.dispose();
			break;
		}
		
		}
	}

}
