package src;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TutorialWindow extends JFrame{
	
	String readString="<html>";
	public TutorialWindow(final GameWindow gm){
		this.setSize(800, 600);
		JLabel txtTutorial = new JLabel();
		JPanel southPanel = new JPanel(new FlowLayout());
		JButton btnClose = new JButton("OK, I got it :)");
		southPanel.add(btnClose);
		readGameRules();
		txtTutorial.setText(readString);
		JScrollPane scrollPane = new JScrollPane(txtTutorial); 
		
		scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPane.setPreferredSize(new Dimension(250, 250));
		ActionListener al = e-> {
			this.dispose();
			gm.setEnabled(true);
			gm.setVisible(true);
			
		};
		btnClose.addActionListener(al);
		this.getContentPane().add(scrollPane,BorderLayout.CENTER);
		this.getContentPane().add(southPanel,BorderLayout.SOUTH);
		this.setVisible(true);
	}
	void readGameRules(){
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
	}

}
