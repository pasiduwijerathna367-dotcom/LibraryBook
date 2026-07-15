import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class LibraryBook {
    public static void main(String[] args) {


        File folder = new File("Library");
        if (!folder.exists()) {
            boolean created = folder.mkdir();
            if (created) {
                System.out.println("Library folder created successfully.");
            }
        }


        File file = new File(folder, "book.txt");

        try {

            FileWriter writer = new FileWriter(file);
            writer.write("Book ID: B101\n");
            writer.write("Book Title: Java\n");
            writer.write("Author: Schildt\n");
            writer.close();
            System.out.println("Data successfully stored in book.txt.");
            System.out.println("----------------------------------------------");


            if (file.exists()) {
                System.out.println("Does file exist?: Yes (True)");


                System.out.println("File Name: " + file.getName());
                System.out.println("----------------------------------------------");


                System.out.println("--- Reading File Content ---");
                Scanner reader = new Scanner(file);
                while (reader.hasNextLine()) {
                    String data = reader.nextLine();
                    System.out.println(data);
                }
                reader.close();
                System.out.println("----------------------------------------------");
            }


            if (file.delete()) {
                System.out.println("book.txt has been deleted successfully.");
            }


            System.out.println("Does file still exist?: " + (file.exists() ? "Yes (True)" : "No (False)"));

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}