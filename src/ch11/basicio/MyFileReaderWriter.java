package ch11.basicio;

// ============================================================
// [실습예제 11-5] FileReader / FileWriter
// 포인트 : 문자 단위로 읽어요. 다 쓴 스트림은 close()로 닫아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   (소스 파일 내용이 그대로 출력됨)
//   위 파일이 생성되었습니다. : src/ch11/basicio/MyFileReaderWriter.back
// ============================================================
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

public class MyFileReaderWriter {
    public static void main(String[] args) {
        int data;
        String inFname = "src/ch11/basicio/MyFileReaderWriter.java";
        String outFname = "src/ch11/basicio/MyFileReaderWriter.back";
        try {
            FileReader fr = new FileReader(inFname);
            FileWriter fw = new FileWriter(outFname);
            while ((data = fr.read()) != -1) {
                System.out.print((char)data);
                fw.write(data);
            }
            fr.close();
            fw.close();
            System.out.println();
            System.out.println("위 파일이 생성되었습니다. : " + outFname);
        } catch (FileNotFoundException e) {
            System.err.println("다음 파일이 없습니다. : " + inFname);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
