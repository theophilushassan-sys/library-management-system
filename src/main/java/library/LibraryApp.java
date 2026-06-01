package library;

import library.model.Book;
import library.model.DVD;
import library.model.Magazine;
import library.model.LibraryItem;
import library.service.LibraryService;

import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private final LibraryService service;
    private final Scanner scanner;

    public LibraryApp() {
        this.service = new LibraryService();
        this.scanner = new Scanner(System.in);
        loadSampleData();
    }

    private void loadSampleData() {
        service.addItem(new Book("B001", "Clean Code", "Robert C. Martin", "978-0132350884", 2008, Book.Genre.TECHNOLOGY));
        service.addItem(new Book("B002", "Design Patterns", "Gang of Four", "978-0201633610", 1994, Book.Genre.TECHNOLOGY));
        service.addItem(new Book("B003", "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 1925, Book.Genre.FICTION));
        service.addItem(new Book("B004", "A Brief History of Time", "Stephen Hawking", "978-0553380163", 1988, Book.Genre.SCIENCE));
        service.addItem(new DVD("D001", "The Matrix", "Wachowskis", 136, 1999));
        service.addItem(new DVD("D002", "Inception", "Christopher Nolan", 148, 2010));
        service.addItem(new Magazine("M001", "Scientific American", "Springer Nature", 342, 2024));
        service.addItem(new Magazine("M002", "IEEE Spectrum", "IEEE", 61, 2024));
    }

    public void run() {
        System.out.println("=== Library Management System ===\n");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> listAllItems();
                case "2" -> searchItems();
                case "3" -> checkOutItem();
                case "4" -> returnItem();
                case "5" -> viewCheckedOut();
                case "6" -> addNewBook();
                case "7" -> removeItem();
                case "8" -> viewStats();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("1. List all items (sorted by title)");
        System.out.println("2. Search by title");
        System.out.println("3. Check out an item");
        System.out.println("4. Return an item");
        System.out.println("5. View checked-out items");
        System.out.println("6. Add a new book");
        System.out.println("7. Remove an item");
        System.out.println("8. View statistics");
        System.out.println("0. Exit");
        System.out.print("\nChoice: ");
    }

    private void listAllItems() {
        System.out.println("\n--- All Items ---");
        for (LibraryItem item : service.getAllSorted()) {
            System.out.println("  " + item);
        }
    }

    private void searchItems() {
        System.out.print("Search title: ");
        String query = scanner.nextLine().trim();
        List<LibraryItem> results = service.searchByTitle(query);
        if (results.isEmpty()) {
            System.out.println("No items found.");
        } else {
            results.forEach(item -> System.out.println("  " + item));
        }
    }

    private void checkOutItem() {
        System.out.print("Enter item ID: ");
        String id = scanner.nextLine().trim();
        try {
            service.checkOut(id);
            System.out.println("Checked out: " + service.getItem(id));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void returnItem() {
        System.out.print("Enter item ID: ");
        String id = scanner.nextLine().trim();
        try {
            service.returnItem(id);
            System.out.println("Returned: " + service.getItem(id));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewCheckedOut() {
        System.out.println("\n--- Checked-Out Items ---");
        List<LibraryItem> items = service.getCheckedOutItems();
        if (items.isEmpty()) {
            System.out.println("  No items currently checked out.");
        } else {
            items.forEach(item -> System.out.println("  " + item));
        }
    }

    private void addNewBook() {
        try {
            System.out.print("ID: ");
            String id = scanner.nextLine().trim();
            System.out.print("Title: ");
            String title = scanner.nextLine().trim();
            System.out.print("Author: ");
            String author = scanner.nextLine().trim();
            System.out.print("ISBN: ");
            String isbn = scanner.nextLine().trim();
            System.out.print("Year: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Genre (FICTION, NON_FICTION, SCIENCE, TECHNOLOGY, HISTORY, BIOGRAPHY, REFERENCE): ");
            Book.Genre genre = Book.Genre.valueOf(scanner.nextLine().trim().toUpperCase());

            service.addItem(new Book(id, title, author, isbn, year, genre));
            System.out.println("Book added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeItem() {
        System.out.print("Enter item ID to remove: ");
        String id = scanner.nextLine().trim();
        try {
            service.removeItem(id);
            System.out.println("Item removed.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewStats() {
        System.out.println("\n--- Library Statistics ---");
        System.out.println("  Total items: " + service.totalItems());
        System.out.println("  Available:   " + service.availableItems());
        System.out.println("  Checked out: " + (service.totalItems() - service.availableItems()));
        System.out.println("  Overdue:     " + service.getOverdueItems().size());
    }

    public static void main(String[] args) {
        new LibraryApp().run();
    }
}
