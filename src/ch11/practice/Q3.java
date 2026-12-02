package ch11.practice;

import java.io.FileWriter;
import java.io.IOException;

// 문제.
// 이어 쓰기
// memo.txt의 끝에 "넷째 줄"을 추가하세요. 기존 내용이 지워지면 안 됩니다.
public class Q3 {
    public static void main(String[] args) throws IOException {
        // 두 번째 인자 true : 이어 쓰기
        FileWriter fw = new FileWriter("memo.txt", true);
        fw.write("넷째 줄\n");
        fw.close();
        System.out.println("추가했어요");
    }
}
