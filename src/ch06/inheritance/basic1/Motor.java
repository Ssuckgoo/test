package ch06.inheritance.basic1;

// ============================================================
// [실습예제 6-2] Vehicle을 상속한 Motor
// 포인트 : 상속받은 필드를 내 것처럼 사용해요
// 참고 : 슬라이드에는 좌석이 다음 줄에 있지만, 코드대로면 첫 줄에 이어서 출력돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   name : 자동차, 최대속도 : 160.0 km, 좌석 : 5 명
//   배기량 : 1500 cc
// ============================================================
public class Motor extends Vehicle {
    public String name = "자동차";
    public int displacement;

    public void printInfo() {
        System.out.print("name : " + name);
        System.out.print(", 최대속도 : " + maxSpeed + " km");
        System.out.println(", 좌석 : " + seater + " 명");
        System.out.println("배기량 : " + displacement + " cc");
    }

    public static void main(String[] args) {
        Motor myCar = new Motor();
        myCar.maxSpeed = 160;
        myCar.seater = 5;
        myCar.displacement = 1500;
        myCar.printInfo();
    }
}
