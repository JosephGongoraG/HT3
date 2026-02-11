package util;

import java.io.*;
import java.util.*;
//Reads the file created by the random number generator
public class FileUtils {

    public static Integer[] readNumbers(String fileName) throws IOException {
        List<Integer> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Integer.parseInt(line));
            }
        }
        return list.toArray(new Integer[0]);
    }
}