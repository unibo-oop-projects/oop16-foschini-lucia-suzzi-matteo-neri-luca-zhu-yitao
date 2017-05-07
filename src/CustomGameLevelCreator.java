package src;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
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

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class CustomGameLevelCreator extends GameLevel{
	
	
	File customSolutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");
	
	Map<Pair<JButton,Tube2>, Pair<Integer,Integer>> customMap = new HashMap<>();
	int x=0,y=0,contatore=0,righe=0,colonne=0;
	JLabel lblRows,lblColumns;
	JTextField txtRows,txtColumns;
	JButton submitChoise, testRun, deleteRun,save;
	JPanel mainP,gridSelection,controlsPanel,gamePanel;
	private GameWindow pgm;
	private int counter=0;
	public CustomGameLevelCreator(final GameWindow gm,final int progressiveIntegerCounter){
		 super();
		 counter=progressiveIntegerCounter;
		 pgm=gm;
		  mainP = new JPanel(new BorderLayout());//pannello principale
		  gridSelection = new JPanel(new FlowLayout());
		  controlsPanel = new JPanel(new GridLayout(0, 1));
		  gamePanel = new JPanel();
		 txtRows = new JTextField("Insert rows");
		 
		 txtColumns = new JTextField("Insert columns");
		 submitChoise= new JButton("Create layout");
		 testRun = new JButton("Test");
		 testRun.setEnabled(false);
		 deleteRun = new JButton("Delete");
		 deleteRun.setEnabled(false);
		 save = new JButton("Save");
		 save.setEnabled(false);
		 gridSelection.add(txtRows);
		 gridSelection.add(txtColumns);
		 gridSelection.add(submitChoise);
		 controlsPanel.add(testRun);
		 controlsPanel.add(deleteRun);
		 controlsPanel.add(save);
		
		 mainP.add(controlsPanel,BorderLayout.EAST);
		
		 mainP.add(gridSelection,BorderLayout.NORTH);
		 //testRun.addActionListener(solutionListener());
		 deleteRun.addActionListener(resetPipeGrid());
		 submitChoise.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				customMap=new HashMap<>();
				//resetMap();
				righe = Integer.parseInt(txtRows.getText());
				colonne = Integer.parseInt(txtColumns.getText());
				// TODO Auto-generated method stub
				txtRows.setText("Insert rows");
				txtColumns.setText("Insert columns");
				createLayout(righe, colonne);
				testRun.setEnabled(true);
				deleteRun.setEnabled(true);
				//mainP.add(gamePanel,BorderLayout.CENTER);
			}
		});
		 ActionListener a = e->{
			 saveCustomLevelLayout();
			 this.dispose();
			 pgm.EnableWindow();
		 };
		 save.addActionListener(a);
		
		 testRun.addActionListener(solutionListener());
		 /*ActionListener al = e->{
			 int nextLine = 1;
		    	int nextColumn = 0;
		    	
		    	//int lastInput=0;
		    	int lastOutput=-1;
		    	//int entered=0;
		    	boolean correctT=true;
		    	boolean switched=false;
		    	if(super.sol2.size()!=0){
		    		
		    		while(correctT){
		    			entered=0;
		    			
		    		for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : super.sol2.entrySet()){
		    			if(correctT ){
		        			if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn ){
		        				entered++;
		        					int tubeX = t.getValue().getX();
		        					int tubeY = t.getValue().getY();
		        					Tube2 pipe = t.getKey().getY();
		        					JButton bt = t.getKey().getX();
		        					Pair<Integer,Integer> coordPair = new Pair<>(tubeX, tubeY);
		        					Pair<JButton,Tube2> tubeSpec = new Pair<>(bt, pipe);
		        					customMap.put(tubeSpec, coordPair);
		        					if(lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0){
		        						if(lastOutput+t.getKey().getY().getOutput()==0){
		        							t.getKey().getY().switchIO();
		        							switched=true;
		        						}
		        					t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
		        					//lastInput=t.getKey().getY().getInput();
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
			        				/*nextLine = 1;
			        	        	 nextColumn = 0;
			        	        	 
			        	        	 lastInput=-1;
			        	        	 entered=0;
			        				resetGrid();
			        				correctT=false;
			        			}
		        					
		        			}
		        			
		        				if(nextLine==righe+1 && nextColumn==colonne-1){
		        				JOptionPane.showMessageDialog(this, "Il livello funziona");
		        				/*nextLine = 1;
		        	        	 nextColumn = 0;
		        	        	 
		        	        	 lastInput=-1;
		        	        	 entered=0;
		        				save.setEnabled(true);
		        				correctT=false;
		        				
		        			}
		        			
		        			if(((nextColumn==colonne || nextColumn<0 || nextLine>=righe+1||nextLine<1)&&correctT)/*)||entered==colonne*righe-2)*/ /*&& !t.getKey().getY().isPressed() ){
		        				JOptionPane.showMessageDialog(this, "Hai creato una inondazione");
		        				/*nextLine = 1;
		        	        	 nextColumn = 0;
		        	        	 
		        	        	 lastInput=0;
		        	        	 entered=0;
		        				resetGrid();
		        				correctT=false;
		        			}
		    			}
		    		
		    			
		    		
		    		}
		    		}
		    		
		    		nextLine = 1;
	        	 nextColumn = 0;
	        	 
	        	 //lastInput=0;
	        	 entered=0;
				correctT=false;
		    			
		    		}
		    		correctT=true; 
		 };
		 testRun.addActionListener(al);*/
		 this.add(mainP);
		 this.getContentPane().add(mainP);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(700, 700);
		this.setVisible(true);
	}
	
	@Override
	public void loadImages(){
		super.loadImages();
		Tube2 t5 = super.getTube("SV");
		Tube2 t6 = super.getTube("SO");
		Tube2 t1 = super.getTube("CL");
		super.t4.addTubes(t5);
		t5.addTubes(t6);
		t6.addTubes(t1);
		super.allTubes.addAll(Arrays.asList(t5,t6));
	}

	
	private void createLayout(final int lines, final int columns){
		
		
		JButton jb;
		JButton jb1 = new JButton();
		 JButton btn1 = new JButton(); 	
		 
		 jb1.setIcon(START);
		 
		 
		 btn1.setIcon(FINISH);
		 
		 
		
		GridBagConstraints c = new GridBagConstraints();
		
		
		 
		if(contatore>0){
			gamePanel.setVisible(false);
			
		}
		
		contatore++;
		
		gamePanel = new JPanel(new GridBagLayout());
		c.fill = GridBagConstraints.HORIZONTAL;
		 c.gridheight=1;
		 c.gridwidth=1;
		 
		 c.gridx = 0;
		 c.gridy = 0;
		gamePanel.add(jb1,c);
		c.fill = GridBagConstraints.HORIZONTAL;
		 c.gridheight=1;
		 c.gridwidth=1;
		 
		 c.gridx = columns-1;
		 c.gridy = lines+1;
		 gamePanel.add(btn1, c);
		gamePanel.setVisible(true);
		//center.add(gamePanel,BorderLayout.CENTER);
		 mainP.add(gamePanel,BorderLayout.CENTER);
		/* ActionListener al = (e)->{
	        	
	            final JButton bt = (JButton)e.getSource();
	           
	            Tube2 t = super.test.get(bt);
	            Tube2 next = t.getNextTube();
	            
	            
	           
	           
	            
	            Pair<Integer,Integer> p2 = super.sol2.get(new Pair<JButton,Tube2>(bt,t));
	            	
				
	            		try {
	    				   
	    				    bt.setIcon(t.getNextImg(0));
	    				    if(super.test.containsKey(bt)){
	    				    	super.test.remove(bt,t);
	    				        super.sol2.remove(new Pair<JButton,Tube2>(bt,t), p2);
	    				    	
	    				    	super.test.put(bt,next);
	    				    	
	    				    	super.sol2.put(new Pair<JButton,Tube2>(bt,next), p2);
	    	
	    				    }else{
	    				    	super.test.put(bt,next);
	    				    	
	    				    	super.sol2.put(new Pair<JButton,Tube2>(bt,next), p2);
	    				    }
	    				    
	    				  } catch (Exception ex) {
	    				    System.out.println(ex);
	    				  }
	            	
				
	        };*/
		for ( x=0;x<=lines;x++){
    		
        	for (  y=0;y<columns;y++){
        			Random r = new Random();
        			 jb=new JButton();
        			 jb.setMaximumSize(new Dimension(67, 64));
        		     
        			 if(x==0&&y==0){
      					
      					
      					x++;
      				
      					 
      				 }
        				
        					 int j= r.nextInt(6);
        					 jb.setIcon(super.allTubes.get(j).getImg());
        					 super.test.put(jb, super.allTubes.get(j));
            				 
            				 super.sol2.put(new Pair<JButton,Tube2>(jb,super.allTubes.get(j)), new Pair<Integer,Integer>(x, y));
            				 
            				
            				 
            				 jb.addActionListener(super.basicButtonListener());
            				 
            				
            				 c.fill = GridBagConstraints.HORIZONTAL;
            				 c.gridheight=1;
            				 c.gridwidth=1;
            				 
            				 
            				
            				 c.gridx = y;
            				 c.gridy = x;
                 			gamePanel.add(jb,c);
            				 
            				
                 			SwingUtilities.updateComponentTreeUI(this);
                 			
        				 
        			 }
		}
        			  
        			 
        			 
        	}
	ActionListener solutionListener(){
		 ActionListener a = e->{
			 int nextLine = 1;
		    	int nextColumn = 0;
		    	
		    	//int lastInput=0;
		    	int lastOutput=-1;
		    	//int entered=0;
		    	boolean correctT=true;
		    	boolean switched=false;
		    	if(super.sol2.size()!=0){
		    		
		    		while(correctT){
		    			entered=0;
		    			
		    		for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : super.sol2.entrySet()){
		    			if(correctT ){
		        			if(t.getValue().getX()==nextLine && t.getValue().getY()==nextColumn ){
		        				entered++;
		        					int tubeX = t.getValue().getX();
		        					int tubeY = t.getValue().getY();
		        					if(tubeX>0){
		        						tubeX--;
		        					}else if(tubeY>0){
		        						tubeY--;
		        					}
		        					Tube2 pipe = t.getKey().getY();
		        					JButton bt = t.getKey().getX();
		        					Pair<Integer,Integer> coordPair = new Pair<>(tubeX, tubeY);
		        					Pair<JButton,Tube2> tubeSpec = new Pair<>(bt, pipe);
		        					customMap.put(tubeSpec, coordPair);
		        					if(lastOutput+t.getKey().getY().getInput()==0 || lastOutput+t.getKey().getY().getOutput()==0){
		        						if(lastOutput+t.getKey().getY().getOutput()==0){
		        							t.getKey().getY().switchIO();
		        							switched=true;
		        						}
		        					t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
		        					//lastInput=t.getKey().getY().getInput();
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
			        				/*nextLine = 1;
			        	        	 nextColumn = 0;
			        	        	 
			        	        	 lastInput=-1;
			        	        	 entered=0;*/
			        				resetGrid();
			        				correctT=false;
			        			}
		        					
		        			}
		        			
		        				if(nextLine==righe+1 && nextColumn==colonne-1){
		        				JOptionPane.showMessageDialog(this, "Il livello funziona");
		        				/*nextLine = 1;
		        	        	 nextColumn = 0;
		        	        	 
		        	        	 lastInput=-1;
		        	        	 entered=0;*/
		        				save.setEnabled(true);
		        				correctT=false;
		        				
		        			}
		        			
		        			if(((nextColumn==colonne || nextColumn<0 || nextLine>=righe+1||nextLine<1)&&correctT)/*)||entered==colonne*righe-2)*/ /*&& !t.getKey().getY().isPressed() */){
		        				JOptionPane.showMessageDialog(this, "Hai creato una inondazione");
		        				/*nextLine = 1;
		        	        	 nextColumn = 0;
		        	        	 
		        	        	 lastInput=0;
		        	        	 entered=0;*/
		        				resetGrid();
		        				correctT=false;
		        			}
		    			}
		    		
		    			
		    		
		    		}
		    		}
		    		
		    		nextLine = 1;
	        	 nextColumn = 0;
	        	 
	        	 //lastInput=0;
	        	 entered=0;
				correctT=false;
		    			
		    		}
		    		correctT=true; 
		    		 
		 };
    return a;
	}
	ActionListener resetPipeGrid(){
		ActionListener a = e->{
			resetGrid();
			
			
		};
		return a;
	}
	void resetGrid(){
		customMap= new HashMap<>();
		for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> t : sol2.entrySet()){
		      
    		t.getKey().getX().setIcon(t.getKey().getY().getImg());
    		
    		}
	}
	void saveCustomLevelLayout(){
		try( 	FileWriter fr = new FileWriter(customSolutionsFile,true);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			bfw.write(counter +" "+ righe + " " + colonne);
			bfw.newLine();
			for(Map.Entry<Pair<JButton,Tube2>, Pair<Integer,Integer>> temp : customMap.entrySet()){
				bfw.write(temp.getKey().getY().getDir()+ " "+ temp.getKey().getY().getType()+ " " + temp.getValue().getX()+" " + temp.getValue().getY()+ " ");
				bfw.newLine();
			}
			customMap = new HashMap<>();
            
            
           
           
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}
	
	
	

}
