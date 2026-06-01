package library.model;

import java.time.LocalDate;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    private final String id;
    private String title;
    private int yearPublished;
    private boolean checkedOut;
    private LocalDate dueDate;

    public LibraryItem(String id, String title, int yearPublished) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be null or blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank");
        }
        this.id = id;
        this.title = title;
        this.yearPublished = yearPublished;
        this.checkedOut = false;
        this.dueDate = null;
    }

    public abstract String getType();

    public abstract int getLoanPeriodDays();

    public void checkOut() {
        if (checkedOut) {
            throw new IllegalStateException("Item is already checked out: " + id);
        }
        this.checkedOut = true;
        this.dueDate = LocalDate.now().plusDays(getLoanPeriodDays());
    }

    public void returnItem() {
        if (!checkedOut) {
            throw new IllegalStateException("Item is not checked out: " + id);
        }
        this.checkedOut = false;
        this.dueDate = null;
    }

    public boolean isOverdue() {
        return checkedOut && dueDate != null && LocalDate.now().isAfter(dueDate);
    }

    @Override
    public int compareTo(LibraryItem other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LibraryItem other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s, %d) - %s",
                id, title, getType(), yearPublished,
                checkedOut ? "OUT (due " + dueDate + ")" : "AVAILABLE");
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getYearPublished() { return yearPublished; }
    public void setYearPublished(int yearPublished) { this.yearPublished = yearPublished; }
    public boolean isCheckedOut() { return checkedOut; }
    public LocalDate getDueDate() { return dueDate; }
}
