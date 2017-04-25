package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class LogInWindow extends JFrame {
	File f = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	private JTextField tfUsername;
    private JPasswordField tfPassword;
    private JLabel niubPlumberLogo;
    private JLabel lbUsername;
    private JLabel lbPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    
    
	
	public LogInWindow(){
		/*
		JPanel mainPanel = new JPanel(new BorderLayout());
		JPanel textPanel = new JPanel(new FlowLayout());
		JPanel buttonPanel = new JPanel(new FlowLayout());
		JTextField usernameText = new JTextField("Inserisci l'username");
		JTextField passwordText = new JTextField("Inserisci la password");
		JButton loginButton = new JButton("Login");
		JButton registerButton = new JButton("Registrati");
		textPanel.add(usernameText);
		textPanel.add(passwordText);
		buttonPanel.add(loginButton);
		buttonPanel.add(registerButton);
		mainPanel.add(textPanel,BorderLayout.CENTER);
		mainPanel.add(buttonPanel,BorderLayout.SOUTH);
		this.getContentPane().add(mainPanel);*/
		
		JPanel loginPanel = new JPanel(new GridBagLayout());
		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
        GridBagConstraints cs = new GridBagConstraints();
        
        //niubPlumberLogo.setIcon(null);//settare il logo del progetto
 
        cs.fill = GridBagConstraints.HORIZONTAL;
        
        lbUsername = new JLabel("Username: ");
        cs.gridx = 0;
        cs.gridy = 0;
        cs.gridwidth = 1;
        loginPanel.add(lbUsername, cs);
 
        tfUsername = new JTextField(20);
        cs.gridx = 0;
        cs.gridy = 1;
        cs.gridwidth = 1;
        
        loginPanel.add(tfUsername, cs);
 
        lbPassword = new JLabel("Password: ");
        cs.gridx = 3;
        cs.gridy = 0;
        cs.gridwidth = 1;
        loginPanel.add(lbPassword, cs);
 
        tfPassword = new JPasswordField(20);
        
        cs.gridx = 3;
        cs.gridy = 1;
        cs.gridwidth = 1;
        loginPanel.add(tfPassword, cs);
        loginPanel.setBorder(new LineBorder(Color.GRAY));
 
        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");
        JPanel bp = new JPanel();
        bp.add(btnLogin);
        bp.add(btnRegister);
 
        getContentPane().add(loginPanel, BorderLayout.CENTER);
        getContentPane().add(bp, BorderLayout.PAGE_END);
 
        pack();
        setResizable(false);
        
		this.setVisible(true);
		btnLogin.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				
				
				// TODO Auto-generated method stub
				
				if(checkInput(new PlayerImpl(inputName, inputPw, 0))){
					readPlayerData(inputName, inputPw,false);
				}	
				
			}
		});
		btnRegister.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				// TODO Auto-generated method stub
				if(registerPlayerData(new PlayerImpl(inputName, inputPw, 1))){
					displayMessage("Utente " + inputName + " registrato con successo");
				}
					
			}
		});
	}
	String getPassword(final char[] pw){
		String pass = new String(pw);
		return pass;
		/*int nChar = 0;
		while(nChar < pw.length){
			pass = pass +""
		}*/
	}
	void clearInputFields(){
		tfUsername.setText("");
		tfPassword.setText("");
	}
	void displayMessage(final String message){
		JOptionPane.showMessageDialog(this, message);
	}
	//boolean notifyAction(boolean status, boolean alreadyRegistered,final String usr, final String pw,final int reachedLevel){
	boolean notifyAction(boolean status, boolean alreadyRegistered,final PlayerImpl player){
		if(status && !alreadyRegistered){
			//JOptionPane.showMessageDialog(this, "Accesso effettuato con successo...Benvenuto: " + usr);
			displayMessage("Accesso effettuato con successo...Benvenuto: " + player.getName());
			clearInputFields();
			//new GameWindow(usr,pw,reachedLevel);
			new GameWindow(player);
			
			this.dispose();
			return true;
		}else if(status && alreadyRegistered){
			//JOptionPane.showMessageDialog(this, "username: " + usr + " già presente");
			displayMessage("username: " + player.getName() + " già presente");
			clearInputFields();
			return false;
		}else if(!status && !alreadyRegistered){
			//JOptionPane.showMessageDialog(this, "username: " + usr+ " non presente, REGISTRATI");
			displayMessage("username: " + player.getName()+ " non presente, REGISTRATI");
			return false;
			
		}else{
			return true;
		}
		
	}
	boolean checkInput(final PlayerImpl user){
		if(user.getName().length() == 0 || user.getPass().length() == 0){
			JOptionPane.showMessageDialog(this, "username o password mancanti");
			clearInputFields();
			return false;
		}else{
			return true;
		}
	}
	boolean readPlayerData(final String matchName, final String matchPw,boolean isChecking){
		String name="", pw="",readedString="";
		String[] line;
		int reachedLevel = 0;
		boolean playerFound = false;
		try( 	FileReader fr = new FileReader(f);
				BufferedReader bfr = new BufferedReader(fr)){
				while((readedString=bfr.readLine())!=null && !playerFound && readedString.length()!=0){
					line=readedString.split(" ");
					
					name=line[0];
					
					pw = line[1];
					
					reachedLevel = Integer.parseInt(line[2]);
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
		
			
			boolean ret= notifyAction(playerFound,isChecking,new PlayerImpl(matchName, matchPw, reachedLevel));
			return ret;
	}
	boolean registerPlayerData(final PlayerImpl registerPlayer){
		if(readPlayerData(registerPlayer.getName(), registerPlayer.getPass(), true)){
		//todo se c'è già un utente con lo stesso username
		try( 	FileWriter fr = new FileWriter(f,true);
				BufferedWriter bfw = new BufferedWriter(fr)){
			//bfw.newLine();
			bfw.write(registerPlayer.getName()+" "+registerPlayer.getPass()+" "+registerPlayer.getLevel());
			bfw.newLine();
			
			clearInputFields();
			btnLogin.setEnabled(true);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return true;
		}else{
			return false;
		}
		
	}

}
