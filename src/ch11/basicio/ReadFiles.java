package ch11.basicio;

// ============================================================
// [실습예제 11-2] 파일 내용을 읽어 콘솔에 출력
// 포인트 : 1바이트씩 읽어서 한글이 깨져 보여요. 문자 스트림이 필요한 이유예요
// 참고 : 경로가 src/로 시작하므로 자바 폴더를 프로젝트로 열고 실행해야 해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   (소스 파일 내용이 그대로 출력됨)
// ============================================================
import java.io.*;

public class ReadFiles {
    public static void main(String[] args) {
        int data;
        String fname = "src/ch11/basicio/ReadFiles.java";
        try {
            FileInputStream fis = new FileInputStream(fname);
            while ((data = fis.read()) != -1) {
                char c = (char)data;
                System.out.print(c);
            }
        } catch (FileNotFoundException e) {
            System.err.println("다음 파일이 없습니다. : " + fname);
        } catch (IOException e) {
            System.err.println(e);
        }
        System.out.println();
    }
}
