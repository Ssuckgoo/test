package ch05.obj.constructor;

// ============================================================
// [실습예제 5-6] 생성자를 이용한 초기화
// 포인트 : 생성자는 클래스와 이름이 같고 반환형이 없어요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   학생이름: 김길동
// ============================================================
public class Student {
    public String name;

    public Student(String name) {
        this.name = name;
    }

    public void print() {
        System.out.println("학생이름: " + this.name);
    }

    public static void main(String[] args) {
        Student i = new Student("김길동");
        i.print();
    }
}
