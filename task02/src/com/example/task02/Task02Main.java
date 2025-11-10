package com.example.task02;

import java.io.IOException;

public class Task02Main {
    public static void main(String[] args) throws IOException {
        int prevByte = -1;
        int currentByte;

        while ((currentByte = System.in.read()) != -1) {
            if (prevByte == 13 && currentByte == 10) {
                System.out.write(10);
                prevByte = -1;
            } else {
                if (prevByte != -1) {
                    System.out.write(prevByte);
                }
                prevByte = currentByte;
            }
        }
        if (prevByte != -1) {
            System.out.write(prevByte);
        }
        System.out.flush();
    }
}
