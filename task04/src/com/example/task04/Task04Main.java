package com.example.task04;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Task04Main {
    public static void main(String[] args) throws IOException {
        // чтобы протестировать свое решение, вам нужно:
        // - направить файл input.test в стандартный ввод программы (в настройках запуска программы в IDE или в консоли)
        // - запустить программу
        // - проверить, что получилось 351.731900

        //System.out.println("0.0");

        //InputStream inputStream = Files.newInputStream(Paths.get("task04/src/com/example/task04/input.test"));
        //Sum(inputStream);
        Sum(System.in);
    }

    public static void Sum(InputStream in) {
        Scanner scanner = new Scanner(new InputStreamReader(in)).useLocale(Locale.US);
        double sum = 0.0d;

        while (scanner.hasNext()){
            if(scanner.hasNextDouble()){
                sum += scanner.nextDouble();
            }
            else {
                scanner.next();
            }
        }

        System.out.printf(Locale.US,"%6f", sum);
    }
}
