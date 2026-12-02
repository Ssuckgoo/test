package ch11.practice;

import java.io.FileWriter;
import java.io.IOException;

// 문제.
// 파일 쓰기
// FileWriter로 memo.txt에 "첫째 줄", "둘째 줄", "셋째 줄"을 한 줄씩 저장하세요.
public class Q1 {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("memo.txt");
        fw.write("첫째 줄\n");
        fw.write("둘째 줄\n");
        fw.write("셋째 줄\n");
        fw.close();
        System.out.println("저장했어요");
    }
}
