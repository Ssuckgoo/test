package ch03.control.ifcondition;

// ============================================================
// [실습예제 3-14] if-else
// 포인트 : 둘 중 정확히 한 경로만 실행돼요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   합격입니다.
// ============================================================
public class ScoreIfelse {
    public static void main(String[] args) {
        int score = 65;
        if (60 <= score)
            System.out.println("합격입니다.");
        else
            System.out.println("불합격입니다.");
    }
}
