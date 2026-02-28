
public final class Book {

    private final String name;
    private final String author;
    private final int pages;
    private final int year;
    private final String genre;

    public Book(String name, String author, int pages, int year, String genre) {
        this.name = name;
        this.author = author;
        this.genre = genre;
        this.pages = pages;
        this.year = year;

    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }


    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }

}
