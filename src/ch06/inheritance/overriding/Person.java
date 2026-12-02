package ch06.inheritance.overriding;

// ============================================================
// [실습예제 6-18] 오버라이딩을 위한 상위 클래스
// 포인트 : printInfo()가 재정의의 기준이 돼요
// ============================================================
public class Person {
    public String name;
    public long number;

    public Person(String name, long number) {
        super();
        this.name = name;
        this.number = number;
    }

    public void printInfo() {
        System.out.println("이름 : " + name + ", 주민번호 : " + number);
    }
}
