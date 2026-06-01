package library.service;

import library.datastructures.HashMap;
import library.datastructures.BinarySearchTree;
import library.model.LibraryItem;
import library.model.Book;
import library.util.SearchAlgorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryService {
    private final HashMap<String, LibraryItem> catalog;
    private final BinarySearchTree<LibraryItem> sortedIndex;

    public LibraryService() {
        this.catalog = new HashMap<>();
        this.sortedIndex = new BinarySearchTree<>();
    }

    public void addItem(LibraryItem item) {
        if (catalog.containsKey(item.getId())) {
            throw new IllegalArgumentException("Item with ID already exists: " + item.getId());
        }
        catalog.put(item.getId(), item);
        sortedIndex.insert(item);
    }

    public LibraryItem getItem(String id) {
        LibraryItem item = catalog.get(id);
        if (item == null) {
            throw new IllegalArgumentException("Item not found: " + id);
        }
        return item;
    }

    public void removeItem(String id) {
        LibraryItem item = catalog.get(id);
        if (item == null) {
            throw new IllegalArgumentException("Item not found: " + id);
        }
        if (item.isCheckedOut()) {
            throw new IllegalStateException("Cannot remove checked-out item: " + id);
        }
        catalog.remove(id);
        sortedIndex.remove(item);
    }

    public void checkOut(String id) {
        getItem(id).checkOut();
    }

    public void returnItem(String id) {
        getItem(id).returnItem();
    }

    public List<LibraryItem> searchByTitle(String query) {
        List<String> allTitles = new ArrayList<>();
        List<LibraryItem> allItems = new ArrayList<>();

        for (String key : catalog.keys()) {
            LibraryItem item = catalog.get(key);
            allTitles.add(item.getTitle());
            allItems.add(item);
        }

        List<String> matchedTitles = SearchAlgorithms.fuzzySearch(allTitles, query);
        List<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : allItems) {
            if (matchedTitles.contains(item.getTitle())) {
                results.add(item);
            }
        }
        return results;
    }

    public List<LibraryItem> getByGenre(Book.Genre genre) {
        List<LibraryItem> results = new ArrayList<>();
        for (String key : catalog.keys()) {
            LibraryItem item = catalog.get(key);
            if (item instanceof Book book && book.getGenre() == genre) {
                results.add(book);
            }
        }
        return results;
    }

    public List<LibraryItem> getCheckedOutItems() {
        List<LibraryItem> results = new ArrayList<>();
        for (String key : catalog.keys()) {
            LibraryItem item = catalog.get(key);
            if (item.isCheckedOut()) {
                results.add(item);
            }
        }
        return results;
    }

    public List<LibraryItem> getOverdueItems() {
        List<LibraryItem> results = new ArrayList<>();
        for (String key : catalog.keys()) {
            LibraryItem item = catalog.get(key);
            if (item.isOverdue()) {
                results.add(item);
            }
        }
        return results;
    }

    public List<LibraryItem> getAllSorted() {
        return sortedIndex.inOrder();
    }

    public int totalItems() {
        return catalog.size();
    }

    public int availableItems() {
        int count = 0;
        for (String key : catalog.keys()) {
            if (!catalog.get(key).isCheckedOut()) {
                count++;
            }
        }
        return count;
    }
}
