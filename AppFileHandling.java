package StudentCourseApp;

import java.io.*;
import java.util.List;

public class AppFileHandling {

    // Save a single object to file
    public static void saveObject(Object obj, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(obj);
            System.out.println("Data saved successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load a single object from file
    public static Object loadObject(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Object obj = ois.readObject();
            System.out.println("Data loaded successfully from " + filename);
            return obj;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
        return null;
    }

    // Save a list of objects (Students, Courses, Enrollments)
    public static void saveList(List<?> list, String filename) {
        saveObject(list, filename);
    }

    // Load a list of objects
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(String filename) {
        Object obj = loadObject(filename);
        if (obj instanceof List<?>) {
            return (List<T>) obj;
        }
        return null;
    }

    // Backup list before overwrite or delete
    public static <T> void backupList(List<T> list, String backupFile) {
        saveList(list, backupFile);
        System.out.println("Backup created: " + backupFile);
    }

    // Restore backup list
    public static <T> List<T> restoreList(String backupFile) {
        List<T> data = loadList(backupFile);
        if (data != null) {
            System.out.println("Backup restored from: " + backupFile);
        } else {
            System.out.println("No backup found.");
        }
        return data;
    }
}