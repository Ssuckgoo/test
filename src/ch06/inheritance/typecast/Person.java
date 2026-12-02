package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-11] 다형성 예제의 상위 클래스
// 포인트 : 모든 하위 클래스가 name과 number를 물려받아요
// ============================================================
public class Person {
    public String name;
    public long number;

    public Person(String name, long number) {
        super();
        this.name = name;
        this.number = number;
    }
}
