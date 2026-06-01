# Library Management System

A console-based Library Management System built in Java 21 demonstrating object-oriented programming, custom data structures, algorithms, and comprehensive testing.

## Features

- Manage books, DVDs, and magazines
- Check out and return items with automatic due-date tracking
- Search by title (fuzzy) and filter by genre
- Overdue item detection and library statistics
- Interactive console menu

## Architecture

```
src/main/java/library/
├── model/                        # Domain objects
│   ├── LibraryItem.java          # Abstract base class
│   ├── Book.java                 # 21-day loan period
│   ├── DVD.java                  # 7-day loan period
│   └── Magazine.java             # 14-day loan period
├── datastructures/               # Custom implementations
│   ├── HashMap.java              # Hash table with chaining & dynamic resizing
│   ├── LinkedList.java           # Singly linked list with Iterator
│   └── BinarySearchTree.java    # BST with insert, remove, traversal
├── util/
│   └── SearchAlgorithms.java     # Binary search, merge sort, fuzzy search
├── service/
│   └── LibraryService.java       # Business logic layer
└── LibraryApp.java               # Console UI entry point

src/test/java/library/
├── LibraryItemTest.java          # 29 tests — model objects & validation
├── DataStructuresTest.java       # 54 tests — HashMap, LinkedList, BST, algorithms
└── LibraryServiceTest.java       # 20 tests — business logic & integration
```

## OOP Principles

| Principle | Implementation |
|-----------|---------------|
| **Abstraction** | `LibraryItem` is abstract with abstract methods `getType()` and `getLoanPeriodDays()` |
| **Encapsulation** | Private fields, controlled state transitions via `checkOut()` and `returnItem()` |
| **Inheritance** | `Book`, `DVD`, `Magazine` extend `LibraryItem`, inheriting shared fields and behavior |
| **Polymorphism** | Runtime dispatch through abstract methods; `Comparable<LibraryItem>` enables cross-type sorting |

## Data Structures

| Structure | Key Features | Time Complexity |
|-----------|-------------|-----------------|
| **HashMap** | Separate chaining, resizes at 0.75 load factor | O(1) avg put/get/remove |
| **LinkedList** | Head/tail pointers, `Iterable<T>` support | O(1) add/remove at ends |
| **Binary Search Tree** | Full CRUD, in-order successor removal, traversal | O(log n) avg operations |

## Algorithms

| Algorithm | Complexity | Purpose |
|-----------|-----------|---------|
| Binary Search | O(log n) | Find items in sorted lists |
| Merge Sort | O(n log n) | Stable sorting |
| Fuzzy Search | O(n) | Case-insensitive title matching |

## Testing

**103 tests across 3 suites — all passing**

- **Positive tests**: object creation, CRUD, search, sort, traversal
- **Negative tests**: invalid input, double check-out, removing checked-out items
- **Edge cases**: HashMap resize under load, BST node removal with two children, boundary binary search

## How to Run

**Prerequisites**: Java 21+

```bash
# Compile
javac -d out src/main/java/library/model/*.java \
    src/main/java/library/datastructures/*.java \
    src/main/java/library/util/*.java \
    src/main/java/library/service/*.java \
    src/main/java/library/LibraryApp.java \
    src/test/java/library/*.java

# Run the application
java -cp out library.LibraryApp

# Run tests
java -cp out library.LibraryItemTest
java -cp out library.DataStructuresTest
java -cp out library.LibraryServiceTest
```

## Skills Demonstrated

Java 21, OOP, Data Structures, Algorithms, Unit Testing, Technical Documentation
