package org.example;

import java.util.*;

public class BookSorter {

    public static List<Book> sortByTitle(List<Book> books) {
        books.sort(Comparator.comparing(Book::get_title));
        return books;
    }

    public static List<Book> sortByAuthor(List<Book> books) {
        books.sort(Comparator.comparing(Book::get_author));
        return books;
    }

    public static List<Book> sortByYear(List<Book> books) {
        books.sort(Comparator.comparingInt(Book::get_publicationYear));
        return books;
    }

    public static List<Book> sortByPrice(List<Book> books) {
        books.sort(Comparator.comparingDouble(Book::get_price));
        return books;
    }
}
