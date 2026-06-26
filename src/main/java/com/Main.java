package main.java.com;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        // 학생 등록
        Classroom classroom = new Classroom();

        classroom.addStudent(new Student("김하나", 87));
        classroom.addStudent(new Student("이도윤", 92));
        classroom.addStudent(new Student("박서준", 58));
        classroom.addStudent(new Student("정다은", 75));

        System.out.println("==전체 학생 출력==");
        System.out.println(classroom.getStudents());

        // id 조회
        System.out.print("학생 id를 입력하세요: ");
        int id = scanner.nextInt();
        Optional<Student> student = classroom.findById(id);

        if (student.isEmpty()) {
            System.out.println("조회된 학생이 없습니다.");
            return;
        }

        // 점수 수정
        System.out.print("점수를 입력하세요: ");
        int score = scanner.nextInt();
        student.get().updateScore(score);

        // 이름 검색
        scanner.nextLine();
        System.out.print("검색어를 입력하세요: ");
        String word = scanner.nextLine();

        List<Student> students = classroom.searchByName(word);
        if (students.isEmpty()) {
            System.out.println("조회된 학생이 없습니다.");
            return;
        }
        System.out.println(students);
        scanner.close();

        // 목록 조회
        System.out.println("==합격자 목록==");
        System.out.println(classroom.getPassedStudents());

        System.out.println("==최고 점수 학생==");
        System.out.println(classroom.findTopStudent());
    }
}