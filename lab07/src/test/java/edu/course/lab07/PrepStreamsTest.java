package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class PrepStreamsTest {

    @Test
    void normalizesNonEmptyStrings() {
        List<String> source = new ArrayList<>(List.of("java", "", "git", "maven", "api"));

        List<String> result = PrepStreams.normalize(source);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
    }

    @Test
    void doesNotModifySourceList() {
        List<String> source = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(source);

        PrepStreams.normalize(source);

        assertEquals(copy, source);
        assertNotSame(copy, source);
    }

    @Test
    void handlesEmptyList() {
        List<String> source = new ArrayList<>();

        List<String> result = PrepStreams.normalize(source);

        assertEquals(List.of(), result);
        assertEquals(List.of(), source);
    }
}