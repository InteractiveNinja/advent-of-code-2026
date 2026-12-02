package me.nadolny.aoc.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

public class FileUtil {

    public static <T> String loadInputFile(Class<T> c) {
        try (FileReader fr = new FileReader(Objects.requireNonNull(c.getResource("input.txt")).getFile());
             BufferedReader br = new BufferedReader(fr)) {
            return br.readAllAsString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
