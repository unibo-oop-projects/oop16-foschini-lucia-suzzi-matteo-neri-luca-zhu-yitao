package src.pkgModel.pkgLevels;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

public class UpdateGUIThread extends Thread {

	JButton b;
	ImageIcon i;
	volatile boolean stop=false;
    public UpdateGUIThread(JButton btn, ImageIcon img) {
    	super();
    	b = btn;
    	i=img;
    	stop=false;
		// TODO Auto-generated constructor stub
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		while(!stop){
		SwingUtilities.invokeLater(()->{
			b.setIcon(i);
		});
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
				
				
		}

	}
	public void stopT(){
		this.stop=true;
	}

}
