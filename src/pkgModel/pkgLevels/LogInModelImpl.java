package src.pkgModel.pkgLevels;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Observable;

import src.pkgModel.pkgPlayer.Player;
/**Implementation of the LogInModel interface.
 * Extends Observable so this class can notify the view
 * 
 *
 */
public class LogInModelImpl extends Observable implements LogInModel {
    @Override
    public int notifyAction(final boolean status, final boolean alreadyRegistered) {
        // utente trovato e sta facendo il login
        if (status && !alreadyRegistered) {

            notifyObservers(0);
            return 0;
            // utente trovato e ne sto registrando un altro con lo stesso
            // nome(fase di login)
        } else if (status && alreadyRegistered) {

            notifyObservers(1);
            return 1;
            // utente non esiste e si deve registrare
        } else if (!status && !alreadyRegistered) {

            notifyObservers(2);
            return 2;
            // utente non trovato e si sta registrando
        } else {
            notifyObservers(3);
            return 3;
        }

    }
    @Override
    public int readPlayerData(final Player p, final boolean isChecking, final File f) {
        String name = "", pw = "", readedString = "";
        String[] line;
        int reachedLevel = 0;
        int playerScore = 0;
        boolean playerFound = false;
        try (FileReader fr = new FileReader(f); BufferedReader bfr = new BufferedReader(fr)) {
            while ((readedString = bfr.readLine()) != null && !playerFound && readedString.length() != 0) {
                line = readedString.split(" ");

                name = line[1];

                pw = line[2];

                reachedLevel = Integer.parseInt(line[0]);
                playerScore = Integer.parseInt(line[3]);
                if (name.equals(p.getName()) && pw.equals(p.getPass())) {
                    playerFound = true;
                    p.updateScore(playerScore);
                    p.setLevel(reachedLevel);
                } else if (name.equals(p.getName()) && isChecking) {
                    playerFound = true;
                }
            }

        } catch (final FileNotFoundException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        } catch (final IOException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }

        final int ret = notifyAction(playerFound, isChecking);
        setChanged();
        notifyObservers(ret);
        return ret;
    }
    @Override
    public int checkInput(final Player p) {
        if (p.getName().length() == 0 || p.getPass().length() == 0) {

            return 1;
        } else {

            return 0;
        }
    }
    @Override
    public int registerPlayerData(final Player registerPlayer, final File f) {
        // setChanged();

        // true-> registering, have to check if is present
        if (readPlayerData(registerPlayer, true, f) == 3) {
            // todo se c'è già un utente con lo stesso username
            try (FileWriter fr = new FileWriter(f, true); BufferedWriter bfw = new BufferedWriter(fr)) {

                bfw.write(registerPlayer.getLevel() + " " + registerPlayer.getName() + " " + registerPlayer.getPass()
                        + " " + 0);
                bfw.newLine();

                notifyObservers(true);

            } catch (final IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

            notifyObservers(3);
            return 3;
        } else {
            notifyObservers(2);
            return 2;
        }

    }

}
