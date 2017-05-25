package src.pkgView;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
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
import javax.swing.SwingUtilities;

import src.pkgController.PlumberControllerImpl;

public class TutorialWindow extends UtilityClass{

	GameWindow g;
	public TutorialWindow(Object o) {
		super(o, "OK, I got it :)");
		
		if(o instanceof GameWindow)
		    g=(GameWindow) o;
		//readGameRules();
		//PlumberControllerImpl.getControllerInstance().readGameRules(super.readString);
		
		//this.addWindowListener(w);
		super.utilityLabel.setText(PlumberControllerImpl.getControllerInstance().readGameRules(super.readString));
		SwingUtilities.updateComponentTreeUI(this);
		
	}
	void readGameRules(){
		File gameplay = new File(System.getProperty("user.dir") + System.getProperty("file.separator") + "gameplayInfo.txt");
		String readed="";
		try( 	FileReader read = new FileReader(gameplay);
	            BufferedReader br = new BufferedReader(read)){;
	            while((readed=br.readLine())!=null){
	            	if(readed.equals("")){
	            		super.readString += "<br>" + " ";
	            	}else{
	            		super.readString+=" " + readed;
	            	}
	            	
	            }
	            super.readString += "</html>";
	            
	            
	            } catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	}
	@Override
	protected
	ActionListener buttonListener(){
		return e-> {
			this.dispose();
			g.setEnabled(true);
			g.setVisible(true);
			
			
		};
	}
	@Override
	protected void closeWindow(){
		this.dispose();
		g.setEnabled(true);
		g.setVisible(true);
	}
	/*String readString="<html>";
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
	}*/
	

}
