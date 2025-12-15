package com.example.task02;

import java.io.*;

public class Task02Main {
    public static void main(String[] args) throws IOException {
        // чтобы протестировать свое решение, вам нужно:
        // - направить файл input.test в стандартный ввод программы (в настройках запуска программы в IDE или в консоли)
        // - направить стандартный вывод программы в файл output.test
        // - запустить программу
        // - и сравнить получившийся файл output.test с expected.test

        try {
            System.setIn(new FileInputStream("input.test"));
            System.setOut(new PrintStream(new FileOutputStream("output.test")));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        int cur = System.in.read();
        int next;

        while (cur > -1) {
            next = System.in.read();
            if (cur != 13 || next != 10) {
                System.out.write(cur);
            }
            cur = next;
        }
        System.out.flush();
    }
}
