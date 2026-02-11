package sort;
//An interface that just reminds me to implement the same method for simplicity.
public interface SortAlgorithm<T extends Comparable<T>> {
    void sort(T[] data);
}