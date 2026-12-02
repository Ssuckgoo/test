package ch07.practice;

import java.util.HashMap;
import java.util.StringTokenizer;

// 문제.
// 단어 세기
// "apple banana apple cherry banana apple"에서 단어별 개수를 HashMap으로 세어 출력하세요.
public class Q3 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<String, Integer>();
        StringTokenizer st = new StringTokenizer("apple banana apple cherry banana apple");
        while (st.hasMoreTokens()) {
            String word = st.nextToken();
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }
}
