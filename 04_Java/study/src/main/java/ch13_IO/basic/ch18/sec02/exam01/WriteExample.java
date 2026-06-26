package ch13_IO.basic.ch18.sec02.exam01;

import java.io.*;

public class WriteExample {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        byte c = 30;

        FileOutputStream fos = null;
        try{
            fos = new FileOutputStream("study/src/main/java/ch13_IO/basic/ch18/temp/test1.db");
            fos.write(a);
            fos.write(b);
            fos.write(c);
            System.out.println("출력완료");

        } catch(IOException e){
            System.out.println("예외발생");
            e.printStackTrace();

        } finally {
            try{
                if (fos != null){
                    fos.close();
                }
            } catch(IOException e){
                System.out.println("예외발생");
                e.printStackTrace();
            }


        }

    }
}
