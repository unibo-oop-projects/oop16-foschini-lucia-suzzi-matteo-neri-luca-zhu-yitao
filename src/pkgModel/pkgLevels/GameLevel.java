package src.pkgModel.pkgLevels;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgView.*;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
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
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;





public class GameLevel extends JFrame{
	private static final long serialVersionUID = 1L;
	boolean isACustomLevel = false;
	int nArrivati=0;
	int nMosse=0,contDefaultTube=0;
	int entered=0;
	int currentLevel;
	int currentLevelScore=0;
	int currentLvlMinScore=0;
	boolean disabled=false,scoreSaved=false;
	Timer timer;
	int righe,colonne;
	 ActionListener progressBarListener;
	 
	
	
	
	List<Pipe> allTubes = new ArrayList<>();
	List<JButton> pressedButtons = new ArrayList<>();
	
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,VALVE;
	File logInFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	//File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	File scoreFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
	Pipe t0,t1,t2,t3,t4,t5,t6;

	
	JLabel lblContMosse;
    JLabel lblMosse;
    JProgressBar progress;
    JPanel mainPanel;
    JPanel gameGrid;
    JPanel north;
    JPanel south;
    JPanel labelPanel;
    GameWindow gm;
    PlayerImpl pl;
    private int curr;
    
    public GameLevel(){
    	PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this,0);
		 this.isACustomLevel=true;
    	loadImages();
    }
	//public GameLevel( int lines,  int columns, final PlayerImpl player,final GameWindow game,final int currLvl){
    public GameLevel(final PlayerImpl player,final GameWindow game,final int currLvl,boolean custom){
		   	
		this.gm=game;
		this.curr=currLvl;

		this.isACustomLevel=custom;
		
		 PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this,currLvl);
		 PlumberControllerImpl.getControllerInstance().pl.pl=player;
			loadImages();
		 if(!isACustomLevel){
			 PlumberControllerImpl.getControllerInstance().pl.readSolutions(gm.getFixedFile());
		 }else{
			 PlumberControllerImpl.getControllerInstance().pl.readSolutions(gm.getCustomFile());
		 }
		 righe = PlumberControllerImpl.getControllerInstance().pl.righe;
			colonne = PlumberControllerImpl.getControllerInstance().pl.colonne;
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        adaptWindowSize(righe, colonne);
		//this.setSize(righe*67, colonne*64);
        mainPanel = new JPanel(new BorderLayout());
       // gameGrid = new JPanel(new GridLayout(righe,colonne));
        gameGrid = new JPanel(new GridBagLayout());
        north = new JPanel(new BorderLayout());
        south = new JPanel(new BorderLayout());
        labelPanel = new JPanel(new FlowLayout());
        lblContMosse = new JLabel();
        lblMosse = new JLabel("N° mosse eseguite: ");
        progress = new JProgressBar();
        progress.setStringPainted(true);
        this.getContentPane().add(BorderLayout.CENTER,gameGrid);
       
        //readSolutions(solutionsFile, this.curr);
        
        
        
		
		
        
      
        progressBarListener = (pb)->{
        	if(progress.getValue()<100){
        		progress.setValue(progress.getValue()+5);
        	}else{
        		PlumberControllerImpl.getControllerInstance().pl.showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        		
        	}
        };
        timer=new Timer(1000,progressBarListener);
       
        
        
 
 timer.start();
 GridBagConstraints c = new GridBagConstraints();
 JButton jb = new JButton();
 JButton btn1 = new JButton(); 	
 
 jb.setIcon(START);
 
 
 btn1.setIcon(FINISH);
 
 c.fill = GridBagConstraints.HORIZONTAL;
 jb.setPreferredSize(new Dimension(67, 64));
 //c.insets = new Insets(4, 4, 4, 8);
 c.weightx=0;
 c.gridheight=1;
 c.gridwidth=1;
 
 c.gridx = 0;
 c.gridy = 0;
gameGrid.add(jb,c);
c.fill = GridBagConstraints.REMAINDER;
 btn1.setPreferredSize(new Dimension(67, 64));
 //c.insets = new Insets(4, 4, 4, 8);
 c.weightx=0;
 c.gridheight=1;
 c.gridwidth=1;
 
 c.gridx = colonne-1;
 c.gridy = righe+1;
 gameGrid.add(btn1, c);
 
 
 jb.addActionListener(PlumberControllerImpl.getControllerInstance().pl.solutionListener());
 labelPanel.add(lblMosse);
 labelPanel.add(lblContMosse);
 
 labelPanel.add(progress);
 //north.add(jb,BorderLayout.WEST);
 north.add(labelPanel,BorderLayout.CENTER);
