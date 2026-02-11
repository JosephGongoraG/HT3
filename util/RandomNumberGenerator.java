package util;

import java.io.*;
import java.util.Random;
//Creates a text file with numbers in a random order
public class RandomNumberGenerator {

    private static final String FILE_NAME = "numbers.txt";

    public static void generateOnce(int amount) throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            System.out.println("Archivo ya existe. No se generará de nuevo.");
            return;
        }

        Random rand = new Random();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (int i = 0; i < amount; i++) {
                bw.write(Integer.toString(rand.nextInt(100000)));
                bw.newLine();
            }
        }
    }
}