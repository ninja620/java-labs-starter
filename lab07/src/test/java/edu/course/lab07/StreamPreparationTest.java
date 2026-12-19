package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StreamPreparationTest {
    @Test
    void preparesWordsAndKeepsInput() {
        List<String> input = new ArrayList<>(
                List.of("java", "", "git", "maven", "api"));
        List<String> before = new ArrayList<>(input);

        List<String> result = StreamPreparation.prepareWords(input);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(before, input);
    }
}

