package src.pkgView;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.SwingUtilities;

import src.pkgController.PlumberControllerImpl;

/**
 * GUI that shows the gameRules.
 * 
 * 
 *
 */
public class TutorialWindow extends UtilityClass {

    /**
     * used for serialization
     */
    private static final long serialVersionUID = -6871289676120776316L;
    private final GameWindow g;

    /**
     * Class constructor.
     * 
     */
    public TutorialWindow() {
        super("OK, I got it :)");

        g = PlumberControllerImpl.getControllerInstance().getView();
        readGameRules();
        super.getLabel().setText(super.getReadedString());
        SwingUtilities.updateComponentTreeUI(this);

    }

    /**
     * Read the game rules from file.
     * 
     */
    protected void readGameRules() {
        final File gameplay = new File(
                System.getProperty("user.dir") + System.getProperty("file.separator") + "gameplayInfo.txt");
        String readed = "";
        try (FileReader read = new FileReader(gameplay); BufferedReader br = new BufferedReader(read)) {
            while ((readed = br.readLine()) != null) {
                if (readed.equals("")) {
                    // super.readString += "<br>" + " ";
                    super.setReadString(super.getReadedString() + "<br>" + " ");
                } else {
                    // super.readString+=" " + readed;
                    super.setReadString(super.getReadedString() + " " + readed);
                }

            }
            // super.readString += "</html>";
            super.setReadString(super.getReadedString() + "</html>");

        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    protected ActionListener buttonListener() {
        return e -> {
            this.dispose();
            g.setEnabled(true);
            g.setVisible(true);

        };
    }

    @Override
    protected void closeWindow() {
        this.dispose();
        g.setEnabled(true);
        g.setVisible(true);
    }

}
