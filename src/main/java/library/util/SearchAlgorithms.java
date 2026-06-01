package library.util;

import java.util.ArrayList;
import java.util.List;

public class SearchAlgorithms {

    public static <T extends Comparable<T>> int binarySearch(List<T> sortedList, T target) {
        int low = 0;
        int high = sortedList.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = target.compareTo(sortedList.get(mid));
            if (cmp == 0) return mid;
            if (cmp < 0) high = mid - 1;
            else low = mid + 1;
        }
        return -1;
    }

    public static <T extends Comparable<T>> void mergeSort(List<T> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<T> left = new ArrayList<>(list.subList(0, mid));
        List<T> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);
        merge(list, left, right);
    }

    private static <T extends Comparable<T>> void merge(List<T> result, List<T> left, List<T> right) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.set(k++, left.get(i++));
            } else {
                result.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) result.set(k++, left.get(i++));
        while (j < right.size()) result.set(k++, right.get(j++));
    }

    public static List<String> fuzzySearch(List<String> items, String query) {
        List<String> matches = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        for (String item : items) {
            if (item.toLowerCase().contains(lowerQuery)) {
                matches.add(item);
            }
        }
        return matches;
    }
}
