package ch11.basicio;

// ============================================================
// [실습예제 11-7] 다양한 File 메소드
// 포인트 : File은 내용이 아니라 경로와 파일 정보를 다뤄요
// 참고 : 수정일과 파일크기는 환경마다 달라요
//
// 실행 결과 (JDK 21에서 실제로 실행)
//   파일 FileInfo.java 정보:
//
//       패스: src/ch11/basicio/FileInfo.java
//       절대패스: C:/(프로젝트 폴더)/src/ch11/basicio/FileInfo.java
//       부모: src/ch11/basicio
//       쓰기여부: true
//       읽기여부: true
//       폴더여부: false
//       수정일: Tue Dec 01 22:49:24 KST 2026
//       파일크기: 1564
// ============================================================
import java.io.*;
import java.util.Date;

class FileInfo {
    public static void main(String args[]) {
        String fname = "src/ch11/basicio/FileInfo.java";
        File f = new File(fname);
        System.out.println("파일 " + f.getName() + " 정보:");
        System.out.println();
        System.out.println("\t패스: " + f.getPath());
        System.out.println("\t절대패스: " + f.getAbsolutePath());
        System.out.println("\t부모: " + f.getParent());
        System.out.println("\t쓰기여부: " + f.canWrite());
        System.out.println("\t읽기여부: " + f.canRead());
        System.out.println("\t폴더여부: " + f.isDirectory());
        System.out.println("\t수정일: " + new Date(f.lastModified()));
        System.out.println("\t파일크기: " + f.length());
    }
}
