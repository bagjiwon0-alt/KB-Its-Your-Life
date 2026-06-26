package ch13_IO.basic.ch18.sec03.exam02;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

public class ReadExample {
    public static void main(String[] args) {

        byte[] data = new byte[5];
        try (FileInputStream fis = new FileInputStream("study/src/main/java/ch13_IO/basic/ch18/temp/test2.db")){
            while(true){
                int num = fis.read(data);
                if (num == -1) break;
            }
            System.out.println(Arrays.toString(data));

        } catch(IOException e){
            System.out.println("예외발생");
            e.printStackTrace();
        }
    }
}
