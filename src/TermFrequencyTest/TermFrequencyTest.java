package TermFrequencyTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

class TermFrequency{

    Map<String, Integer> freq;
    Set<String> stopSet;

    public TermFrequency(InputStream inputStream, String[] stopWords) {

        freq = new HashMap<>();
        stopSet = new HashSet<>(Arrays.asList(stopWords));

        Scanner sc = new Scanner(inputStream);

        while (sc.hasNext()) {
            String word = sc.next()
                    .toLowerCase()
                    .replaceAll("[.,]", "");

            if (word.isEmpty()) continue;
            if (stopSet.contains(word)) continue;

            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
    }

    public int countTotal() {
        return freq.values().stream().mapToInt(Integer::intValue).sum();
    }

    public int countDistinct() {
        return freq.size();
    }

    public List<String> mostOften(int k) {
        return freq.entrySet()
                .stream()
                .sorted(
                        Comparator
                                .<Map.Entry<String, Integer>>comparingInt(Map.Entry::getValue)
                                .reversed()
                                .thenComparing(Map.Entry::getKey)
                )
                .limit(k)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}

public class TermFrequencyTest {
    public static void main(String[] args) throws FileNotFoundException {
        String[] stop = new String[] { "во", "и", "се", "за", "ќе", "да", "од",
                "ги", "е", "со", "не", "тоа", "кои", "до", "го", "или", "дека",
                "што", "на", "а", "но", "кој", "ја" };
        TermFrequency tf = new TermFrequency(System.in, stop);
        System.out.println(tf.countTotal());
        System.out.println(tf.countDistinct());
        System.out.println(tf.mostOften(10));
    }
}
// vasiot kod ovde
