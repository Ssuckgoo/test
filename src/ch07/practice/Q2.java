package ch07.practice;

import java.util.HashSet;
import java.util.Random;

// 문제.
// 로또 번호
// HashSet과 Random을 사용해서 1~45 사이의 중복 없는 숫자 6개를 출력하세요.
public class Q2 {
    public static void main(String[] args) {
        Random rnd = new Random();
        HashSet<Integer> lotto = new HashSet<Integer>();
        while (lotto.size() < 6) {
            lotto.add(rnd.nextInt(45) + 1);
        }
        System.out.println(lotto);
    }
}
