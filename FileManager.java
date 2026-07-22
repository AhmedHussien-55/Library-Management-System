import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {
    private static final String FILE_NAME = "library_data.txt";

    public void saveToFile(ArrayList<Book> library) {
        try (PrintWriter writer = new PrintWriter(FILE_NAME, "UTF-8")) {
            writer.println(library.size());
            for (Book book : library) {
                writer.println(book.getTitle());
                writer.println(book.getAuthor());
                writer.println(book.getYear());
                writer.println(book.getPages());
            }
            System.out.println("[SUCCESS] Data saved successfully!");
        } catch (IOException e) {
            System.out.println("[ERROR] Error saving data: " + e.getMessage());
        }
    }

    public ArrayList<Book> loadFromFile() {
        ArrayList<Book> library = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("[INFO] No saved data found. Starting fresh.");
            return library;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            int count = Integer.parseInt(fileScanner.nextLine());
            for (int i = 0; i < count; i++) {
                String title = fileScanner.nextLine();
                String author = fileScanner.nextLine();
                int year = Integer.parseInt(fileScanner.nextLine());
                int pages = Integer.parseInt(fileScanner.nextLine());
                library.add(new Book(title, author, year, pages));
            }
            System.out.println("[SUCCESS] " + library.size() + " books loaded successfully!");
        } catch (Exception e) {
            System.out.println("[ERROR] Error loading data!");
        }
        return library;
    }
}