package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public final class StreamPreparation {
    private StreamPreparation() {
    }

    public static List<String> prepareWords(List<String> words) {
        Comparator<String> byLengthThenText =
                Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.naturalOrder());

        return words.stream()
                .filter(word -> !word.isEmpty())
                .map(word -> word.toUpperCase(Locale.ROOT))
                .sorted(byLengthThenText)
                .toList();
    }
}

