package src.pkgView;
import src.pkgController.PlumberControllerImpl;
import src.pkgModel.pkgPlayer.*;
import src.pkgController.*;

import java.awt.BorderLayout;
import java.awt.Color;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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
    private JLabel niubPlumberLogo = new JLabel();
    private JLabel lbUsername;
    private JLabel lbPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private int playerScore=0;
   
    
	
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
        
		this.setVisible(true);
		
		
		tfPassword.addKeyListener(new KeyListener(){

			@Override
			public void keyPressed(KeyEvent arg0) {
				if(arg0.getKeyCode()==KeyEvent.VK_ENTER){
					btnLogin.doClick();
				}
			}

			@Override
			public void keyReleased(KeyEvent e) {
			}

			@Override
			public void keyTyped(KeyEvent e) {
			}

		});
		
		btnLogin.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				
				if(PlumberControllerImpl.getControllerInstance().checkInput(new PlayerImpl(inputName, inputPw, 1,playerScore)))
					
					PlumberControllerImpl.getControllerInstance().readPlayerData(inputName, inputPw, false, f);
				
			}
		});
		
		
		btnRegister.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String inputName=tfUsername.getText(),inputPw=getPassword(tfPassword.getPassword());
				// TODO Auto-generated method stub
				
				if(PlumberControllerImpl.getControllerInstance().registerPlayerData(new PlayerImpl(inputName, inputPw,1,playerScore))){
					displayMessage("Utente " + inputName + " registrato con successo");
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
	

}
