package StudentCourseApp;

import java.util.List;

public class DataRetrieve {

    private static final String BACKUP_FILE = "backup.dat";

    // Save backup of a list of objects
    public static void backupData(List<?> data) {
        if (data != null && !data.isEmpty()) {
            AppFileHandling.saveList(data, BACKUP_FILE);
            System.out.println("Backup created successfully.");
        } else {
            System.out.println("No data available to backup.");
        }
    }

    // Restore backup data
    public static <T> List<T> restoreData() {
        List<T> data = AppFileHandling.loadList(BACKUP_FILE);
        if (data != null && !data.isEmpty()) {
            System.out.println("Data restored successfully from backup.");
        } else {
            System.out.println("No backup found or backup is empty.");
        }
        return data;
    }
}