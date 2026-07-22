import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private FileManager fileManager;

    public Library() {
        this.fileManager = new FileManager();
        this.books = fileManager.loadFromFile();
    }

    public void addBook(Book book) {
        books.add(book);
        fileManager.saveToFile(books);
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public boolean updateBook(String oldTitle, Book newBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(oldTitle)) {
                books.set(i, newBook);
                fileManager.saveToFile(books);
                return true;
            }
        }
        return false;
    }

    public boolean deleteBook(String title) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                books.remove(i);
                fileManager.saveToFile(books);
                return true;
            }
        }
        return false;
    }

    public int getBookCount() {
        return books.size();
    }

    public boolean isEmpty() {
        return books.isEmpty();
    }

    public void save() {
        fileManager.saveToFile(books);
    }
}