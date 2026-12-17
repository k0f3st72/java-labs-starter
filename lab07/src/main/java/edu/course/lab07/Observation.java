package edu.course.lab07;

import java.util.Objects;

public final class Observation {

    private final String source;
    private final String label;
    private final ObservationStatus status;
    private final int featureCount;

    public Observation(String source, String label, ObservationStatus status, int featureCount) {
        this.source = Objects.requireNonNull(source, "source");
        this.label = Objects.requireNonNull(label, "label");
        this.status = Objects.requireNonNull(status, "status");
        this.featureCount = featureCount;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public ObservationStatus getStatus() {
        return status;
    }

    public int getFeatureCount() {
        return featureCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Observation other)) {
            return false;
        }
        return featureCount == other.featureCount
                && source.equals(other.source)
                && label.equals(other.label)
                && status == other.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, label, status, featureCount);
    }

    @Override
    public String toString() {
        return "Observation{" +
                "source='" + source + '\'' +
                ", label='" + label + '\'' +
                ", status=" + status +
                ", featureCount=" + featureCount +
                '}';
    }
}