package src.pkgView;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class UtilityClass extends JFrame {
	
	protected String readString="<html>";
	
	protected JLabel utilityLabel;
	JScrollPane scrollPane;
	
	public UtilityClass(Object o, final String buttonMessage){
		this.setSize(800, 600);
		//this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 utilityLabel = new JLabel();
		 utilityLabel.setVerticalAlignment(JLabel.TOP);
		 
		JPanel southPanel = new JPanel(new FlowLayout());
		JButton btnClose = new JButton(buttonMessage);
		southPanel.add(btnClose);
		//readGameRules();
		
		scrollPane = new JScrollPane(utilityLabel); 
		
		
		scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		WindowListener w = new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				// TODO Auto-generated method stub
				closeWindow();
				
			}
		};
/*WindowListener w = new WindowListener() {
			
			@Override
			public void windowOpened(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void windowIconified(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void windowDeiconified(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void windowDeactivated(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void windowClosing(WindowEvent e) {
				// TODO Auto-generated method stub
				closeWindow();
			}
			
			@Override
			public void windowClosed(WindowEvent e) {
				// TODO Auto-generated method stub
				closeWindow();
				
			}
			
			@Override
			public void windowActivated(WindowEvent e) {
				// TODO Auto-generated method stub
				
			}
		};*/
		this.addWindowListener(w);
		btnClose.addActionListener(buttonListener());
		this.getContentPane().add(scrollPane,BorderLayout.CENTER);
		this.getContentPane().add(southPanel,BorderLayout.SOUTH);
		this.setVisible(true);
	}
	
	protected ActionListener buttonListener(){
		return e-> {};
	}
	protected void closeWindow(){
		
	}
	

}
