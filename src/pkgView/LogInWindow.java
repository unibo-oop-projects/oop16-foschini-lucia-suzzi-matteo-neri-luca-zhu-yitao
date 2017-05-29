package src.pkgView;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgController.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Observable;
import java.util.Observer;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class LogInWindow extends JFrame implements Observer {
	/**
	 * 
	 */
	private static final long serialVersionUID = 2310048579636825382L;
	File f = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "logInFile.txt");
	private JTextField tfUsername;
    private JPasswordField tfPassword;
    private JLabel niubPlumberLogo = new JLabel();
    private JLabel lbUsername;
    private JLabel lbPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private int playerScore=0;
    private Player currentPlayer;
    private LogInControllerImpl controller;
    
	
	public LogInWindow(){
		
		
		JPanel loginPanel = new JPanel(new GridBagLayout());
		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		niubPlumberLogo.setIcon(new ImageIcon("tubi/PlumberLogo.jpeg"));
        GridBagConstraints cs = new GridBagConstraints();
        mainPanel.add(niubPlumberLogo,BorderLayout.NORTH);
         
       
       
        lbUsername = new JLabel("Username: ");
        cs.gridx = 0;
        cs.gridy = 0;
        cs.gridwidth = 1;
        loginPanel.add(lbUsername, cs);
 
        tfUsername = new JTextField(20);
        cs.gridx = 1;
        cs.gridy = 0;
        cs.gridwidth = 1;
        
        loginPanel.add(tfUsername, cs);
 
        lbPassword = new JLabel("Password: ");
        cs.gridx = 0;
        cs.gridy = 2;
        cs.gridwidth = 1;
        loginPanel.add(lbPassword, cs);
 
        tfPassword = new JPasswordField(20);
        
        cs.gridx = 1;
        cs.gridy = 2;
        cs.gridwidth = 1;
        loginPanel.add(tfPassword, cs);
        loginPanel.setBorder(new LineBorder(Color.GRAY));
 
        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");
        JPanel bp = new JPanel();
        bp.add(btnLogin);
        bp.add(btnRegister);
        this.getContentPane().add(niubPlumberLogo,BorderLayout.NORTH);
        getContentPane().add(loginPanel, BorderLayout.CENTER);
        getContentPane().add(bp, BorderLayout.PAGE_END);
 
        pack();
        setResizable(false);
        this.getRootPane().setDefaultButton(btnLogin);
		this.setVisible(true);
		controller = LogInControllerImpl.getLICController();
		PlumberControllerImpl.centreWindow(this);
		btnLogin.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				
				currentPlayer = new PlayerImpl(inputName, inputPw, 1,playerScore);
				
				/*if(PlumberControllerImpl.getControllerInstance().checkInput(new PlayerImpl(inputName, inputPw, 1,playerScore)))
					
					PlumberControllerImpl.getControllerInstance().readPlayerData(inputName, inputPw, false, f);*/
				if(controller.check(currentPlayer)==0){
					
					LogInControllerImpl.getLICController().readData(currentPlayer, false, f);
				}
				
			}
		});
		btnRegister.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				// TODO Auto-generated method stub
				currentPlayer = new PlayerImpl(inputName, inputPw, 1,playerScore);
				
				if(controller.check(currentPlayer)==0 && controller.registerPlayerData(currentPlayer,f)==3){
					//displayMessage("Utente " + inputName + " registrato con successo");
					btnLogin.setEnabled(true);
				}
					
			}
		});
	}
	public String getPassword(final char[] pw){
		String pass = new String(pw);
		return pass;
		
	}
	public void clearInputFields(){
		tfUsername.setText("");
		tfPassword.setText("");
	}
	public void displayMessage(final String message){
		JOptionPane.showMessageDialog(this, message);
	}
	@Override
	public void update(Observable o, Object arg) {
		
		
		switch((int)arg){
		
		case 0:{
			displayMessage("Accesso effettuato con successo...Benvenuto: " +currentPlayer.getName());
			clearInputFields();
			
			new GameWindow(currentPlayer);
			
			this.dispose();
			break;
			
		}
		case 1:{
			displayMessage("Utente già presente con lo stesso nome, cambia username");
			clearInputFields();
			break;
			
		}
		case 2:{
			displayMessage("Utente non presente, registrati prima di fare il login");
			
			break;
		}
		case 3:{
				displayMessage("Utente registrato con successo");
				clearInputFields();
				new GameWindow(currentPlayer);
				this.dispose();
				break;
		}
		
		}
		
		
	}
	
	

}
