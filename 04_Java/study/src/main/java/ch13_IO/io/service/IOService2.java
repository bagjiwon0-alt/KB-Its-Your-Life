package ch13_IO.io.service;

import java.io.*;

public class IOService2 {
    // try-with-resources
    // -> try() 안에서 생성한 스트림 객체는 try 종료시 자동으로 close() 수행

    // 실행순서
    // try 실행 -> catch (예외발생 시에만) -> 자동 close() -> finally(있으면) 실행

    // 바이트 기반 파일 출력(바이너리)
    public void byteOutPut(){
        try(FileOutputStream fos
                    = new FileOutputStream("study/src/main/java/ch13_IO/io/byte/byteTest.txt", true)){

            String content = "Hello 1234 !@$##$@ㅃ";

            for ( int i = 0; i < content.length(); i++) {
                fos.write(content.charAt(i));
            }
            System.out.println("출력완료");

        } catch(IOException e){

            System.out.println("예외발생");
            e.printStackTrace();
        }
    }

    // 문자 기반 파일 출력
    public void charOutput(){

        try (FileWriter fw =new FileWriter("study/src/main/java/ch13_IO/io/char/charTest.txt")){

            String content = "곧 조 발표합니다 ^-^";

            fw.write(content);
            // 버퍼에 남아있는 내용을 강제로 출력
            // flush는 선택사항
            // close()시 자동으로 flush() 수행 됨
            fw.flush();

            System.out.println("출력완료");
        } catch(IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("작업완료");
        }
    }

    // 바이트기반 파일 입력
    public void byteInput(){
        // 파일 -> 프로그램으로 읽어오는 바이트 기반 스트림

        try(FileInputStream fis = new FileInputStream("study/src/main/java/ch13_IO/io/byte/byteTest.txt")){
            while (true){
                int data = fis.read();  // 다음 1byte를 읽어오는데 정수형임
                if (data == -1) break;  // 다음 내용이 없으면 -1 반환
                System.out.println((char)data);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 문자 기반 파일 입력
    public void charInput(){

        try(FileReader fr = new FileReader("study/src/main/java/ch13_IO/io/char/charTest.txt")){

            while (true){
                int data = fr.read();  // 다음 1byte를 읽어오는데 정수형임
                if (data == -1) break;  // 다음 내용이 없으면 -1 반환
                System.out.print((char)data);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
