import java.util.ArrayList;

public class Menu {
    private Library library;
    private InputValidator validator;

    public Menu() {
        this.library = new Library();
        this.validator = new InputValidator();
    }

    public void displayMainMenu() {
        System.out.println();
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                  LIBRARY MANAGEMENT SYSTEM                                        |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                                                                                  |");
        System.out.println(
                "|                              1. Add New Book                                                     |");
        System.out.println(
                "|                              2. Show All Books                                                   |");
        System.out.println(
                "|                              3. Search For Book                                                  |");
        System.out.println(
                "|                              4. Edit Book Info                                                   |");
        System.out.println(
                "|                              5. Delete Book                                                      |");
        System.out.println(
                "|                              6. Exit                                                             |");
        System.out.println(
                "|                                                                                                  |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println();
    }

    public void addBookMenu() {
        System.out.println();
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                          ADD NEW BOOK                                             |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println();

        int numBooks = validator.getValidPositiveNumber("How many books to add? : ");

        for (int i = 0; i < numBooks; i++) {
            System.out.println();
            System.out.println("--- Book #" + (i + 1) + " ---");

            String title = validator.getValidTextOnly("Title (letters only) : ");
            String author = validator.getValidTextOnly("Author (letters only) : ");
            int year = validator.getValidPositiveNumber("Year   : ");
            int pages = validator.getValidPositiveNumber("Pages  : ");

            Book book = new Book(title, author, year, pages);
            library.addBook(book);

            System.out.println("[SUCCESS] Book added successfully!");
        }
    }

    public void showAllBooksMenu() {
        if (library.isEmpty()) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                   No books in the library!                                        |");
            System.out.println(
                    "+==================================================================================================+");
            return;
        }

        System.out.println();
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                    ALL BOOKS IN LIBRARY                                           |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println();

        ArrayList<Book> books = library.getAllBooks();
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            System.out.println(
                    "+--------------------------------------------------------------------------------------------------+");
            System.out.println("|  BOOK #" + (i + 1));
            System.out.println(
                    "+--------------------------------------------------------------------------------------------------+");
            System.out.println("|  Title  : " + book.getTitle());
            System.out.println("|  Author : " + book.getAuthor());
            System.out.println("|  Year   : " + book.getYear());
            System.out.println("|  Pages  : " + book.getPages());
            System.out.println(
                    "+--------------------------------------------------------------------------------------------------+");
            System.out.println();
        }

