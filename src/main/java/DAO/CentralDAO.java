package DAO;

import Control.Central;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author Justin Chan Lok Hang
 */
public class CentralDAO {

    private static final String fileName = "Central.dat";

    public static void saveToFile(Central central) {
        File file = new File(fileName);
        try {
            ObjectOutputStream ooStream = new ObjectOutputStream(new FileOutputStream(file));
            ooStream.writeObject(central);
            ooStream.close();
        } catch (FileNotFoundException ex) {
            System.out.println("\nFile not found");
        } catch (IOException ex) {
            System.out.println(ex);
            System.out.println("\nCannot save to file");
        }
    }

    public static Central retrieveFromFile() {
        File file = new File(fileName);
        Central central = null;
        try {
            ObjectInputStream oiStream = new ObjectInputStream(new FileInputStream(file));
            central = (Central) (oiStream.readObject());
            oiStream.close();
        } catch (FileNotFoundException ex) {
            System.out.println("\nNo such file in " + new File("").getAbsolutePath());
        } catch (IOException ex) {
            System.out.println(ex);
            System.out.println("\nCannot read from file.");
        } catch (ClassNotFoundException ex) {
            System.out.println("\nClass not found.");
        } finally {
            return central;
        }
    }
}
