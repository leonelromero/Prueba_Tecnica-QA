package co.com.selenium.logic;


import java.util.ArrayList;
import java.util.List;

public class Fibonacci{
    public static List<Integer> generate(int n) {
        List<Integer> sequence = new ArrayList<>();
        if (n <= 0) return sequence;
        sequence.add(0);
        if (n == 1) return sequence;
        sequence.add(1);
        for (int i = 2; i < n; i++) {
            sequence.add(sequence.get(i - 1) + sequence.get(i - 2));
        }
        return sequence;
    }
}
