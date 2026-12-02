package ch11.basicio;

// ============================================================
// [실습예제 11-6] InputStreamReader + BufferedReader
// 포인트 : readLine()은 파일 끝에서 null을 돌려줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   (소스 파일 내용이 그대로 출력됨)
// ============================================================
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class MyInputStreamReader {
    public static void main(String[] args) {
        String line;
        String fname = "src/ch11/basicio/MyInputStreamReader.java";
        try {
            FileInputStream fis = new FileInputStream(fname);
            InputStreamReader isr = new InputStreamReader(fis);
            System.out.println(isr.getEncoding());
            BufferedReader br = new BufferedReader(isr);
            System.out.println();
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            isr.close();
            fis.close();
        } catch (FileNotFoundException e) {
            System.err.println("다음 파일이 없습니다. : " + fname);
        } catch (IOException e) {
            System.err.println(e);
        }
        System.out.println();
    }
}
