package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class ObservationAnalyticsTest {

    private final List<Observation> observations = List.of(
            new Observation(3, Observation.Status.NEW,       "sensor-A", 5),
            new Observation(1, Observation.Status.PROCESSED, "sensor-B", 2),
            new Observation(2, Observation.Status.NEW,       "sensor-A", 2),
            new Observation(4, Observation.Status.REJECTED,  "sensor-C", 8)
    );

    @Test
    void countsByStatus() {
        Map<Observation.Status, Integer> m = ObservationAnalytics.countByStatus(observations);
        assertEquals(2, m.get(Observation.Status.NEW));
        assertEquals(1, m.get(Observation.Status.PROCESSED));
        assertEquals(1, m.get(Observation.Status.REJECTED));
    }

    @Test
    void uniqueSourcesKeepsInsertionOrder() {
        Set<String> sources = ObservationAnalytics.uniqueSources(observations);
        assertEquals(List.of("sensor-A", "sensor-B", "sensor-C"), List.copyOf(sources));
    }

    @Test
    void sortsByFeatureCountThenIdAndLeavesOriginal() {
        List<Observation> original = List.copyOf(observations);
        List<Observation> sorted = ObservationAnalytics.sortedByFeatureCountThenId(observations);

        assertEquals(List.of(1, 2, 3, 4),
                sorted.stream().map(Observation::getId).toList());
        assertEquals(original, observations); // исходный не изменён
    }
}