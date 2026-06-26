package main.java.com;

public class Student {
    private static int nextId = 1;
    private final int id;
    private final String name;
    private int score;

    public Student(String name, int score) {
        this.id = nextId++;
        this.name = name;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void updateScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("점수는 0이상 100이하로 설정해야 합니다.");
        }

        this.score = score;
    }

    public String getPassStatus() {
        if (score >= 70) {
            return PassStatus.PASSED.getLabel();
        } else {
            return PassStatus.FAILED.getLabel();
        }
    }

    @Override
    public String toString() {
        return id + " " + name + " " + score + "점";
    }
}
