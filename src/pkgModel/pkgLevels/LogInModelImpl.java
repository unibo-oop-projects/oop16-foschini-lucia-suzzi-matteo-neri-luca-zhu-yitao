package src.pkgModel.pkgLevels;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Observable;

import javax.swing.JOptionPane;

import src.pkgModel.pkgPlayer.Player;
import src.pkgModel.pkgPlayer.PlayerImpl;
import src.pkgView.GameWindow;

public class LogInModelImpl extends Observable {
	
	
	
	public int notifyAction(boolean status, boolean alreadyRegistered){
		//utente trovato e sta facendo il login
		if(status && !alreadyRegistered){
			
			
			notifyObservers(0);
			return 0;
		//utente trovato e ne sto registrando un altro con lo stesso nome(fase di login)
		}else if(status && alreadyRegistered){
			
			
			notifyObservers(1);
			return 1;
		//utente non esiste e si deve registrare
		}else if(!status && !alreadyRegistered){
			
			
			notifyObservers(2);
			return 2;
		//utente non trovato e si sta registrando
		}else{
			notifyObservers(3);
			return 3;
		}
		
	}
	public int readPlayerData(Player p,boolean isChecking, final File f) {
		String name="", pw="",readedString="";
		String[] line;
		int reachedLevel = 0;
		int playerScore=0;
		boolean playerFound = false;
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfr = new BufferedReader(fr)){
				while((readedString=bfr.readLine())!=null && !playerFound && readedString.length()!=0){
					line=readedString.split(" ");
					
					name=line[1];
					
					pw = line[2];
					
					reachedLevel = Integer.parseInt(line[0]);
					playerScore = Integer.parseInt(line[3]);
					if(name.equals(p.getName())&& pw.equals(p.getPass())){
						playerFound=true;
						p.updateScore(playerScore);
						p.setLevel(reachedLevel);
					}
					else if (name.equals(p.getName()) && isChecking){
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
		
			
			int ret= notifyAction(playerFound,isChecking);
			setChanged();
			notifyObservers(ret);
			return ret;
	}
	
	public int checkInput(Player p) {
		if(p.getName().length() == 0 || p.getPass().length() == 0){
			
			
			return 1;
		}else{
			 
			return 0;
		}
	}
	public int registerPlayerData(Player registerPlayer, File f) {
		//setChanged();
		
		//true-> registering, have to check if is present
		if(readPlayerData(registerPlayer, true,f)==3){
			//todo se c'è già un utente con lo stesso username
			try( 	FileWriter fr = new FileWriter(f,true);
					BufferedWriter bfw = new BufferedWriter(fr)){
				
				bfw.write(registerPlayer.getLevel()+ " " +registerPlayer.getName()+" "+registerPlayer.getPass()+" " + 0);
				bfw.newLine();
				
				
				notifyObservers(true);
				
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			notifyObservers(3);
			return 3;
			}else{
				notifyObservers(2);
				return 2;
			}
			
	}

}
