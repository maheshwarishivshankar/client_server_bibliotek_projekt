package test;

import complitebuild.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void borrowBookShouldMakeBookUnavailable() {

        Book book = new Book("1","Pippi långstrump",1945,"Astrid Lindgren");

        boolean success = book.borrow();
        assertTrue(success);
        assertFalse(book.isAvailable());
    }
}