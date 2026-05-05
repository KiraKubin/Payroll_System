package payroll;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Handles serialization and deserialization of payroll records to/from payroll_data.dat.
 */
public class PayrollData {

    private static final String DATA_FILE = "payroll_data.dat";

    /**
     * Saves the entire list of Payable objects to the binary data file.
     */
    public static void saveData(List<Payable> records) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(new ArrayList<>(records));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error saving data: " + e.getMessage(),
                "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Loads the list of Payable objects from the binary data file.
     * Returns an empty list if no file exists yet.
     */
    @SuppressWarnings("unchecked")
    public static List<Payable> loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            return (List<Payable>) ois.readObject();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error loading data: " + e.getMessage(),
                "Load Error", JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                "Data format error: " + e.getMessage(),
                "Load Error", JOptionPane.ERROR_MESSAGE);
        }
        return new ArrayList<>();
    }
}
