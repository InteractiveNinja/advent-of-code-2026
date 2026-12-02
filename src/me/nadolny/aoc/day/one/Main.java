package me.nadolny.aoc.day.one;


import me.nadolny.aoc.util.FileUtil;

import java.util.*;

public class Main {
    void main() {
        String input = FileUtil.loadInputFile(this.getClass());
        Map<Integer, Integer> numberCount = new HashMap<>();
        for (String s : input.split("\n")) {
            int i = Integer.parseInt(s);
            Integer mapCount = numberCount.getOrDefault(i, 0);
            numberCount.put(i, mapCount + 1);
        }
        Set<Integer> uniqueNumbers = numberCount.keySet();
        List<Integer> highToLow = uniqueNumbers.stream().sorted(Comparator.comparing(numberCount::get)).toList().reversed();

        //first star
        int first = highToLow.get(0);
        int second = highToLow.get(1);
        int third = highToLow.get(2);
        System.out.println(first * second * third);

        //second star
        List<Integer> lowToHigh = highToLow.reversed();
        first = lowToHigh.get(0);
        second = lowToHigh.get(1);
        third = lowToHigh.get(2);
        System.out.println(first * second * third);
    }
}
