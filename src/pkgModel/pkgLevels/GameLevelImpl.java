package src.pkgModel.pkgLevels;
import src.pkgController.GameWindowControllerImpl;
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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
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
import java.util.Observable;
import java.util.Observer;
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





public class GameLevelImpl extends JFrame implements GameLevel,Observer{
	private static final long serialVersionUID = 1L;
	boolean isACustomLevel = false;
	int nArrivati=0;
	int nMosse=0,contDefaultTube=0;
	int entered=0;
	int currentLevel;
	int currentLevelScore=0;
	int currentLvlMinScore=0;
	int updatedWidth=67, updatedHeight =64;
	boolean disabled=false,scoreSaved=false;
	 JButton btn1;
	Timer timer;
	int righe,colonne;
	 ActionListener progressBarListener;
	 private PlumberControllerImpl controller = PlumberControllerImpl.getControllerInstance();
	
	
	
	public List<Pipe> allTubes = new ArrayList<>();
	//private List<JButton> pressedButtons = new ArrayList<>();
	
	
	File logInFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	//File solutionsFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "plumberSolutions.txt");
	File scoreFile = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "LevelsScore.txt");
	
	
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
    
    public GameLevelImpl(GameWindow gameWin){
    	
		 this.isACustomLevel=true;
		 this.gm = gameWin;
		 setWinListner();
		 PlumberControllerImpl.centreWindow(this);
    	loadImages();
    }
	
    public GameLevelImpl(final Player player,final GameWindow game,final int currLvl,boolean custom){
		   	
		this.gm=game;
		this.curr=currLvl;

		this.isACustomLevel=custom;
		setWinListner();
		 
		controller.addModel(new PlumberModelImpl(this,currLvl));
		 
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
        updateImages(this, righe, colonne);
        
        
		
		
        
      
        progressBarListener = (pb)->{
        	if(progress.getValue()<100){
        		progress.setValue(progress.getValue()+1);
        		
        	}else{
        		
        		controller.getModel().showFailureOptions("Time has expired","Il tempo è scaduto e non hai trovato la soluzione");
        	}
        };
        timer=new Timer((1000*this.curr)/this.righe,progressBarListener);
       
        
        
 
 timer.start();
 GridBagConstraints c = new GridBagConstraints();
 JButton jb = new JButton();
 setStartAndFinish(jb, ImageLoader.getLoaderInstance().START, 0, 0, c, gameGrid,updatedWidth,updatedHeight);
 btn1 = new JButton(); 	
 setStartAndFinish(btn1,ImageLoader.getLoaderInstance().EMPTY, colonne-1, righe+1, c, gameGrid,updatedWidth,updatedHeight);
 
 jb.addActionListener(controller.modelSolutionListener());
 labelPanel.add(lblMosse);
 labelPanel.add(lblContMosse); 
 labelPanel.add(progress);
 north.add(labelPanel,BorderLayout.CENTER);
 
 controller.getModel().createLevelDesign(righe, colonne, gameGrid,updatedWidth,updatedHeight);
 mainPanel.add(north,BorderLayout.NORTH); 
 mainPanel.add(gameGrid,BorderLayout.CENTER);
 mainPanel.add(south,BorderLayout.SOUTH);

 controller.getModel().inizializeCountersStatistics();
 this.getContentPane().add(mainPanel);
 		
        	
 		
        this.setVisible(true);
        PlumberControllerImpl.centreWindow(this);
    
	}
    @Override
    public void setStartAndFinish(JButton button, ImageIcon img, int lines, int columns, GridBagConstraints gbc,JPanel p,int newX,int newY){
    	 	
    	 
    	 button.setIcon(ImageLoader.resizeIcon(img,newX, newY));
    	 
    	 
    	 
    	 
    	 gbc.fill = GridBagConstraints.HORIZONTAL;
    	 button.setPreferredSize(new Dimension(newX, newY));
    	 
    	 gbc.weightx=0;
    	 /*gbc.gridheight=0;
    	 gbc.gridwidth=0;*/
    	 
    	 gbc.gridx = lines;
    	 gbc.gridy = columns;
    	p.add(button,gbc);
    	 
    }
    void adaptWindowSize(final int l, final int c){
    	if(l>c){
    		this.setSize(l*150, l*150);
    		//this.setSize(this.getWidth()*10, this.getHeight()*10);
    	}else{
    		this.setSize(600, 600);
    	}
    }
    @Override
    public void loadImages() {
    	 
    	
    	this.allTubes = ImageLoader.getLoaderInstance().allTubes;
		 

	}
    private void setWinListner(){
    	WindowListener winLis = new WindowAdapter() {
			 public void windowClosing(WindowEvent e) {
					// TODO Auto-generated method stub
					closeWindow();
					
				}
			 
		};
		this.addWindowListener(winLis);
    	
    	
    }
    @Override
    public void closeWindow(){
		this.dispose();
		if(!isACustomLevel){
		this.timer.stop();
		}
		 GameWindowControllerImpl.getSingleton().enableWindow();
	}
    
	protected void update(String s){
		lblContMosse.setText(" "+s);
	}
	@Override
	public void updateBtnIcon(JButton b, ImageIcon i){
		b.setIcon(i);
		SwingUtilities.updateComponentTreeUI(this);
	}
	@Override
	public Pipe getTube(String tubeType) {
		// TODO Auto-generated method stub
		
		return ImageLoader.getLoaderInstance().getTube(tubeType);
	}

	@Override
	public void update(Observable o, Object arg) {
		// TODO Auto-generated method stub
		
	}
	public void updateImages(JFrame j, int lines, int columns){
		if(lines>7 || columns > 7){
			//this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
			//updatedWidth = (int) (j.getWidth()/(lines+2));
			//System.out.println(updatedWidth);
			updatedWidth = 55;//(int) (j.getWidth()/(lines+2));
			updatedHeight = 47;//(int) (j.getHeight()/columns+2)-20;
			//updatedHeight = (int) (j.getHeight()/columns+2)-14;
			//System.out.println(updatedHeight);
			
			ImageLoader.getLoaderInstance().resizeAllImages(updatedWidth, updatedHeight);
			this.loadImages();
			//System.out.println(newX+" " + newY);
		}
	}

}
