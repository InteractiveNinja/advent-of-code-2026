package me.nadolny.aoc.day.two;

import me.nadolny.aoc.util.FileUtil;

public class Main {
    void main() {
        String[] pattern = "roygbv".split("");
        String[] commands = FileUtil.loadInputFile(this.getClass()).split("");
        int commandPosition = 0;
        int distanceWalked = 0;

        while (commandPosition < commands.length) {
            String command = commands[commandPosition];
            distanceWalked++; // walk one step more
            while (!pattern[distanceWalked % pattern.length].equals(command)) {
                distanceWalked++;
            }
            commandPosition++;
        }

        //first star
        System.out.println(distanceWalked);
    }
}
