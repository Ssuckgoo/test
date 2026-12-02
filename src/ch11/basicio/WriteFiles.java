package ch11.basicio;

// ============================================================
// [실습예제 11-3] 파일 복사
// 포인트 : 바이트를 그대로 옮기므로 한글이 있어도 복사본은 멀쩡해요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   src/ch11/basicio/WriteFiles.back : 파일이 생성되었습니다.
// ============================================================
import java.io.*;

public class WriteFiles {
    public static void main(String[] args) {
        int data;
        FileInputStream fis;
        FileOutputStream fos;
        String inFname = "src/ch11/basicio/WriteFiles.java";
        String outFname = "src/ch11/basicio/WriteFiles.back";
        try {
            fis = new FileInputStream(inFname);
            fos = new FileOutputStream(outFname);
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
            System.out.println(outFname + " : 파일이 생성되었습니다.");
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
