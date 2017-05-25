package src.pkgModel.pkgLevels;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgView.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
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

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import com.sun.prism.Graphics;



public class CustomGameLevelCreator extends GameLevel{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2486333993160616491L;

	File customSolutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");
	
	Map<Pair<JButton,Pipe>, Pair<Integer,Integer>> customMap = new HashMap<>();
	int x=0,y=0,contatore=0,righe=0,colonne=0;
	JLabel lblRows,lblColumns;
	JTextField txtRows,txtColumns;
	public JButton submitChoise, testRun, deleteRun,save;
	JPanel mainP,gridSelection,controlsPanel,gamePanel;
	private GameWindow pgm;
	private int counter=0;
	public JButton btn1;
	private PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();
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
				//customMap=new HashMap<>();
				//resetMap();
				righe = Integer.parseInt(txtRows.getText());
				colonne = Integer.parseInt(txtColumns.getText());
				instantiateModel();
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
			 closeWindow();
		 };
		 
		 save.addActionListener(a);
		
		 //testRun.addActionListener(solutionListener());
		 
		 this.add(mainP);
		 this.getContentPane().add(mainP);
		//this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		 WindowListener winLis = new WindowAdapter() {
			 public void windowClosing(WindowEvent e) {
					// TODO Auto-generated method stub
					closeWindow();
					
				}
			 
		};
		this.addWindowListener(winLis);
        this.setSize(700, 700);
		this.setVisible(true);
	}
	void instantiateModel(){
		
		//PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this, counter,righe,colonne);
		//testRun.addActionListener(PlumberControllerImpl.getControllerInstance().pl.solutionListener());
		controller.addModel(new PlumberModelImpl(this, counter,righe,colonne));
		testRun.addActionListener(controller.getModel().solutionListener());
	}
	public void closeWindow(){
		this.dispose();
		 pgm.EnableWindow();
	}
	@Override
	public void loadImages(){
		super.loadImages();
		Pipe t5 = super.getTube("SV");
		Pipe t6 = super.getTube("SO");
		Pipe t1 = super.getTube("CL");
		super.t4.addTubes(t5);
		t5.addTubes(t6);
		t6.addTubes(t1);
		super.allTubes.addAll(Arrays.asList(t5,t6));
	}

	
	private void createLayout(final int lines, final int columns){
		
		
		JButton jb;
		JButton jb1 = new JButton();
		 btn1 = new JButton(); 	
		 
		 //jb1.setIcon(START);
		 jb1.setIcon(PlumberModelImpl.resizeIcon(START,67, 64));
		 
		 //btn1.setIcon(FINISH);
		 btn1.setIcon(PlumberModelImpl.resizeIcon(EMPTY,67, 64));
		 
		
		GridBagConstraints c = new GridBagConstraints();
		
		
		 
		if(contatore>0){
			gamePanel.setVisible(false);
			
		}
		
		contatore++;
		
		gamePanel = new JPanel(new GridBagLayout());
		c.fill = GridBagConstraints.HORIZONTAL;
		 jb1.setPreferredSize(new Dimension(67, 64));
		 //c.insets = new Insets(4, 4, 4, 8);
		 c.weightx=0;
		 c.gridheight=1;
		 c.gridwidth=1;
		 
		 c.gridx = 0;
		 c.gridy = 0;
		gamePanel.add(jb1,c);
		c.fill = GridBagConstraints.REMAINDER;
		 btn1.setPreferredSize(new Dimension(67, 64));
		 //c.insets = new Insets(4, 4, 4, 8);
		 c.weightx=0;
		 c.gridheight=1;
		 c.gridwidth=1;
		 
		 c.gridx = columns-1;
		 c.gridy = lines+1;
		 gamePanel.add(btn1, c);
		gamePanel.setVisible(true);
		
		 mainP.add(gamePanel,BorderLayout.CENTER);
	
		for ( x=0;x<lines;x++){
    		
        	for (  y=0;y<columns;y++){
        			Random r = new Random();
        			 jb=new JButton();
        			// jb.setSize(new Dimension(67, 64));
        			 
        			  
        			 /*if(x==0&&y==0){
      					
      					
      					x++;
      				
      					 
      				 }*/
        					
        					 int j= r.nextInt(6);
        					//jb.setIcon(super.allTubes.get(j).getImg());
        					
        					 int offsetl = jb.getInsets().left;
        					 
        					 jb.setOpaque(true);
        					 //jb.setBackground(Color.WHITE);
        					 jb.setBorderPainted(false);
        					 jb.setContentAreaFilled(false);
        					 jb.setBorder(null);
        					 //jb.setMargin(new Insets(0, 0, 0, 0));
        					 ImageIcon imgi = super.allTubes.get(j).getImg();
        					 
        					 //jb.setIcon(resizeIcon(super.allTubes.get(j).getImg(),jb.getWidth(), jb.getHeight()));
        					
        					 //jb.setBounds(jb.getX(), jb.getY(), imgi.getIconWidth(), imgi.getIconHeight());
        					 controller.getModel().test.put(jb, super.allTubes.get(j));
            				 
        					 controller.getModel().sol2.put(new Pair<JButton,Pipe>(jb,super.allTubes.get(j)), new Pair<Integer,Integer>(x, y));
            				 
            				
            				 
            				 jb.addActionListener(controller.getModel().basicButtonListener());
            				 jb.setPreferredSize(new Dimension(67, 64));
            				 //c.insets = new Insets(4, 4, 4, 8);
            				 c.weightx=0;
            				 
            				 c.fill = GridBagConstraints.REMAINDER;
            				 c.gridheight=1;
            				 c.gridwidth=1;
            				 
            				 //c.fill=GridBagConstraints.HORIZONTAL;
            				
            				 c.gridx = y;
            				 c.gridy = x+1;
                 			gamePanel.add(jb,c);
            				 
                 			jb.setIcon(super.allTubes.get(j).getImg());
                 			SwingUtilities.updateComponentTreeUI(this);
                 			
        				 
        			 }
		}
        			  
        			 
        			 
        	}
	
	ActionListener resetPipeGrid(){
		ActionListener a = e->{
			resetGrid();
			
			
		};
		return a;
	}
	public void resetGrid(){
		//customMap= new HashMap<>();
		// PlumberControllerImpl.getControllerInstance().pl
		for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> t :controller.getModel().sol2.entrySet()){
		      
    		t.getKey().getX().setIcon(t.getKey().getY().getEmptyPipe());
    		
    		}
	}
	void saveCustomLevelLayout(){
		try( 	FileWriter fr = new FileWriter(customSolutionsFile,true);
				BufferedWriter bfw = new BufferedWriter(fr)){
			
			bfw.write(counter +" "+ righe + " " + colonne);
			bfw.newLine();
			for(Map.Entry<Pair<JButton,Pipe>, Pair<Integer,Integer>> temp : customMap.entrySet()){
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
