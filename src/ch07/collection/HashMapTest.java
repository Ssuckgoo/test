package ch07.collection;

// ============================================================
// [실습예제 7-15] HashMap 키-값 저장과 순회
// 포인트 : HashMap은 넣은 순서를 보장하지 않아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   키: [미국, 일본, 중국, 대한민국]
//   값: [워싱턴, 도쿄, 베이징, 서울]
//   미국 : 워싱턴
//   일본 : 도쿄
//   중국 : 베이징
//   대한민국 : 서울
// ============================================================
import java.util.HashMap;
import java.util.Iterator;

public class HashMapTest {
    public static void main(String[] args) {
        HashMap<String, String> hm = new HashMap<String, String>();
        hm.put("대한민국", "서울");
        hm.put("영국", "런던");
        hm.put("미국", "워싱턴");
        hm.put("중국", "베이징");
        hm.put("일본", "도쿄");
        hm.remove("영국");
        System.out.println("키: " + hm.keySet());
        System.out.println("값: " + hm.values());
        Iterator<String> keys = hm.keySet().iterator();
        while (keys.hasNext()) {
            String key = keys.next();
            String value = hm.get(key);
            System.out.println(key + " : " + value);
        }
    }
}
