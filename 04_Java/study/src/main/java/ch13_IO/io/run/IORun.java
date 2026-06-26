package ch13_IO.io.run;

import ch13_IO.io.service.IOService;
import ch13_IO.io.service.IOService2;

public class IORun {

    public static void main(String[] args) {
        IOService service = new IOService();
        IOService2 service2 = new IOService2();

        System.out.println(System.getProperty("user.dir"));
        // JVM이 현재 작업중인 폴더 경로 얻어옴
        // -> 상대경로의 기준 위치가 어디인지 확인함
        // C:\workspace\workspace\04_Java

//        service.byteOutPut();
        //service.charOutput();
        //service.byteInput();
        //service.charInput();
        service2.byteOutPut();
        service2.charOutput();
    }
}
