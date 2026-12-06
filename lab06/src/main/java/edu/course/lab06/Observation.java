package edu.course.lab06;

import java.util.Objects;

public final class Observation {
    public enum Status { NEW, PROCESSED, REJECTED }

    private final int id;
    private final Status status;
    private final String source;
    private final int featureCount;

    public Observation(int id, Status status, String source, int featureCount) {
        this.id = id;
        this.status = Objects.requireNonNull(status);
        this.source = Objects.requireNonNull(source);
        this.featureCount = featureCount;
    }

    public int getId() { return id; }
    public Status getStatus() { return status; }
    public String getSource() { return source; }
    public int getFeatureCount() { return featureCount; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Observation other)) return false;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}