        System.out.println(
                "+==================================================================================================+");
        System.out.println("|                                    TOTAL BOOKS: " + library.getBookCount()
                + "                                                |");
        System.out.println(
                "+==================================================================================================+");
        validator.waitForEnter();
    }

    public void searchBookMenu() {
        if (library.isEmpty()) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                   No books in the library!                                        |");
            System.out.println(
                    "+==================================================================================================+");
            return;
        }

        while (true) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                      SEARCH FOR BOOK                                              |");
            System.out.println(
                    "+==================================================================================================+");
            System.out.println();

            String title = validator.getValidString("Enter book title to search : ");
            Book book = library.findBookByTitle(title);

            if (book != null) {
                System.out.println();
                System.out.println(
                        "+==================================================================================================+");
                System.out.println(
                        "|                                       BOOK FOUND!                                                 |");
                System.out.println(
                        "+==================================================================================================+");
                System.out.println("|  Title  : " + book.getTitle());
                System.out.println("|  Author : " + book.getAuthor());
                System.out.println("|  Year   : " + book.getYear());
                System.out.println("|  Pages  : " + book.getPages());
                System.out.println(
                        "+==================================================================================================+");
                System.out.println();
            } else {
                System.out.println();
                System.out.println(
                        "+==================================================================================================+");
                System.out.println(
                        "|                                     BOOK NOT FOUND!                                               |");
                System.out.println(
                        "+==================================================================================================+");
                System.out.println();
            }

            String choice = validator.getYesOrNo("Search again? (y/n) : ");
            if (choice.equals("n")) {
                break;
            }
        }
    }

    public void editBookMenu() {
        if (library.isEmpty()) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                   No books in the library!                                        |");
            System.out.println(
                    "+==================================================================================================+");
            return;
        }

        while (true) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                      EDIT BOOK INFO                                               |");
            System.out.println(
                    "+==================================================================================================+");
            System.out.println();

            String oldTitle = validator.getValidString("Enter book title to edit : ");
            Book oldBook = library.findBookByTitle(oldTitle);

            if (oldBook != null) {
                System.out.println();
                System.out.println("[SUCCESS] Book found! Enter new details (press Enter to keep old value):");
                System.out.println();

                System.out.println("Old Title : " + oldBook.getTitle());
                String newTitle = validator.getValidString("New Title (letters only) : ");
                if (newTitle.isEmpty()) {
                    newTitle = oldBook.getTitle();
                } else {
                    while (!newTitle.matches("[a-zA-Z ]+")) {
                        System.out.println("[ERROR] Title must contain only letters and spaces!");
                        newTitle = validator.getValidString("New Title (letters only) : ");
                        if (newTitle.isEmpty()) {
                            newTitle = oldBook.getTitle();
                            break;
                        }
                    }
                }

                System.out.println();
                System.out.println("Old Author : " + oldBook.getAuthor());
                String newAuthor = validator.getValidString("New Author (letters only) : ");
                if (newAuthor.isEmpty()) {
                    newAuthor = oldBook.getAuthor();
                } else {
                    while (!newAuthor.matches("[a-zA-Z ]+")) {
                        System.out.println("[ERROR] Author must contain only letters and spaces!");
                        newAuthor = validator.getValidString("New Author (letters only) : ");
                        if (newAuthor.isEmpty()) {
                            newAuthor = oldBook.getAuthor();
                            break;
                        }
                    }
                }

                System.out.println();
                System.out.println("Old Year : " + oldBook.getYear());
                String yearInput = validator.getValidString("New Year : ");
                int newYear = oldBook.getYear();
                if (!yearInput.isEmpty()) {
                    try {
                        newYear = Integer.parseInt(yearInput);
                        if (newYear <= 0) {
                            System.out.println("[ERROR] Invalid year! Keeping old value.");
                            newYear = oldBook.getYear();
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Invalid input! Keeping old value.");
                    }
                }

                System.out.println();
                System.out.println("Old Pages : " + oldBook.getPages());
                String pagesInput = validator.getValidString("New Pages : ");
                int newPages = oldBook.getPages();
                if (!pagesInput.isEmpty()) {
                    try {
                        newPages = Integer.parseInt(pagesInput);
                        if (newPages <= 0) {
                            System.out.println("[ERROR] Invalid pages! Keeping old value.");
                            newPages = oldBook.getPages();
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Invalid input! Keeping old value.");
                    }
                }

                Book newBook = new Book(newTitle, newAuthor, newYear, newPages);
                if (library.updateBook(oldTitle, newBook)) {
                    System.out.println();
                    System.out.println("[SUCCESS] Book updated successfully!");
                }
            } else {
                System.out.println();
                System.out.println("[ERROR] Book not found!");
            }

            String choice = validator.getYesOrNo("Edit another book? (y/n) : ");
            if (choice.equals("n")) {
                break;
            }
        }
    }

    public void deleteBookMenu() {
        if (library.isEmpty()) {
            System.out.println();
            System.out.println(
                    "+==================================================================================================+");
            System.out.println(
                    "|                                   No books in the library!                                        |");
            System.out.println(
                    "+==================================================================================================+");
            return;
        }

        System.out.println();
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                    DELETE BOOK SECTION                                            |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println();

        int numBooks = validator.getValidPositiveNumber("How many books to delete? : ");

        for (int i = 0; i < numBooks; i++) {
            String title = validator.getValidString("\nEnter book title to delete : ");
            Book book = library.findBookByTitle(title);

            if (book != null) {
                System.out.println();
                System.out.println("Book found: " + book.getTitle() + " by " + book.getAuthor());
                String choice = validator.getYesOrNo("Delete this book? (y/n) : ");

                if (choice.equals("y")) {
                    library.deleteBook(title);
                    System.out.println("[SUCCESS] Book deleted successfully!");
                } else {
                    System.out.println("[WARNING] Delete cancelled.");
                }
            } else {
                System.out.println();
                System.out.println("[ERROR] Book not found!");
            }
        }
    }

    public void exitMenu() {
        library.save();
        System.out.println();
        System.out.println(
                "+==================================================================================================+");
        System.out.println(
                "|                                                                                                  |");
        System.out.println(
                "|            Thank you for using our library. We hope you have benefited from our books.            |");
        System.out.println(
                "|                                                                                                  |");
        System.out.println(
                "|                                  Please visit us again. Goodbye!                                  |");
        System.out.println(
                "|                                                                                                  |");
        System.out.println(
                "+==================================================================================================+");
        System.out.println();
    }

    public void run() {
        while (true) {
            displayMainMenu();
            int choice = validator.getValidNumber("Choose Option (1-6) : ");
            System.out.println();

            switch (choice) {
                case 1:
                    addBookMenu();
                    break;
                case 2:
                    showAllBooksMenu();
                    break;
                case 3:
                    searchBookMenu();
                    break;
                case 4:
                    editBookMenu();
                    break;
                case 5:
                    deleteBookMenu();
                    break;
                case 6:
                    exitMenu();
                    validator.close();
                    return;
                default:
                    System.out.println("[ERROR] Invalid option! Please enter 1-6.");
                    System.out.println();
            }
        }
    }
}