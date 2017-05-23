package src.pkgView;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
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
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 utilityLabel = new JLabel();
		 utilityLabel.setVerticalAlignment(JLabel.TOP);
		 
		JPanel southPanel = new JPanel(new FlowLayout());
		JButton btnClose = new JButton(buttonMessage);
		southPanel.add(btnClose);
		//readGameRules();
		
		scrollPane = new JScrollPane(utilityLabel); 
		
		
		scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		
		/*ActionListener al = e-> {
			
			
		};*/
		btnClose.addActionListener(buttonListener());
		this.getContentPane().add(scrollPane,BorderLayout.CENTER);
		this.getContentPane().add(southPanel,BorderLayout.SOUTH);
		this.setVisible(true);
	}
	
	protected ActionListener buttonListener(){
		return e-> {};
	}
	/*void readGameRules(){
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
	}*/

}