// south.add(btn1,BorderLayout.EAST);
 PlumberControllerImpl.getControllerInstance().pl.createLevelDesign(righe, colonne, gameGrid);
 mainPanel.add(north,BorderLayout.NORTH); 
 mainPanel.add(gameGrid,BorderLayout.CENTER);
 mainPanel.add(south,BorderLayout.SOUTH);
 PlumberControllerImpl.getControllerInstance().pl.inizializeCountersStatistics();
 this.getContentPane().add(mainPanel);
 		
        	
 		
        this.setVisible(true);
    
	}
    
    void adaptWindowSize(final int l, final int c){
    	if(l>c){
    		this.setSize(l*150, l*150);
    	}else{
    		this.setSize(600, 600);
    	}
    }
    public void loadImages() {
		 try { /*
			    PlumberControllerImpl.getControllerInstance().pl.LE = new ImageIcon("tubi/LE.png");
			    PlumberControllerImpl.getControllerInstance().pl.RE = new ImageIcon("tubi/RE.png");
			    PlumberControllerImpl.getControllerInstance().pl.UE = new ImageIcon("tubi/UE.png");
			    PlumberControllerImpl.getControllerInstance().pl.DE = new ImageIcon("tubi/SE.png");
			    PlumberControllerImpl.getControllerInstance().pl. LF = new ImageIcon("tubi/LF.png");
			    PlumberControllerImpl.getControllerInstance().pl.UF = new ImageIcon("tubi/UF.png");
			    PlumberControllerImpl.getControllerInstance().pl.RF = new ImageIcon("tubi/RF.png");
			    PlumberControllerImpl.getControllerInstance().pl.DF = new ImageIcon("tubi/DF.png");
			    PlumberControllerImpl.getControllerInstance().pl. START	 = new ImageIcon("tubi/Beginning.png");
			    PlumberControllerImpl.getControllerInstance().pl.FINISH = new ImageIcon("tubi/FINISH.png");
			    PlumberControllerImpl.getControllerInstance().pl.VALVE = new ImageIcon("tubi/VALVE.png");
			    PlumberControllerImpl.getControllerInstance().pl.t1 = new Pipe(LE,LF, 0,"CL",2,-1);
			    PlumberControllerImpl.getControllerInstance().pl. t2 = new Pipe(UE,UF, 1,"CU",1,2);
			    PlumberControllerImpl.getControllerInstance().pl.t3 = new Pipe(RE,RF, 2,"CR",-2,1);
			    PlumberControllerImpl.getControllerInstance().pl. t4 = new Pipe(DE,DF, 3,"CD",-1,-2);
			    
			    
			    PlumberControllerImpl.getControllerInstance().pl.t1.addTubes(t2);
			    PlumberControllerImpl.getControllerInstance().pl.t2.addTubes(t3);
			    PlumberControllerImpl.getControllerInstance().pl.t3.addTubes(t4);
			    // t4.addTubes(t1);
			    PlumberControllerImpl.getControllerInstance().pl.VE = new ImageIcon("tubi/VE.png");
			    PlumberControllerImpl.getControllerInstance().pl.VF = new ImageIcon("tubi/VF.png");
			    PlumberControllerImpl.getControllerInstance().pl.OE = new ImageIcon("tubi/OE.png");
			    PlumberControllerImpl.getControllerInstance().pl.OF = new ImageIcon("tubi/OF.png");
			    PlumberControllerImpl.getControllerInstance().pl.t5 = new Pipe(VE,VF, 0,"SV",1,-1);
			    PlumberControllerImpl.getControllerInstance().pl.t6 = new Pipe(OE,OF, 1,"SO",2,-2);*/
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

			   
			    // t5.addTubes(t6);
			    // t6.addTubes(t5);
			     //t4.addTubes(t5);
			    allTubes.addAll(Arrays.asList(t1,t2,t3,t4));
			    
			  } catch (Exception ex) {
			    System.out.println(ex);
			  }

	}
	void update(String s){
		lblContMosse.setText(" "+s);
	}
	public Pipe getTube(String tubeType) {
		// TODO Auto-generated method stub
		Pipe tube=null;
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

}
