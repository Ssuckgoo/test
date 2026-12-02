package ch03.control.switchcondition;

// ============================================================
// [실습예제 3-19] 문자열을 사용하는 switch
// 포인트 : Java 7부터 String도 switch에 쓸 수 있어요
// 입력 예 : 한국
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   나라 이름을 입력: 한국
//   한국은(는) 아시아입니다.
// ============================================================
import java.util.Scanner;

public class StringSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("나라 이름을 입력: ");
        String nation = input.next();
        switch (nation) {
            case "한국": case "일본": case "중국":
                System.out.printf("%s은(는) 아시아입니다.%n", nation);
                break;
            case "프랑스": case "독일": case "영국": case "이탈리아":
                System.out.printf("%s은(는) 유럽입니다.%n", nation);
                break;
            case "미국": case "캐나다":
                System.out.printf("%s은(는) 북아메리카입니다.%n", nation);
                break;
            default:
                System.out.println("다른 이름을 잘못 입력하셨습니다.");
        }
    }
}
