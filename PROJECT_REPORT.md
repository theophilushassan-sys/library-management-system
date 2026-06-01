# Library Management System — Technical Documentation & Project Report

## 1. Project Overview

A console-based Library Management System built in Java 21 that demonstrates object-oriented programming, custom data structures, search algorithms, and comprehensive testing.

**Key capabilities:**
- Manage a catalog of books, DVDs, and magazines
- Check out and return items with automatic due-date tracking
- Search by title (fuzzy) and filter by genre
- Track overdue items and library statistics

---

## 2. Architecture

```
library/
├── model/                    # Domain objects (OOP)
│   ├── LibraryItem.java      # Abstract base class
│   ├── Book.java             # Concrete: 21-day loan period
│   ├── DVD.java              # Concrete: 7-day loan period
│   └── Magazine.java         # Concrete: 14-day loan period
├── datastructures/           # Custom implementations
│   ├── HashMap.java          # Hash table with chaining and dynamic resizing
│   ├── LinkedList.java       # Singly linked list with Iterator support
│   └── BinarySearchTree.java # BST with insert, remove, in-order traversal
├── util/
│   └── SearchAlgorithms.java # Binary search, merge sort, fuzzy search
├── service/
│   └── LibraryService.java   # Business logic layer
└── LibraryApp.java           # Console UI entry point
```

---

## 3. OOP Principles Demonstrated

| Principle | Where Applied |
|-----------|--------------|
| **Abstraction** | `LibraryItem` is abstract — cannot be instantiated directly. Defines `getType()` and `getLoanPeriodDays()` as abstract methods. |
| **Encapsulation** | All fields are `private` with controlled access via getters/setters. State transitions (checkOut/return) are enforced through methods that validate preconditions. |
| **Inheritance** | `Book`, `DVD`, `Magazine` extend `LibraryItem`, inheriting common fields (id, title, yearPublished, checkedOut, dueDate) and behaviors (checkOut, returnItem, isOverdue). |
| **Polymorphism** | `LibraryService` operates on `LibraryItem` references. `getType()` and `getLoanPeriodDays()` dispatch to the correct subclass at runtime. `Comparable<LibraryItem>` enables sorting across types. |

### Class Hierarchy

```
Comparable<LibraryItem>
    └── LibraryItem (abstract)
            ├── Book
            ├── DVD
            └── Magazine
```

---

## 4. Data Structures & Algorithms

### 4.1 Custom HashMap
- **Implementation**: Array of linked-list chains (separate chaining)
- **Default capacity**: 16 buckets
- **Load factor**: 0.75 — triggers resize (double capacity + rehash)
- **Time complexity**: O(1) average for put/get/remove, O(n) worst case
- **Usage**: Primary catalog storage (`id → LibraryItem`)

### 4.2 Custom LinkedList
- **Implementation**: Singly linked with head and tail pointers
- **Operations**: addFirst, addLast, removeFirst, removeLast, get(index), contains
- **Implements**: `Iterable<T>` for for-each loop support
- **Time complexity**: O(1) add/remove at ends, O(n) get by index

### 4.3 Binary Search Tree
- **Operations**: insert, remove, contains, min, max, inOrder, height
- **Removal**: Handles all three cases (leaf, one child, two children with in-order successor)
- **Usage**: Maintains sorted index of all library items for alphabetical listing
- **Time complexity**: O(log n) average, O(n) worst case (degenerate/linear tree)

### 4.4 Search Algorithms
| Algorithm | Type | Complexity | Usage |
|-----------|------|-----------|-------|
| Binary Search | Search | O(log n) | Find items in sorted lists |
| Merge Sort | Sort | O(n log n) | Stable sort for item lists |
| Fuzzy Search | Search | O(n·m) | Title search (case-insensitive substring match) |

---

## 5. Testing Report

### Test Suites

| Suite | Tests | Passed | Failed | Coverage Area |
|-------|-------|--------|--------|---------------|
| LibraryItemTest | 29 | 29 | 0 | Model objects, validation, state transitions |
| DataStructuresTest | 54 | 54 | 0 | HashMap, LinkedList, BST, search algorithms |
| LibraryServiceTest | 20 | 20 | 0 | Business logic, integration |
| **Total** | **103** | **103** | **0** | |

### Test Categories

**Positive tests** — verify correct behavior:
- Object creation and property access
- Check out / return lifecycle
- Search and filter operations
- Data structure CRUD operations
- Sorting and traversal

**Negative tests** — verify error handling:
- Invalid constructor arguments (blank ID, title, author)
- Double check-out throws `IllegalStateException`
- Return when not checked out throws `IllegalStateException`
- Duplicate ID insertion throws `IllegalArgumentException`
- Remove checked-out item throws `IllegalStateException`
- Empty data structure operations throw `NoSuchElementException`
- Out-of-bounds access throws `IndexOutOfBoundsException`
- Null key in HashMap throws `IllegalArgumentException`

**Edge case tests:**
- HashMap resize under load (100 insertions)
- BST removal of nodes with two children (in-order successor swap)
- Binary search at boundaries (first element, last element, not found)
- LinkedList single-element removal

### Debugging Approach

The test framework uses a custom assertion library (no external dependencies) with:
- `assertEq(name, expected, actual)` — equality check with descriptive output
- `assertTrue / assertFalse` — boolean conditions
- `assertThrows(name, exceptionClass, action)` — verifies expected exceptions
- Automatic pass/fail counting with summary and non-zero exit code on failure

---

## 6. How to Build and Run

### Prerequisites
- Java 21+ (tested with Eclipse Adoptium JDK 21.0.11)

### Compile
```
javac -d out src/main/java/library/model/*.java src/main/java/library/datastructures/*.java src/main/java/library/util/*.java src/main/java/library/service/*.java src/main/java/library/LibraryApp.java src/test/java/library/*.java
```

### Run Application
```
java -cp out library.LibraryApp
```

### Run Tests
```
java -cp out library.LibraryItemTest
java -cp out library.DataStructuresTest
java -cp out library.LibraryServiceTest
```

---

## 7. Design Decisions

| Decision | Rationale |
|----------|-----------|
| Custom data structures instead of `java.util` | Demonstrates understanding of how HashMap, LinkedList, and BST work internally |
| Abstract base class over interface | `LibraryItem` shares state (fields) and behavior (checkOut/return), making abstract class the right choice |
| ID-based equality | Two items with the same ID are the same item regardless of other fields changing |
| Title-based `compareTo` | Natural ordering by title enables alphabetical catalog listing |
| No external dependencies | Entire project compiles with `javac` alone — no build tool required |
| Separate test files per concern | Model tests, data structure tests, and service tests are independently runnable |
