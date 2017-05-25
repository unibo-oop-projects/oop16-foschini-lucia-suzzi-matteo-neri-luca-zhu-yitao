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
import javax.swing.SwingUtilities;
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
	 JButton btn1;
	Timer timer;
	int righe,colonne;
	 ActionListener progressBarListener;
	 private PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();
	
	
	
	List<Pipe> allTubes = new ArrayList<>();
	List<JButton> pressedButtons = new ArrayList<>();
	
	ImageIcon VE,VF,OE,OF;
	ImageIcon LE,RE,DE,UE,LF,UF,RF,DF;
	ImageIcon START,FINISH,EMPTY;
	ImageIcon DW_D1, DW_D2, DW_D3, DW_R1,DW_R2,DW_R3;
	ImageIcon LE_D1, LE_D2, LE_D3, LE_L1,LE_L2,LE_L3;
	ImageIcon RI_R1, RI_R2, RI_R3, RI_T1,RI_T2,RI_T3;
	ImageIcon UP_L1, UP_L2, UP_L3, UP_T1,UP_T2,UP_T3;
	ImageIcon HO_L1, HO_L2, HO_L3, HO_R1,HO_R2,HO_R3;
	ImageIcon VE_T1, VE_T2, VE_T3, VE_D1,VE_D2,VE_D3;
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
    	//PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this,0);
		 this.isACustomLevel=true;
    	loadImages();
    }
	//public GameLevel( int lines,  int columns, final PlayerImpl player,final GameWindow game,final int currLvl){
    public GameLevel(final Player player,final GameWindow game,final int currLvl,boolean custom){
		   	
		this.gm=game;
		this.curr=currLvl;

		this.isACustomLevel=custom;
		
		 //PlumberControllerImpl.getControllerInstance().pl = new PlumberModelImpl(this,currLvl);
		controller.addModel(new PlumberModelImpl(this,currLvl));
		 //PlumberControllerImpl.getControllerInstance().pl.pl=player;
		controller.setPlayer(player);
			loadImages();
		 if(!isACustomLevel){
			// PlumberControllerImpl.getControllerInstance().pl.readSolutions(gm.getFixedFile());
			 controller.getModel().readSolutions(gm.getFixedFile());
		 }else{
			 //PlumberControllerImpl.getControllerInstance().pl.readSolutions(gm.getCustomFile());
			 controller.getModel().readSolutions(gm.getCustomFile());
		 }
		 //righe = PlumberControllerImpl.getControllerInstance().pl.righe;
		 righe = controller.getModel().getLines();
			//colonne = PlumberControllerImpl.getControllerInstance().pl.colonne;
		 colonne = controller.getModel().getColumns();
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
        		progress.setValue(progress.getValue()+1);
        		
        	}else{
        		//PlumberControllerImpl.getControllerInstance().pl.showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        		controller.getModel().showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        	}
        };
        timer=new Timer((1000*this.curr)/this.righe,progressBarListener);
       
        
        
 
 timer.start();
 GridBagConstraints c = new GridBagConstraints();
 JButton jb = new JButton();
 btn1 = new JButton(); 	
 
 jb.setIcon(START);
 
 
 btn1.setIcon(EMPTY);
 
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
 
 
 //jb.addActionListener(PlumberControllerImpl.getControllerInstance().pl.solutionListener());
 jb.addActionListener(controller.ModelSolutionListener());
 labelPanel.add(lblMosse);
 labelPanel.add(lblContMosse); 
 labelPanel.add(progress);
 north.add(labelPanel,BorderLayout.CENTER);
 //PlumberControllerImpl.getControllerInstance().pl.createLevelDesign(righe, colonne, gameGrid);
 controller.getModel().createLevelDesign(righe, colonne, gameGrid);
 mainPanel.add(north,BorderLayout.NORTH); 
 mainPanel.add(gameGrid,BorderLayout.CENTER);
 mainPanel.add(south,BorderLayout.SOUTH);
