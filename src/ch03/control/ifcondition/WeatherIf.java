package ch03.control.ifcondition;

// ============================================================
// [실습예제 3-13] 조건에 따른 if
// 포인트 : 중괄호가 없으면 바로 다음 한 문장만 if에 속해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   날씨 어떠세요.
// ============================================================
public class WeatherIf {
    public static void main(String[] args) {
        int degree = 30;
        if (30 < degree)
            System.out.println("날씨가 덥습니다.");
        System.out.println("날씨 어떠세요.");
    }
}
