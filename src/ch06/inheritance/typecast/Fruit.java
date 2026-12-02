package ch06.inheritance.typecast;

// ============================================================
// [실습예제 6-17] 상속 계층과 instanceof 결과
// 포인트 : 선언 타입이 아니라 실제 객체의 타입을 검사해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   true
//   false
//   false
//   true
//   true
//   false
//   false
//   true
//   true
// ============================================================
public class Fruit {
    public static void main(String[] args) {
        Fruit f = new Fruit();
        System.out.println(f instanceof Fruit);
        System.out.println(f instanceof Apple);
        System.out.println(f instanceof Grape);
        Fruit a = new Apple();
        System.out.println(a instanceof Fruit);
        System.out.println(a instanceof Apple);
        System.out.println(a instanceof Pear);
        System.out.println(a instanceof Grape);
        Apple b = new Apple();
        System.out.println(b instanceof Fruit);
        System.out.println(b instanceof Apple);
        // System.out.println(b instanceof Grape); // 형제 타입: 컴파일 불가
    }
}

class Apple extends Fruit {}

class Pear extends Fruit {}

class Grape extends Fruit {}
