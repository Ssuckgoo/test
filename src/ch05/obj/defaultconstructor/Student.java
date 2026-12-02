package ch05.obj.defaultconstructor;

// ============================================================
// [실습예제 5-7] 기본 생성자와 인자 생성자
// 포인트 : 생성자를 하나라도 만들면 기본 생성자는 자동으로 안 생겨요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   학생이름: 이승엽
//   학생이름: 김다현
// ============================================================
public class Student {
    public String name;

    public Student() { }

    public Student(String name) {
        this.name = name;
    }

    public void print() {
        System.out.println("학생이름: " + this.name);
    }

    public static void main(String[] args) {
        Student lee = new Student("이승엽");
        lee.print();
        Student kim = new Student();
        kim.name = "김다현";
        kim.print();
    }
}
