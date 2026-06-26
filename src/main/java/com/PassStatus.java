package main.java.com;

public enum PassStatus {
    PASSED("합격"),
    FAILED("불합격");

    private final String label;

    PassStatus(String displayValue) {
        this.label = displayValue;
    }

    public String getLabel() {
        return label;
    }
}
