package com.example.task04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.Locale;

public class Task04Main {
    public static void main(String[] args) throws IOException {
        // чтобы протестировать свое решение, вам нужно:
        // - направить файл input.test в стандартный ввод программы (в настройках запуска программы в IDE или в консоли)
        // - запустить программу
        // - проверить, что получилось 351.731900

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        double sum = 0;
        String line;
        while ((line = reader.readLine()) != null){
            String[] tokens = line.split("\\s+"); // разделяем по пробелам, табу, переводам строк
            System.err.println("Читаю строку: '" + line + "'");
            for( String token : tokens){
                if(!token.isEmpty()){
                    try {
                        double number = Double.parseDouble(token);
                        sum += number;
                    }catch (NumberFormatException e){
                    }
                }
            }
        }
        System.out.printf(Locale.ENGLISH,"%.6f%n",sum);
    }
}
