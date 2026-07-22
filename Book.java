import java.io.Serializable;

public class Book implements Serializable {
    private String title;
    private String author;
    private int year;
    private int pages;

    public Book() {
        this.title = "";
        this.author = "";
        this.year = 0;
        this.pages = 0;
    }

    public Book(String title, String author, int year, int pages) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0) this.year = year;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages > 0) this.pages = pages;
    }
}   