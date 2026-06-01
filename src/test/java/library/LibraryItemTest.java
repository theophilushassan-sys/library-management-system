package library;

import library.model.Book;
import library.model.DVD;
import library.model.Magazine;
import library.model.LibraryItem;

public class LibraryItemTest {

    private int passed = 0;
    private int failed = 0;

    public static void main(String[] args) {
        LibraryItemTest test = new LibraryItemTest();
        test.runAll();
        test.printSummary();
    }

    public void runAll() {
        System.out.println("=== LibraryItem Tests ===\n");

        testBookCreation();
        testDVDCreation();
        testMagazineCreation();
        testInvalidIdThrows();
        testInvalidTitleThrows();
        testInvalidAuthorThrows();
        testCheckOut();
        testCheckOutAlreadyCheckedOut();
        testReturnItem();
        testReturnNotCheckedOut();
        testLoanPeriods();
        testPolymorphicType();
        testEquality();
        testCompareTo();
    }

    private void testBookCreation() {
        Book book = new Book("B001", "Clean Code", "Robert Martin", "978-0132350884", 2008, Book.Genre.TECHNOLOGY);
        assertEq("Book creation - id", "B001", book.getId());
        assertEq("Book creation - title", "Clean Code", book.getTitle());
        assertEq("Book creation - author", "Robert Martin", book.getAuthor());
        assertEq("Book creation - type", "Book", book.getType());
        assertEq("Book creation - genre", Book.Genre.TECHNOLOGY, book.getGenre());
        assertFalse("Book creation - not checked out", book.isCheckedOut());
    }

    private void testDVDCreation() {
        DVD dvd = new DVD("D001", "The Matrix", "Wachowskis", 136, 1999);
        assertEq("DVD creation - type", "DVD", dvd.getType());
        assertEq("DVD creation - runtime", 136, dvd.getRuntimeMinutes());
    }

    private void testMagazineCreation() {
        Magazine mag = new Magazine("M001", "SciAm", "Springer", 342, 2024);
        assertEq("Magazine creation - type", "Magazine", mag.getType());
        assertEq("Magazine creation - issue", 342, mag.getIssueNumber());
    }

    private void testInvalidIdThrows() {
        assertThrows("Null ID", IllegalArgumentException.class, () ->
                new Book("", "Title", "Author", "ISBN", 2020, Book.Genre.FICTION));
    }

    private void testInvalidTitleThrows() {
        assertThrows("Null title", IllegalArgumentException.class, () ->
                new Book("B099", "", "Author", "ISBN", 2020, Book.Genre.FICTION));
    }

    private void testInvalidAuthorThrows() {
        assertThrows("Null author", IllegalArgumentException.class, () ->
                new Book("B099", "Title", "", "ISBN", 2020, Book.Genre.FICTION));
    }

    private void testCheckOut() {
        Book book = new Book("B010", "Test", "Author", "ISBN", 2020, Book.Genre.FICTION);
        book.checkOut();
        assertTrue("Check out sets checked out", book.isCheckedOut());
        assertTrue("Check out sets due date", book.getDueDate() != null);
    }

    private void testCheckOutAlreadyCheckedOut() {
        Book book = new Book("B011", "Test", "Author", "ISBN", 2020, Book.Genre.FICTION);
        book.checkOut();
        assertThrows("Double check out", IllegalStateException.class, book::checkOut);
    }

    private void testReturnItem() {
        Book book = new Book("B012", "Test", "Author", "ISBN", 2020, Book.Genre.FICTION);
        book.checkOut();
        book.returnItem();
        assertFalse("Return clears checked out", book.isCheckedOut());
        assertTrue("Return clears due date", book.getDueDate() == null);
    }

    private void testReturnNotCheckedOut() {
        Book book = new Book("B013", "Test", "Author", "ISBN", 2020, Book.Genre.FICTION);
        assertThrows("Return when not checked out", IllegalStateException.class, book::returnItem);
    }

    private void testLoanPeriods() {
        assertEq("Book loan period", 21, new Book("B020", "T", "A", "I", 2020, Book.Genre.FICTION).getLoanPeriodDays());
        assertEq("DVD loan period", 7, new DVD("D020", "T", "D", 90, 2020).getLoanPeriodDays());
        assertEq("Magazine loan period", 14, new Magazine("M020", "T", "P", 1, 2020).getLoanPeriodDays());
    }

    private void testPolymorphicType() {
        LibraryItem item = new Book("B030", "Test", "Author", "ISBN", 2020, Book.Genre.FICTION);
        assertEq("Polymorphic type", "Book", item.getType());
    }

    private void testEquality() {
        Book a = new Book("B040", "Title A", "Author A", "ISBN-A", 2020, Book.Genre.FICTION);
        Book b = new Book("B040", "Title B", "Author B", "ISBN-B", 2021, Book.Genre.SCIENCE);
        assertTrue("Same ID equals", a.equals(b));
        assertEq("Same ID hashCode", a.hashCode(), b.hashCode());

        Book c = new Book("B041", "Title A", "Author A", "ISBN-A", 2020, Book.Genre.FICTION);
        assertFalse("Different ID not equals", a.equals(c));
    }

    private void testCompareTo() {
        Book alpha = new Book("B050", "Alpha", "A", "I", 2020, Book.Genre.FICTION);
        Book beta = new Book("B051", "Beta", "A", "I", 2020, Book.Genre.FICTION);
        assertTrue("Alpha < Beta", alpha.compareTo(beta) < 0);
        assertTrue("Beta > Alpha", beta.compareTo(alpha) > 0);
        assertEq("Same title compareTo", 0, alpha.compareTo(alpha));
    }

    // --- Test helpers ---

    private void assertEq(String name, Object expected, Object actual) {
        if (expected.equals(actual)) {
            System.out.println("  PASS: " + name);
            passed++;
        } else {
            System.out.println("  FAIL: " + name + " — expected [" + expected + "] got [" + actual + "]");
            failed++;
        }
    }

    private void assertTrue(String name, boolean condition) {
        if (condition) { System.out.println("  PASS: " + name); passed++; }
        else { System.out.println("  FAIL: " + name + " — expected true"); failed++; }
    }

    private void assertFalse(String name, boolean condition) {
        assertTrue(name, !condition);
    }

    private void assertThrows(String name, Class<? extends Exception> expected, Runnable action) {
        try {
            action.run();
            System.out.println("  FAIL: " + name + " — no exception thrown");
            failed++;
        } catch (Exception e) {
            if (expected.isInstance(e)) {
                System.out.println("  PASS: " + name + " — caught " + e.getClass().getSimpleName());
                passed++;
            } else {
                System.out.println("  FAIL: " + name + " — expected " + expected.getSimpleName() + " got " + e.getClass().getSimpleName());
                failed++;
            }
        }
    }

    private void printSummary() {
        System.out.println("\n--- Results: " + passed + " passed, " + failed + " failed ---");
        if (failed > 0) System.exit(1);
    }
}
