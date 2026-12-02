package ch11.basicio;

// ============================================================
// [실습예제 11-8] 새 파일 생성
// 포인트 : 두 번째 실행부터는 이미 파일이 있어서 첫 줄이 나오지 않아요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   다음 파일을 찾을 수 없습니다. : src/ch11/basicio/newfile.txt
//   다음 파일이 있습니다. : src/ch11/basicio/newfile.txt
// ============================================================
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateFile {
    public static void main(String args[]) {
        String fname = "src/ch11/basicio/newfile.txt";
        File f = new File(fname);
        if (!f.exists()) {
            System.out.println("다음 파일을 찾을 수 없습니다. : " + fname);
        }
        try {
            f.createNewFile();
            if (f.exists()) {
                System.out.println("다음 파일이 있습니다. : " + fname);
            }
            FileWriter fr = new FileWriter(f);
            fr.write("파일 내용이 들어갑니다.");
            fr.close();
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
