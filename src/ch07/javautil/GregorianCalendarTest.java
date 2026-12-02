package ch07.javautil;

// ============================================================
// [실습예제 7-11] GregorianCalendar 사용
// 포인트 : 시간대를 직접 지정할 수 있어요
// 참고 : 결과는 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   2026년 12월 1일
//   22시 49분 36초
// ============================================================
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class GregorianCalendarTest {
    public static void main(String[] args) {
        GregorianCalendar now = new GregorianCalendar();
        now.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));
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