// PlumberControllerImpl.getControllerInstance().pl.inizializeCountersStatistics();
 controller.getModel().inizializeCountersStatistics();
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
		 try { 
			    LE = new ImageIcon("tubi/LE.png");
			    RE = new ImageIcon("tubi/RE.png");
			    UE = new ImageIcon("tubi/UE.png");
			    DE = new ImageIcon("tubi/SE.png");
			    LF = new ImageIcon("tubi/LF.png");
			    UF = new ImageIcon("tubi/UF.png");
			    RF = new ImageIcon("tubi/RF.png");
			    DF = new ImageIcon("tubi/DF.png");
			    DW_D1 = new ImageIcon("tubi/DOWN/DOWN/DW_D1.png");
			    DW_D2 = new ImageIcon("tubi/DOWN/DOWN/DW_D2.png");
			    DW_D3 = new ImageIcon("tubi/DOWN/DOWN/DW_D3.png");
			    
			    DW_R1 = new ImageIcon("tubi/DOWN/RIGHT/DW_R1.png");
			    DW_R2 = new ImageIcon("tubi/DOWN/RIGHT/DW_R2.png");
			    DW_R3 = new ImageIcon("tubi/DOWN/RIGHT/DW_R3.png");
			    
			    RI_R1 = new ImageIcon("tubi/RIGHT/RIGHT/RI_R1.png");
			    RI_R2 = new ImageIcon("tubi/RIGHT/RIGHT/RI_R2.png");
			    RI_R3 = new ImageIcon("tubi/RIGHT/RIGHT/RI_R3.png");
			    
			    RI_T1 = new ImageIcon("tubi/RIGHT/TOP/RI_T1.png");
			    RI_T2 = new ImageIcon("tubi/RIGHT/TOP/RI_T2.png");
			    RI_T3 = new ImageIcon("tubi/RIGHT/TOP/RI_T3.png");
			    
			    LE_D1 = new ImageIcon("tubi/LEFT/DOWN/LE_D1.png");
			    LE_D2 = new ImageIcon("tubi/LEFT/DOWN/LE_D2.png");
			    LE_D3 = new ImageIcon("tubi/LEFT/DOWN/LE_D3.png");
			    
			    LE_L1 = new ImageIcon("tubi/LEFT/LEFT/LE_L1.png");
			    LE_L2 = new ImageIcon("tubi/LEFT/LEFT/LE_L2.png");
			    LE_L3 = new ImageIcon("tubi/LEFT/LEFT/LE_L3.png");
			    
			    UP_T1 = new ImageIcon("tubi/UP/TOP/UP_T1.png");
			    UP_T2 = new ImageIcon("tubi/UP/TOP/UP_T2.png");
			    UP_T3 = new ImageIcon("tubi/UP/TOP/UP_T3.png");
			    
			    UP_L1 = new ImageIcon("tubi/UP/LEFT/UP_L1.png");
			    UP_L2 = new ImageIcon("tubi/UP/LEFT/UP_L2.png");
			    UP_L3 = new ImageIcon("tubi/UP/LEFT/UP_L3.png");
			    
			    HO_L1 = new ImageIcon("tubi/HORIZ/LEFT/HO_L1.png");
			    HO_L2 = new ImageIcon("tubi/HORIZ/LEFT/HO_L2.png");
			    HO_L3 = new ImageIcon("tubi/HORIZ/LEFT/HO_L3.png");
			    
			    HO_R1 = new ImageIcon("tubi/HORIZ/RIGHT/HO_R1.png");
			    HO_R2 = new ImageIcon("tubi/HORIZ/RIGHT/HO_R2.png");
			    HO_R3 = new ImageIcon("tubi/HORIZ/RIGHT/HO_R3.png");
			    
			    VE_D1 = new ImageIcon("tubi/VERTIC/DOWN/VE_D1.png");
			    VE_D2 = new ImageIcon("tubi/VERTIC/DOWN/VE_D2.png");
			    VE_D3 = new ImageIcon("tubi/VERTIC/DOWN/VE_D3.png");
			    
			    VE_T1 = new ImageIcon("tubi/VERTIC/TOP/VE_T1.png");
			    VE_T2 = new ImageIcon("tubi/VERTIC/TOP/VE_T2.png");
			    VE_T3 = new ImageIcon("tubi/VERTIC/TOP/VE_T3.png");
			    
			    
			    START	 = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/Beginning.png"),67,64);
			    FINISH = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/FINISH.png"),67,64);
			    EMPTY = PlumberModelImpl.resizeIcon(new ImageIcon("tubi/EMPTY.png"), 67, 64);
			    
			     t1 = new Pipe(LE,LF, 0,"CL",2,-1, Arrays.asList(LE_L1,LE_L2,LF,LF),Arrays.asList(LE_D1,LE_D2,LF,LF));
			    //t1 = new Pipe(LE,LF, 0,"CL",2,-1, Arrays.asList(LE_D1,LE_D2,LF,LF),Arrays.asList(LE_L1,LE_L2,LF,LF));
			     t2 = new Pipe(UE,UF, 1,"CU",1,2, Arrays.asList(UP_T1,UP_T2,UF,UF),Arrays.asList(UP_L1,UP_L2,UF,UF));
			     t3 = new Pipe(RE,RF, 2,"CR",-2,1,Arrays.asList(RI_T1,RI_T2,RF,RF), Arrays.asList(RI_R1,RI_R2,RF,RF));
			     //t4 = new Pipe(DE,DF, 3,"CD",-1,-2, Arrays.asList(DW_D1,DW_D2,DF,DF),Arrays.asList(DW_R1,DW_R2,DF,DF));
			     t4 = new Pipe(DE,DF, 3,"CD",-1,-2,Arrays.asList(DW_D1,DW_D2,DF,DF), Arrays.asList(DW_R1,DW_R2,DF,DF));
			    
			    
			     t1.addTubes(t2);
			     t2.addTubes(t3);
			     t3.addTubes(t4);
			    // t4.addTubes(t1);
			    VE = new ImageIcon("tubi/VE.png");
			    VF = new ImageIcon("tubi/VF.png");
			    OE = new ImageIcon("tubi/OE.png");
			    OF = new ImageIcon("tubi/OF.png");
			     t5 = new Pipe(VE,VF, 0,"SV",1,-1,Arrays.asList(VE_T1,VE_T2,VF,VF),Arrays.asList(VE_D1,VE_D2,VF,VF));
			     t6 = new Pipe(OE,OF, 1,"SO",2,-2,Arrays.asList(HO_L1,HO_L2,OF,OF),Arrays.asList(HO_R1,HO_R2,OF,OF));
			   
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
	void updateBtnIcon(JButton b, ImageIcon i){
		b.setIcon(i);
		SwingUtilities.updateComponentTreeUI(this);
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
