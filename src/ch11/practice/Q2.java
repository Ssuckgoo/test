package ch11.practice;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// 문제.
// 줄 번호 붙여 읽기
// 1번에서 만든 memo.txt를 BufferedReader로 읽어 "1: 첫째 줄"처럼 줄 번호를 붙여 출력하세요. (1번을 먼저 실행해야 합니다)
public class Q2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("memo.txt"));
        String line;
        int no = 1;
        while ((line = br.readLine()) != null) {
            System.out.println(no++ + ": " + line);
        }
        br.close();
    }
}
