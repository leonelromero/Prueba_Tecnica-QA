package co.com.selenium.logic;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringSorter {
    public static String sortWords(String input) {
        return Arrays.stream(input.toLowerCase().split(" "))
                .sorted()
                .collect(Collectors.joining(" "));
    }
}
