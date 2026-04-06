
import java.io.File;
import java.io.IOException;

public class CreateFileExample {
    public static void main(String[] args) {
        // Define the file path.
        // For platform independence, consider using System.getProperty("file.separator")
        // or a relative path.
        File file = new File("newfile.txt");

        try {
            boolean fileCreated = file.createNewFile(); // Attempt to create the file

            if (fileCreated) {
                System.out.println("File created successfully: " + file.getAbsolutePath());
            } else {
                System.out.println("File already exists at location: " + file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("An I/O error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

