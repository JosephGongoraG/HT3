package sort;

import java.util.*;
//I decided on a block sort as my separate sorting algorithm.
public class BlockSort<T extends Comparable<T>> implements SortAlgorithm<T> {

    @Override
    public void sort(T[] data) {
        int blockSize = (int) Math.sqrt(data.length);
        List<List<T>> blocks = new ArrayList<>();

        for (int i = 0; i < data.length; i += blockSize) {
            List<T> block = new ArrayList<>();
            for (int j = i; j < i + blockSize && j < data.length; j++) {
                block.add(data[j]);
            }
            Collections.sort(block);
            blocks.add(block);
        }

        int index = 0;
        for (List<T> block : blocks) {
            for (T val : block) {
                data[index++] = val;
            }
        }
    }
}