package main.java.com;

public class Student {
    private static long nextId = 1;
    private final Long id;
    private final String name;
    private int score;

    public Student(String name, int score) {
        this.id = nextId++;
        this.name = name;
        this.score = score;
    }

    public Long getId() {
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
        if (score >= 60) {
            return PassStatus.PASSED.getLabel();
        } else {
            return PassStatus.FAILED.getLabel();
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }
}
