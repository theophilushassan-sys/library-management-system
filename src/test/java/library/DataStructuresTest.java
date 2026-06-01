package library;

import library.datastructures.HashMap;
import library.datastructures.LinkedList;
import library.datastructures.BinarySearchTree;
import library.util.SearchAlgorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class DataStructuresTest {

    private int passed = 0;
    private int failed = 0;

    public static void main(String[] args) {
        DataStructuresTest test = new DataStructuresTest();
        test.runAll();
        test.printSummary();
    }

    public void runAll() {
        System.out.println("=== Data Structures Tests ===\n");

        System.out.println("-- HashMap --");
        testHashMapPutGet();
        testHashMapOverwrite();
        testHashMapRemove();
        testHashMapContainsKey();
        testHashMapResize();
        testHashMapNullKey();

        System.out.println("\n-- LinkedList --");
        testLinkedListAddFirst();
        testLinkedListAddLast();
        testLinkedListRemoveFirst();
        testLinkedListRemoveLast();
        testLinkedListGet();
        testLinkedListContains();
        testLinkedListEmptyRemove();
        testLinkedListIterator();

        System.out.println("\n-- BinarySearchTree --");
        testBSTInsertAndContains();
        testBSTInOrder();
        testBSTRemoveLeaf();
        testBSTRemoveWithChildren();
        testBSTMinMax();
        testBSTHeight();
        testBSTEmptyMin();

        System.out.println("\n-- Search Algorithms --");
        testBinarySearch();
        testBinarySearchNotFound();
        testMergeSort();
        testFuzzySearch();
    }

    // --- HashMap tests ---

    private void testHashMapPutGet() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        assertEq("Put/Get", 1, map.get("one"));
        assertEq("Put/Get second", 2, map.get("two"));
        assertEq("Size after puts", 2, map.size());
    }

    private void testHashMapOverwrite() {
        HashMap<String, String> map = new HashMap<>();
        map.put("key", "old");
        map.put("key", "new");
        assertEq("Overwrite value", "new", map.get("key"));
        assertEq("Size unchanged", 1, map.size());
    }

    private void testHashMapRemove() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        Integer removed = map.remove("a");
        assertEq("Remove returns value", 1, removed);
        assertTrue("Remove deletes key", map.get("a") == null);
        assertEq("Size after remove", 1, map.size());
    }

    private void testHashMapContainsKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("exists", 42);
        assertTrue("ContainsKey true", map.containsKey("exists"));
        assertFalse("ContainsKey false", map.containsKey("missing"));
    }

    private void testHashMapResize() {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            map.put(i, i * 10);
        }
        assertEq("Size after 100 inserts", 100, map.size());
        assertEq("Get after resize", 500, map.get(50));
        assertEq("Get first after resize", 0, map.get(0));
        assertEq("Get last after resize", 990, map.get(99));
    }

    private void testHashMapNullKey() {
        HashMap<String, Integer> map = new HashMap<>();
        assertThrows("Null key put", IllegalArgumentException.class, () -> map.put(null, 1));
        assertThrows("Null key get", IllegalArgumentException.class, () -> map.get(null));
    }

    // --- LinkedList tests ---

    private void testLinkedListAddFirst() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        assertEq("AddFirst order", 1, list.get(0));
        assertEq("AddFirst size", 3, list.size());
    }

    private void testLinkedListAddLast() {
        LinkedList<String> list = new LinkedList<>();
        list.addLast("a");
        list.addLast("b");
        list.addLast("c");
        assertEq("AddLast last element", "c", list.get(2));
    }

    private void testLinkedListRemoveFirst() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(10);
        list.addLast(20);
        assertEq("RemoveFirst", 10, list.removeFirst());
        assertEq("Size after removeFirst", 1, list.size());
    }

    private void testLinkedListRemoveLast() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        assertEq("RemoveLast", 30, list.removeLast());
        assertEq("Size after removeLast", 2, list.size());
    }

    private void testLinkedListGet() {
        LinkedList<String> list = new LinkedList<>();
        list.addLast("x");
        list.addLast("y");
        assertThrows("Get negative index", IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows("Get out of bounds", IndexOutOfBoundsException.class, () -> list.get(2));
    }

    private void testLinkedListContains() {
        LinkedList<String> list = new LinkedList<>();
        list.addLast("hello");
        list.addLast("world");
        assertTrue("Contains existing", list.contains("hello"));
        assertFalse("Contains missing", list.contains("foo"));
    }

    private void testLinkedListEmptyRemove() {
        LinkedList<Integer> list = new LinkedList<>();
        assertThrows("RemoveFirst empty", NoSuchElementException.class, list::removeFirst);
        assertThrows("RemoveLast empty", NoSuchElementException.class, list::removeLast);
    }

    private void testLinkedListIterator() {
        LinkedList<Integer> list = new LinkedList<>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        int sum = 0;
        for (int val : list) {
            sum += val;
        }
        assertEq("Iterator sum", 6, sum);
    }

    // --- BST tests ---

    private void testBSTInsertAndContains() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        assertTrue("Contains 5", bst.contains(5));
        assertTrue("Contains 3", bst.contains(3));
        assertFalse("Not contains 4", bst.contains(4));
        assertEq("BST size", 3, bst.size());
    }

    private void testBSTInOrder() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.insert(1);
        bst.insert(4);
        List<Integer> expected = Arrays.asList(1, 3, 4, 5, 7);
        assertEq("InOrder traversal", expected, bst.inOrder());
    }

    private void testBSTRemoveLeaf() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.remove(3);
        assertFalse("Removed leaf", bst.contains(3));
        assertEq("Size after remove", 2, bst.size());
    }

    private void testBSTRemoveWithChildren() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.insert(6);
        bst.insert(8);
        bst.remove(7);
        assertFalse("Removed node with children", bst.contains(7));
        assertTrue("Child 6 still exists", bst.contains(6));
        assertTrue("Child 8 still exists", bst.contains(8));
    }

    private void testBSTMinMax() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(5);
        bst.insert(3);
        bst.insert(7);
        bst.insert(1);
        bst.insert(9);
        assertEq("Min", 1, bst.min());
        assertEq("Max", 9, bst.max());
    }

    private void testBSTHeight() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        assertEq("Empty height", -1, bst.height());
        bst.insert(5);
        assertEq("Single node height", 0, bst.height());
        bst.insert(3);
        bst.insert(7);
        assertEq("Balanced height", 1, bst.height());
    }

    private void testBSTEmptyMin() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        assertThrows("Min on empty tree", NoSuchElementException.class, bst::min);
    }

    // --- Search Algorithm tests ---

    private void testBinarySearch() {
        List<Integer> sorted = Arrays.asList(1, 3, 5, 7, 9, 11, 13);
        assertEq("Binary search found", 3, SearchAlgorithms.binarySearch(sorted, 7));
        assertEq("Binary search first", 0, SearchAlgorithms.binarySearch(sorted, 1));
        assertEq("Binary search last", 6, SearchAlgorithms.binarySearch(sorted, 13));
    }

    private void testBinarySearchNotFound() {
        List<Integer> sorted = Arrays.asList(1, 3, 5, 7, 9);
        assertEq("Binary search not found", -1, SearchAlgorithms.binarySearch(sorted, 4));
    }

    private void testMergeSort() {
        List<Integer> data = new ArrayList<>(Arrays.asList(8, 3, 1, 7, 0, 10, 2));
        SearchAlgorithms.mergeSort(data);
        List<Integer> expected = Arrays.asList(0, 1, 2, 3, 7, 8, 10);
        assertEq("Merge sort", expected, data);
    }

    private void testFuzzySearch() {
        List<String> items = Arrays.asList("Clean Code", "Design Patterns", "The Great Gatsby", "Code Complete");
        List<String> results = SearchAlgorithms.fuzzySearch(items, "code");
        assertEq("Fuzzy search count", 2, results.size());
        assertTrue("Fuzzy search contains Clean Code", results.contains("Clean Code"));
        assertTrue("Fuzzy search contains Code Complete", results.contains("Code Complete"));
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
