import java.io.*;
import java.util.*;

class DataStore implements Serializable {
    Map<String, Integer> inventory = new HashMap<>();
}

public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        String file = "data.ser";

        try {
            DataStore store;

            File f = new File(file);

            if (f.exists()) {
                ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
                store = (DataStore) in.readObject();
                in.close();
                System.out.println("Data Loaded: " + store.inventory);
            } else {
                store = new DataStore();
                store.inventory.put("Single Room", 2);
                System.out.println("New Data Created");
            }

            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
            out.writeObject(store);
            out.close();

        } catch (Exception e) {
            System.out.println("Error in persistence");
        }
    }
}