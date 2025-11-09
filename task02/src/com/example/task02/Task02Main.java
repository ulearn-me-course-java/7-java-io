package com.example.task02;

import java.io.IOException;

public class Task02Main {
    public static void main(String[] args) throws IOException {
        // чтобы протестировать свое решение, вам нужно:
        // - направить файл input.test в стандартный ввод программы (в настройках запуска программы в IDE или в консоли)
        // - направить стандартный вывод программы в файл output.test
        // - запустить программу
        // - и сравнить получившийся файл output.test с expected.test

        int currentByte;
        boolean lastWasCR = false;

        while((currentByte = System.in.read()) != -1){
            if(lastWasCR){
                if(currentByte == 10){
                    System.out.write(10);
                    lastWasCR = false;
                }
                else if (currentByte != 13){
                    System.out.write(13);
                    System.out.write(currentByte);
                    lastWasCR = false;
                }
                else {
                    System.out.write(13);
                }

            }
            else {
                if(currentByte == 13){
                    lastWasCR = true;
                }
                else {
                    System.out.write(currentByte);
                }
            }
        }
        if (lastWasCR) System.out.write(13);
        System.out.flush();
    }
}
