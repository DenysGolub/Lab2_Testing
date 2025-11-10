import org.example.Book;
import org.example.BookSorter;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class BookSorterTest {

    private final List<Book> libraryBooks = List.of(
            new Book("The Witcher", 1993, 15.5f, "Sapkowski"),
            new Book("Dark Souls", 2016, 30.0f, "Miyazaki"),
            new Book("Assassin’s Creed", 2009, 20.0f, "Bowden")
    );

    @Test
    void testSortByTitle() {
        List<Book> books = new ArrayList<>(this.libraryBooks);
        List<Book> sorted = BookSorter.sortByTitle(books);

        assertEquals("Assassin’s Creed", sorted.get(0).get_title());
        assertEquals("Dark Souls", sorted.get(1).get_title());
        assertEquals("The Witcher", sorted.get(2).get_title());
    }

    @Test
    void testSortByAuthor() {
        List<Book> books = new ArrayList<>(this.libraryBooks);
        List<Book> sorted = BookSorter.sortByAuthor(books);

        assertEquals("Bowden", sorted.get(0).get_author());
        assertEquals("Miyazaki", sorted.get(1).get_author());
        assertEquals("Sapkowski", sorted.get(2).get_author());
    }

    @Test
    void testSortByYear() {
        List<Book> books = new ArrayList<>(this.libraryBooks);
        List<Book> sorted = BookSorter.sortByYear(books);

        assertEquals(1993, sorted.get(0).get_publicationYear());
        assertEquals(2009, sorted.get(1).get_publicationYear());
        assertEquals(2016, sorted.get(2).get_publicationYear());
    }

    @Test
    void testSortByPrice() {
        List<Book> books = new ArrayList<>(this.libraryBooks);
        List<Book> sorted = BookSorter.sortByPrice(books);

        assertEquals(15.5f, sorted.get(0).get_price());
        assertEquals(20.0f, sorted.get(1).get_price());
        assertEquals(30.0f, sorted.get(2).get_price());
    }

    @Test
    void testEmptyList() {
        List<Book> books = new ArrayList<>();
        List<Book> sorted = BookSorter.sortByTitle(books);
        assertTrue(sorted.isEmpty());
    }

    @Test
    void testSingleBook() {
        List<Book> books = List.of(this.libraryBooks.get(0));
        List<Book> sorted = BookSorter.sortByAuthor(new ArrayList<>(books));
        assertEquals("The Witcher", sorted.get(0).get_title());
    }
}
