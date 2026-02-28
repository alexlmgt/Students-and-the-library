
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {




        List<Student> students = getStudents();

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .sorted((x, y) -> Integer.compare(x.getPages(), y.getPages()))
//                .filter(book -> book.getPages() > 100)
                .filter(book -> book.getYear() > 2000)
                .distinct()
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("\nГод выпуска книги: " + year),
                        () -> System.out.println("Книга отсутствует"));




    }

    public static Map<String, Book> getLibraryBooks() {

        Map<String, Book> map = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\JavaProjects\\Students and books\\src\\main\\resources\\books"))) {
            while (reader.ready()) {
                String line = reader.readLine();
                if (line != null) {
                    String name = line;
                    line = reader.readLine();
                    String author = line.replace("Писатель: ", "");
                    line = reader.readLine();
                    int pages = Integer.parseInt(line.replace("Страниц: ", ""));
                    line = reader.readLine();
                    int year = Integer.parseInt(line.replace("Год публикации: ", ""));
                    line = reader.readLine();
                    String genre = line.replace("Жанр: ", "");
                    line = reader.readLine();
                    map.put(name, new Book(name, author, pages, year, genre));
                }
                else {
                    continue;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return map;
    }

    public static List<Student> getStudents() {
        List<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\JavaProjects\\Students and books\\src\\main\\resources\\students"))) {

            while (reader.ready()) {
                String line = reader.readLine();
                String[] box = line.split(" ", 3);
                String surname = box[0];
                String name = box[1];
                String[] books = box[2].trim().replace("- ", "").replace("\"", "").split(", ");
                List<Book> studentBooks = new ArrayList<>();
                Map<String, Book> map = getLibraryBooks();

                for (int b = 0; b < books.length; b++) {
                    if(map.containsKey(books[b])) {
                        studentBooks.add(map.get((books[b])));
                    }
                }
                students.add(new Student(name, surname, studentBooks));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }


}
