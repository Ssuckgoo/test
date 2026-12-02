package ch11.basicio;

// ============================================================
// [실습예제 11-4] 버퍼링을 사용한 파일 입출력
// 포인트 : 버퍼는 장치에 접근하는 횟수를 줄여줘요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   src/ch11/basicio/test.buff : 파일이 생성되었습니다.
//   [65, 66, 67, 68, 69, 0, 0, 0, 0, 0]
// ============================================================
import java.io.*;
import java.util.Arrays;

public class BufferedStream {
    public static void main(String[] args) {
        FileOutputStream fos;
        BufferedInputStream bis;
        BufferedOutputStream bos;
        String fname = "src/ch11/basicio/test.buff";
        try {
            fos = new FileOutputStream(fname);
            bos = new BufferedOutputStream(fos);
            byte data[] = {'A', 'B', 'C', 'D', 'E'};
            bos.write(data, 0, 5);
            bos.close();
            fos.close();
            System.out.println(fname + " : 파일이 생성되었습니다.");
            bis = new BufferedInputStream(new FileInputStream(fname));
            data = new byte[10];
            bis.read(data, 0, 10);
            bis.close();
            System.out.println(Arrays.toString(data));
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
