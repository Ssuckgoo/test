package ch11.basicio;

// ============================================================
// [실습예제 11-1] 바이트 배열 입출력과 대문자 변환
// 포인트 : read()는 더 읽을 것이 없으면 -1을 돌려줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   문자를 읽어 대문자로 출력
//   abcd
//   ABCD
//   [97, 98, 99, 100]
//   [65, 66, 67, 68]
// ============================================================
import java.io.*;
import java.util.Arrays;

public class ByteArrayIO {
    public static void main(String args[]) throws IOException {
        int c;
        byte b[] = {'a', 'b', 'c', 'd'};
        ByteArrayInputStream bInput = new ByteArrayInputStream(b);
        ByteArrayOutputStream bOutput = new ByteArrayOutputStream();
        System.out.println("문자를 읽어 대문자로 출력");
        while ((c = bInput.read()) != -1) {
            System.out.print((char)c);
            bOutput.write(Character.toUpperCase((char)c));
        }
        System.out.println();
        System.out.println(bOutput);
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(bOutput.toByteArray()));
    }
}
