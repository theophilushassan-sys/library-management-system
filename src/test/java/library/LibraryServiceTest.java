package library;

import library.model.Book;
import library.model.DVD;
import library.model.LibraryItem;
import library.service.LibraryService;

import java.util.List;

public class LibraryServiceTest {

    private int passed = 0;
    private int failed = 0;

    public static void main(String[] args) {
        LibraryServiceTest test = new LibraryServiceTest();
        test.runAll();
        test.printSummary();
    }

    private LibraryService createPopulatedService() {
        LibraryService svc = new LibraryService();
        svc.addItem(new Book("B001", "Clean Code", "Robert Martin", "978-0132350884", 2008, Book.Genre.TECHNOLOGY));
        svc.addItem(new Book("B002", "Design Patterns", "Gang of Four", "978-0201633610", 1994, Book.Genre.TECHNOLOGY));
        svc.addItem(new Book("B003", "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 1925, Book.Genre.FICTION));
        svc.addItem(new DVD("D001", "The Matrix", "Wachowskis", 136, 1999));
        return svc;
    }

    public void runAll() {
        System.out.println("=== LibraryService Tests ===\n");

        testAddAndRetrieve();
        testAddDuplicate();
        testGetNotFound();
        testCheckOutAndReturn();
        testSearchByTitle();
        testSearchNoMatch();
        testGetByGenre();
        testRemoveItem();
        testRemoveCheckedOut();
        testGetCheckedOutItems();
        testGetAllSorted();
        testStatistics();
    }

    private void testAddAndRetrieve() {
        LibraryService svc = createPopulatedService();
        LibraryItem item = svc.getItem("B001");
        assertEq("Add and retrieve", "Clean Code", item.getTitle());
        assertEq("Total items", 4, svc.totalItems());
    }

    private void testAddDuplicate() {
        LibraryService svc = createPopulatedService();
        assertThrows("Duplicate ID", IllegalArgumentException.class, () ->
                svc.addItem(new Book("B001", "Duplicate", "Author", "ISBN", 2020, Book.Genre.FICTION)));
    }

    private void testGetNotFound() {
        LibraryService svc = createPopulatedService();
        assertThrows("Get not found", IllegalArgumentException.class, () -> svc.getItem("MISSING"));
    }

    private void testCheckOutAndReturn() {
        LibraryService svc = createPopulatedService();
        svc.checkOut("B001");
        assertTrue("Item is checked out", svc.getItem("B001").isCheckedOut());

        svc.returnItem("B001");
        assertFalse("Item is returned", svc.getItem("B001").isCheckedOut());
    }

    private void testSearchByTitle() {
        LibraryService svc = createPopulatedService();
        List<LibraryItem> results = svc.searchByTitle("code");
        assertEq("Search 'code' count", 1, results.size());
        assertEq("Search 'code' result", "Clean Code", results.get(0).getTitle());
    }

    private void testSearchNoMatch() {
        LibraryService svc = createPopulatedService();
        List<LibraryItem> results = svc.searchByTitle("zzzznotfound");
        assertEq("Search no match", 0, results.size());
    }

    private void testGetByGenre() {
        LibraryService svc = createPopulatedService();
        List<LibraryItem> techBooks = svc.getByGenre(Book.Genre.TECHNOLOGY);
        assertEq("Tech books count", 2, techBooks.size());

        List<LibraryItem> fictionBooks = svc.getByGenre(Book.Genre.FICTION);
        assertEq("Fiction books count", 1, fictionBooks.size());
    }

    private void testRemoveItem() {
        LibraryService svc = createPopulatedService();
        svc.removeItem("D001");
        assertEq("Size after remove", 3, svc.totalItems());
        assertThrows("Get removed item", IllegalArgumentException.class, () -> svc.getItem("D001"));
    }

    private void testRemoveCheckedOut() {
        LibraryService svc = createPopulatedService();
        svc.checkOut("B002");
        assertThrows("Remove checked out", IllegalStateException.class, () -> svc.removeItem("B002"));
    }

    private void testGetCheckedOutItems() {
        LibraryService svc = createPopulatedService();
        svc.checkOut("B001");
        svc.checkOut("D001");
        List<LibraryItem> checked = svc.getCheckedOutItems();
        assertEq("Checked out count", 2, checked.size());
    }

    private void testGetAllSorted() {
        LibraryService svc = createPopulatedService();
        List<LibraryItem> sorted = svc.getAllSorted();
        assertEq("Sorted count", 4, sorted.size());
        assertEq("Sorted first", "Clean Code", sorted.get(0).getTitle());
        assertEq("Sorted last", "The Matrix", sorted.get(3).getTitle());
    }

    private void testStatistics() {
        LibraryService svc = createPopulatedService();
        svc.checkOut("B001");
        assertEq("Total items", 4, svc.totalItems());
        assertEq("Available items", 3, svc.availableItems());
    }

    // --- Test helpers ---

    private void assertEq(String name, Object expected, Object actual) {
        if (expected.equals(actual)) { System.out.println("  PASS: " + name); passed++; }
        else { System.out.println("  FAIL: " + name + " — expected [" + expected + "] got [" + actual + "]"); failed++; }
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
            System.out.println("  FAIL: " + name + " — no exception thrown"); failed++;
        } catch (Exception e) {
            if (expected.isInstance(e)) { System.out.println("  PASS: " + name); passed++; }
            else { System.out.println("  FAIL: " + name + " — wrong exception: " + e.getClass().getSimpleName()); failed++; }
        }
    }

    private void printSummary() {
        System.out.println("\n--- Results: " + passed + " passed, " + failed + " failed ---");
        if (failed > 0) System.exit(1);
    }
}
