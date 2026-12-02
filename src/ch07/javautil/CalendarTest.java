package ch07.javautil;

// ============================================================
// [실습예제 7-10] Calendar 사용
// 포인트 : MONTH는 0부터 시작하므로 +1이 필요해요
// 참고 : 결과는 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Tue Dec 01 22:49:36 KST 2026
//   2026년 12월 1일
//   22시 49분 36초
// ============================================================
import java.util.Calendar;

public class CalendarTest {
    public static void main(String[] args) {
        Calendar now = Calendar.getInstance();
        System.out.println(now.getTime());
        int year = now.get(Calendar.YEAR);
        int month = now.get(Calendar.MONTH) + 1;
        int date = now.get(Calendar.DAY_OF_MONTH);
        int hour = now.get(Calendar.HOUR_OF_DAY);
        int minute = now.get(Calendar.MINUTE);
        int second = now.get(Calendar.SECOND);
        System.out.println(year + "년 " + month + "월 " + date + "일");
        System.out.println(hour + "시 " + minute + "분 " + second + "초");
    }
}
