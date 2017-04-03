package src;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;



public class TEST extends JFrame{
	private static final long serialVersionUID = 1L;
	int nArrivati=0;
	int entered=0;
	boolean disabled=false;
	
	Map<Pair<JButton,Tube>,Pair<Integer,Integer>> sol2= new HashMap<>();
	Map<Pair<String,Integer>,Pair<Integer,Integer>> programmerSolutions = new HashMap<>();
	Map<JButton,Tube> test = new HashMap<>();
	Map<JButton,Pair<Integer,Integer>> test2 = new HashMap<>();
	
	Map<Pair<Pair<String,Integer>,Pair<Integer,Integer>>,Pair<Integer,Integer>> p2 = new HashMap<>();
	
	
	Map<JButton,Tube> sol = new HashMap<>();
	
	List<Tube> allTubes = new ArrayList<>();
	boolean wrongTube = false;
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,SE,UE,LF,UF,RF,DF;
	ImageIcon VALVE;
	File f = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumber.txt");
	File f1 = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	
	Tube t0,t1,t2,t3,t4,t5,t6;

	int x;
	int y;
	int correct=0;
	
	public TEST( int lines,  int rows){
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(lines*90, rows*90);
        JPanel panel = new JPanel(new GridLayout(lines,rows));
        this.getContentPane().add(BorderLayout.CENTER,panel);
        
        try {
		    LE = new ImageIcon("tubi/LE.png");
		    RE = new ImageIcon("tubi/RE.png");
		    UE = new ImageIcon("tubi/UE.png");
		    SE = new ImageIcon("tubi/SE.png");
		    LF = new ImageIcon("tubi/LF.png");
		    UF = new ImageIcon("tubi/UF.png");
		    RF = new ImageIcon("tubi/RF.png");
		    DF = new ImageIcon("tubi/DF.png");
		    VALVE = new ImageIcon("tubi/VALVE.png");
		     
		     t1 = new Tube(LE,LF, 0,"CL");
		     t2 = new Tube(UE,UF, 1,"CU ");
		     t3 = new Tube(RE,RF, 2,"CR ");
		     t4 = new Tube(SE,DF, 3,"CD");
		    
		    
		     t1.addTubes(t2);
		     t2.addTubes(t3);
		     t3.addTubes(t4);
		     t4.addTubes(t1);
		    VE = new ImageIcon("tubi/VE.png");
		    VF = new ImageIcon("tubi/VF.png");
		    OE = new ImageIcon("tubi/OE.png");
		    OF = new ImageIcon("tubi/OF.png");
		     t5 = new Tube(VE,VF, 0,"SV");
		     t6 = new Tube(OE,OF, 1,"SO");
		   
		     t5.addTubes(t6);
		     t6.addTubes(t5);
		     
		    allTubes.addAll(Arrays.asList(t1,t2,t3,t4,t5,t6));
		    
		  } catch (Exception ex) {
		    System.out.println(ex);
		  }
        
        ActionListener al = (e)->{
        
            final JButton bt = (JButton)e.getSource();
            
            Tube t = test.get(bt);
            Tube next = t.getNextTube();
            
            
           
           
            Pair<Integer,Integer> p = test2.get(bt);
          
            	
			
            		try {
    				   
    				    bt.setIcon(t.getNextImg(0));
    				    if(test.containsKey(bt)){
    				    	test.remove(bt,t);
    				        sol2.remove(new Pair<JButton,Tube>(bt,t), p);
    				    	
    				    	test.put(bt,next);
    				    	
    				    	sol2.put(new Pair<JButton,Tube>(bt,next), p);
    				    	
    				    	//System.out.print(sol2.size());
    				    	
    				    	
    				    }
    				    
    				  } catch (Exception ex) {
    				    System.out.println(ex);
    				  }
            	
			
        };
        ActionListener solution = (s)->{
        	
        	
        	if(sol2.size()!=0){
        		saveUserSolution();
        		
        		for(Map.Entry<Pair<JButton,Tube>, Pair<Integer,Integer>> t : sol2.entrySet()){
        		
        			//for(Map.Entry<Pair<String,Integer>, Pair<Integer,Integer>> s1 : programmerSolutions.entrySet()){
        			for(Map.Entry<Pair<Pair<String,Integer>, Pair<Integer,Integer>>,Pair<Integer,Integer>> s1 : p2.entrySet()){
        				//if(t.getKey().getY().isPressed()){
        				int d1 = t.getKey().getY().getDir();
        				int d2= s1.getKey().getX().getY();
        				
        				int x1 = t.getValue().getX();
        				int x2 = s1.getValue().getX();
        				int y1 = t.getValue().getY();
        				int y2 = s1.getValue().getY();
        					if((d1 == d2)&& (x1 == x2) && (y1==y2)){
        					  
        						  t.getKey().getX().setIcon(t.getKey().getY().getFullTube());
        						  correct++;
        					 
        					}/*else{
        						wrongTube=true;
        						
        						
        					}*/
        				
        			//}
        			
        		}
        			//wrongTube=true;
        		
        		
        		}
        		if(correct!= p2.size()){
        			wrongTube=true;
        		}
        	}if(wrongTube == false && sol2.size()!=0){
        		JOptionPane.showMessageDialog(this, "Complimenti");
        		correct=0;
        		wrongTube=false;
        		for(Map.Entry<Pair<JButton,Tube>, Pair<Integer,Integer>> t : sol2.entrySet()){
        		
        			
	        		t.getKey().getX().setIcon(t.getKey().getY().getImg());
	        		}
        		
        	}else{
        	
        		JOptionPane.showMessageDialog(this, "Hai creato una inondazione");
        		correct=0;
        		for(Map.Entry<Pair<JButton,Tube>, Pair<Integer,Integer>> t : sol2.entrySet()){
      
	        		t.getKey().getX().setIcon(t.getKey().getY().getImg());
	        		}
        		wrongTube=false;
        	}
        	
				
			
        	sol2 = new HashMap<>();
        };
        
        	
        	//for(Map.Entry<Pair<String,Integer>,Pair<Integer,Integer>> t : programmerSolutions.entrySet()){
        		
        		
        		
        	//}
        readSolutions();
        	for ( x=0;x<lines;x++){
        		
            	for ( y=0;y<rows;y++){
            			Random r = new Random();
            			 JButton jb = new JButton();
            			 if((x==0 && y==0) || (x==lines-1 && y == rows-1)){
            				 jb.setIcon(VALVE);
            				 jb.addActionListener(solution);
            				 
            			 }//else if(programmerSolutions.containsValue(new Pair<Integer,Integer>(x,y))){					sol 1 
            			 else if(p2.containsValue(new Pair<Integer,Integer>(x,y))){
            				 
            				 // sol 2
            				 //if(programmerSolutions.entrySet().stream().anyMatch(z->z.getValue().getX() ==x && z.getValue().getY()==y && z.getKey().getX().substring(0,1).equals("C"))){
            				 if(p2.entrySet().stream().anyMatch(z->z.getValue().getX() ==x && z.getValue().getY()==y && z.getKey().getX().getX().substring(0, 1).equals("C"))){
            					 int j= r.nextInt(4);
            					 jb.setIcon(allTubes.get(j).getImg());
            					 test.put(jb, allTubes.get(j));
                				 test2.put(jb, new Pair<Integer,Integer>(x, y));
                				 jb.addActionListener(al);
            				 }else{
            					 int j= r.nextInt(2);
            					 jb.setIcon(allTubes.get(j+4).getImg());
            					 test.put(jb, allTubes.get(j+4));
                				 test2.put(jb, new Pair<Integer,Integer>(x, y));
                				 jb.addActionListener(al);
            				 }
            			 }else{ 
            				 jb.setSize(67, 64);
            				 int i = r.nextInt(6);
            			
            				 jb.setIcon(allTubes.get(i).getImg());
            				 
            				
            				
            				 test.put(jb, allTubes.get(i));
            				 test2.put(jb, new Pair<Integer,Integer>(x, y));
            				 jb.addActionListener(al);
            			 }
        				 
            			panel.add(jb);
            	}
        	}
        this.setVisible(true);
    
	}
	private void saveUserSolution(){
		try( 	FileWriter fr = new FileWriter(f);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			for(Map.Entry<Pair<JButton,Tube>, Pair<Integer,Integer>> t : sol2.entrySet()){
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
		
		int dir,x,y;
		try( 	FileReader fr = new FileReader(f1);
				BufferedReader bfw = new BufferedReader(fr)){
			
				while((readedString=bfw.readLine())!=null){
					 style=readedString.substring(2, 4);
					 
					 dir = Integer.parseInt(readedString.substring(0, 1));
					 
					 x = Integer.parseInt(readedString.substring(5, 6));
					
					 y = Integer.parseInt(readedString.substring(7, 8));
					
					 Pair<Integer,Integer> p = new Pair<>(x,y);
					 Pair<String,Integer> p1 = new Pair<>(style,dir);
					 
					 programmerSolutions.put(p1, p);
					 p2.put(new Pair<Pair<String,Integer>,Pair<Integer,Integer>>(p1,p), p);
					
				}
					
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	

}
