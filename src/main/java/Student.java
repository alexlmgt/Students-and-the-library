import java.util.List;

public class Student {
    private String name;
    private String surname;
    private List<Book> books;


    public Student(String name, String surname, List<Book> books) {
        this.name = name;
        this.surname = surname;
        this.books = books;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return getName() + " " + getSurname();
    }
}
