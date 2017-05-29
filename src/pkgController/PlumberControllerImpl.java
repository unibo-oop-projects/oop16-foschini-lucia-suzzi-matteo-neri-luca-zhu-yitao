package src.pkgController;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;

import src.pkgModel.pkgLevels.GameLevel;
import src.pkgModel.pkgLevels.GameLevelImpl;
import src.pkgModel.pkgLevels.GameWindowModelImpl;
import src.pkgModel.pkgLevels.ImageLoader;
import src.pkgModel.pkgLevels.PlumberModel;
import src.pkgModel.pkgLevels.PlumberModelImpl;
import src.pkgModel.pkgPlayer.Player;
import src.pkgModel.pkgPlayer.PlayerImpl;
import src.pkgView.GameWindow;
import src.pkgView.LogInWindow;

public final class PlumberControllerImpl implements PlumberController {

	private static final PlumberControllerImpl SINGLETON = new PlumberControllerImpl();
	private LogInWindow lw;
	private int playerScore = 0;
	private PlumberModelImpl pl;
	private GameWindow g;
	private GameWindowModelImpl gModel ;//= GameWindowControllerImpl.getSingleton().getModel();
	private GameWindowControllerImpl contr = GameWindowControllerImpl.getSingleton();
	File f = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	private  PlumberControllerImpl() {
		g = GameWindowControllerImpl.getSingleton().getView();
		gModel = GameWindowControllerImpl.getSingleton().getModel();
		// TODO Auto-generated constructor stub
		//lw = new LogInWindow();
		//ImageLoader.getLoaderInstance().loadImages();
	}
	public static PlumberControllerImpl getControllerInstance(){
			return PlumberControllerImpl.SINGLETON;
	}
	

	/*@Override
	public boolean notifyAction(boolean status, boolean alreadyRegistered,final PlayerImpl player){
		if(status && !alreadyRegistered){
			
			lw.displayMessage("Accesso effettuato con successo...Benvenuto: " + player.getName());
			lw.clearInputFields();
			
			new GameWindow(player);
			
			lw.dispose();
			return true;
		}else if(status && alreadyRegistered){
			
			lw.displayMessage("username: " + player.getName() + " già presente");
			lw.clearInputFields();
			return false;
		}else if(!status && !alreadyRegistered){
			
			lw.displayMessage("username: " + player.getName()+ " non presente, REGISTRATI");
			return false;
			
		}else{
			return true;
		}
		
	}
	@Override
	public boolean readPlayerData(final String matchName, final String matchPw,boolean isChecking, final File f) {
		String name="", pw="",readedString="";
		String[] line;
		int reachedLevel = 0;
		
		boolean playerFound = false;
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfr = new BufferedReader(fr)){
				while((readedString=bfr.readLine())!=null && !playerFound && readedString.length()!=0){
					line=readedString.split(" ");
					
					name=line[1];
					
					pw = line[2];
					
					reachedLevel = Integer.parseInt(line[0]);
					playerScore = Integer.parseInt(line[3]);
					if(name.equals(matchName)&& pw.equals(matchPw)){
						playerFound=true;
					}
					else if (name.equals(matchName) && isChecking){
						playerFound=true;
					}
				}
			
			
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
			
			boolean ret= notifyAction(playerFound,isChecking,new PlayerImpl(matchName, matchPw, reachedLevel,playerScore));
			return ret;
	}
	@Override
	public boolean checkInput(PlayerImpl user) {
		if(user.getName().length() == 0 || user.getPass().length() == 0){
			JOptionPane.showMessageDialog(lw, "username o password mancanti");
			lw.clearInputFields();
			return false;
		}else{
			return true;
		}
	}
	@Override
	public boolean registerPlayerData(Player currentPlayer) {
		if(readPlayerData(currentPlayer.getName(), currentPlayer.getPass(), true,f)){
			//todo se c'è già un utente con lo stesso username
			try( 	FileWriter fr = new FileWriter(f,true);
					BufferedWriter bfw = new BufferedWriter(fr)){
				//bfw.newLine();
				bfw.write(currentPlayer.getLevel()+ " " +currentPlayer.getName()+" "+currentPlayer.getPass()+" " + 0);
				bfw.newLine();
				
				lw.clearInputFields();
				//btnLogin.setEnabled(true);
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return true;
			}else{
				return false;
			}
			
	}*/
	@Override
	public String readGameRules(String readString){
		File gameplay = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "gameplayInfo.txt");
		String readed="";
		try( 	FileReader read = new FileReader(gameplay);
	            BufferedReader br = new BufferedReader(read)){;
	            while((readed=br.readLine())!=null){
	            	if(readed.equals("")){
	            		readString += "<br>" + " ";
	            	}else{
	            		readString+=" " + readed;
	            	}
	            	
	            }
	            readString += "</html>";
	            
	            
	            } catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		return readString;
	}
	@Override
	public ActionListener modelSolutionListener(){
		return pl.solutionListener();
	}
	@Override
	public void addModel(PlumberModel model){
		this.pl = (PlumberModelImpl) model;
	}
	@Override
	public Player setPlayer(Player p){
		return this.pl.pl=p;
	}
	@Override
	public PlumberModel getModel(){
		return this.pl;
	}
	public GameWindow getView(){
		return GameWindowControllerImpl.getSingleton().getView();
	}
	public void enableView(){
		GameWindowControllerImpl.getSingleton().enableWindow();
	}
	@Override
	public GameLevel getLevel(){
		return this.pl.gameLev;
	}
	public GameWindowModelImpl getGameWindowModel(){
		return contr.getModel();
	}
	public static void centreWindow(Window frame) {
	    Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
	    int x = (int) ((dimension.getWidth() - frame.getWidth()) / 2);
	    int y = (int) ((dimension.getHeight() - frame.getHeight()) / 2);
	    frame.setLocation(x, y);
	}
}
