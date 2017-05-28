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
import java.awt.Toolkit;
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



public class CustomGameLevelCreator extends GameLevelImpl{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2486333993160616491L;

	File customSolutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "customSolutions.txt");
	
	Map<Pair<JButton,Pipe>, Pair<Integer,Integer>> customMap = new HashMap<>();
	int x=0,y=0,contatore=0,righe=0,colonne=0;
	JLabel lblRows,lblColumns;
	JTextField txtRows,txtColumns;
	public JButton submitChoise, testRun,save;
	JPanel mainP,gridSelection,controlsPanel,gamePanel;
	//private GameWindow pgm;
	private int counter=0;
	public JButton btnFinish;
	private PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();
	public CustomGameLevelCreator(final GameWindow gm,final int progressiveIntegerCounter){
		 super(gm);
		 counter=progressiveIntegerCounter;
		// pgm=gm;
		  mainP = new JPanel(new BorderLayout());//pannello principale
		  gridSelection = new JPanel(new FlowLayout());
		  //controlsPanel = new JPanel(new GridLayout(0, 1));
		  controlsPanel = new JPanel(new GridBagLayout());
		  GridBagConstraints controlConstraints = new GridBagConstraints();
		  gamePanel = new JPanel();
		 txtRows = new JTextField("Insert rows");
		 controlConstraints.insets = new Insets(5, 0, 5, 0);
		 txtColumns = new JTextField("Insert columns");
		 submitChoise= new JButton("Create layout");
		 testRun = new JButton("Test");
		 
		 controlConstraints.gridx=0;
		 controlConstraints.gridy=0;
		 testRun.setPreferredSize(new Dimension(100, 75));
		 testRun.setEnabled(false);
		 controlsPanel.add(testRun,controlConstraints);
		
		 save = new JButton("Save");
		 //controlConstraints.weighty=15;
		 controlConstraints.gridx=0;
		 controlConstraints.gridy=1;
		 save.setPreferredSize(new Dimension(100, 75));
		 save.setEnabled(false);
		 gridSelection.add(txtRows);
		 gridSelection.add(txtColumns);
		 gridSelection.add(submitChoise);
		 
		
		 controlsPanel.add(save,controlConstraints);
		
		 mainP.add(controlsPanel,BorderLayout.EAST);
		
		 mainP.add(gridSelection,BorderLayout.NORTH);
		 
		 submitChoise.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				//customMap=new HashMap<>();
				//resetMap();
				save.setEnabled(false);
				righe = Integer.parseInt(txtRows.getText());
				colonne = Integer.parseInt(txtColumns.getText());
				instantiateModel();
				// TODO Auto-generated method stub
				txtRows.setText("Insert rows");
				txtColumns.setText("Insert columns");
				createLayout(righe, colonne);
				
				testRun.setEnabled(true);
				
				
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
		
		this.getRootPane().setDefaultButton(submitChoise);
		
        this.setSize(700, 700);
		this.setVisible(true);
		PlumberControllerImpl.centreWindow(this);
	}
	void instantiateModel(){
		
		//PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this, counter,righe,colonne);
		//testRun.addActionListener(PlumberControllerImpl.getControllerInstance().pl.solutionListener());
		controller.addModel(new PlumberModelImpl(this, counter,righe,colonne));
		testRun.addActionListener(controller.getModel().solutionListener());
	}
	
	@Override
	public void loadImages(){
		super.loadImages();
		Pipe t5 = super.getTube("SV");
		Pipe t6 = super.getTube("SO");
		Pipe t1 = super.getTube("CL");
		super.getTube("CD").addPipes(t5);
		
		t5.addPipes(t6);
		t6.addPipes(t1);
		super.allTubes.addAll(Arrays.asList(t5,t6));
	}

	
	private void createLayout(final int lines, final int columns){
		
		
		JButton jb;
		JButton jb1 = new JButton();
		mainP.remove(gamePanel);
		 btnFinish = new JButton(); 
		 
		 gamePanel = new JPanel(new GridBagLayout());
		 
		 
		
		GridBagConstraints c = new GridBagConstraints();
		
		
		 
		if(contatore>0){
			gamePanel.setVisible(false);
			
		}
		int newX=67;
		int newY=64;
		
		if(righe>7 || colonne > 7){
			//this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
			newX = (int) (this.getWidth()/(righe+2));
			newY = (int) (this.getHeight()/colonne+2)-20;
			
			ImageLoader.getLoaderInstance().resizeAllImages(newX, newY);
			this.loadImages();
			System.out.println(newX+" " + newY);
		}
		//super.updateImages(this, lines, columns);
		
		contatore++;
		super.setStartAndFinish(jb1, ImageLoader.getLoaderInstance().START, 0, 0, c, gamePanel,newX,newY);
		c.fill = GridBagConstraints.REMAINDER;
		super.setStartAndFinish(btnFinish, ImageLoader.getLoaderInstance().EMPTY, columns-1,  lines+1, c, gamePanel,newX,newY);
		
		gamePanel.setVisible(true);
		
		 mainP.add(gamePanel,BorderLayout.CENTER);
	
		for ( x=0;x<lines;x++){
    		
        	for (  y=0;y<columns;y++){
        			Random r = new Random();
        			 jb=new JButton();
        			
        					
        					 int j= r.nextInt(6);
        					
        					 
        					 
        					 jb.setOpaque(true);
        					
        					 jb.setBorderPainted(false);
        					 jb.setContentAreaFilled(false);
        					 jb.setBorder(null);
        					 
        					 ImageIcon imgi = super.allTubes.get(j).getImg();
        					// imgi = PlumberModelImpl.resizeIcon(imgi, this.getWidth()/columns, this.getHeight()/(lines+2));
        					 controller.getModel().setLevelStartConfig(j, jb, c,gamePanel,x,y,newX,newY);
        					 
                 			SwingUtilities.updateComponentTreeUI(this);
                 			
        				 
        			 }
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
