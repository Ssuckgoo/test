package ch05.obj.constructor;

// ============================================================
// [실습예제 5-10] 클래스 설계 종합 예
// 포인트 : 필드·생성자·메소드·getter/setter를 모두 사용해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   자동차: 벤츠
//   최고 속도: 300
//   현재 속도: 40
// ============================================================
public class Car {
    private int maxSpeed;
    public String brandName;
    public int speed;

    public Car(String brandName) {
        this.brandName = brandName;
    }

    public Car(String brandName, int maxSpeed) {
        this(brandName);
        this.maxSpeed = maxSpeed;
    }

    public int speedUp() {
        return speed += 30;
    }

    public int speedDown() {
        return speed -= 20;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public static void main(String[] args) {
        Car mycar = new Car("벤츠", 300);
        mycar.speedUp();
        mycar.speedUp();
        System.out.println("자동차: " + mycar.brandName);
        System.out.println("최고 속도: " + mycar.getMaxSpeed());
        System.out.println("현재 속도: " + mycar.speedDown());
    }
}
