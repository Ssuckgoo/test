package ch07.javautil;

// ============================================================
// [실습예제 7-9] Date와 DateFormat
// 포인트 : 현재 시각을 쓰므로 실행할 때마다 결과가 달라져요
// 참고 : 결과는 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   Tue Dec 01 22:49:35 KST 2026
//   1796132975995
//   2026년 12월 1일
//   2026년 12월 1일 오후 10시 49분 35초 KST
//   Sat Mar 03 18:46:40 KST 1973
//   true
//   false
//   -1
// ============================================================
import java.util.Date;
import java.util.Locale;
import java.text.DateFormat;

public class DateTest {
    public static void main(String[] args) {
        Date now = new Date();
        System.out.println(now);
        System.out.println(now.getTime());
        DateFormat df = DateFormat.getDateInstance(DateFormat.LONG, Locale.KOREA);
        System.out.println(df.format(now));
        df = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG, Locale.KOREA);
        System.out.println(df.format(now));
        Date when = new Date(100_000_000_000L);
        System.out.println(when);
        System.out.println(when.before(now));
        System.out.println(when.equals(now));
        System.out.println(when.compareTo(now));
    }
}
