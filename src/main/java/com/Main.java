package main.java.com;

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

        Student student1 = new Student("김하나", 87);
        Student student2 = new Student("이도윤", 92);
        Student student3 = new Student("박서준", 58);

        classroom.addStudent(student1);
        classroom.addStudent(student2);
        classroom.addStudent(student3);

        System.out.println("==전체 학생 출력==");
        System.out.println(classroom.getStudents());

        // id 조회
        System.out.print("학생 id를 입력하세요: ");
        int id = scanner.nextInt();
        Optional<Student> student = classroom.findById(id);

        if (student.isEmpty()) {
            System.out.println("조회된 학생이 없습니다.");
            scanner.close();
            return;
        }

        // 점수 수정
        System.out.print("점수를 입력하세요: ");
        int score = scanner.nextInt();
        student.get().updateScore(score);
        scanner.close();

        // 목록 조회
        System.out.println("==합격자 목록==");
        System.out.println(classroom.getPassedStudents());

        System.out.println("==최고 점수 학생==");
        System.out.println(classroom.findTopStudent());
    }
}