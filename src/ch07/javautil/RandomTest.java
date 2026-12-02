package ch07.javautil;

// ============================================================
// [실습예제 7-7] Random으로 난수 생성
// 포인트 : seed가 같으면 항상 같은 난수열이 나와요. 첫 줄만 매번 달라져요
// 참고 : 첫 줄은 실행할 때마다 달라져요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   1527269478 1071294596 -240832436 -1286297010 -2074209046 1470497324
//   39 36 36 20 42 6
//   0.7530387565603108 0.25702332847952236 0.6136637739982815 0.41839227389453604 0.9609150691210527 0.9397403445418275
// ============================================================
import java.util.Random;

public class RandomTest {
    public static void main(String[] args) {
        Random rnd1 = new Random();
        Random rnd2 = new Random(45);
        for (int i = 0; i < 6; i++)
            System.out.print(rnd1.nextInt() + " ");
        System.out.println();
        for (int i = 0; i < 6; i++)
            System.out.print(rnd2.nextInt(45) + " ");
        System.out.println();
        for (int i = 0; i < 6; i++)
            System.out.print(rnd2.nextDouble() + " ");
    }
}
