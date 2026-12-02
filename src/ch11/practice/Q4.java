package ch11.practice;

import java.io.File;

// 심화.
// 파일 정보
// 현재 폴더에 있는 파일과 폴더를 구분해서 출력하고, 파일이면 크기도 함께 출력하세요. (힌트 : File의 listFiles())
public class Q4 {
    public static void main(String[] args) {
        File dir = new File(".");
        for (File f : dir.listFiles()) {
            if (f.isDirectory()) {
                System.out.println("[폴더] " + f.getName());
            } else {
                System.out.println("[파일] " + f.getName() + " (" + f.length() + "바이트)");
            }
        }
    }
}
