package com.example.task03;

import java.io.*;
import java.nio.charset.Charset;

public class Task03Main {
    public static void main(String[] args) throws IOException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        System.out.println(readAsString(new FileInputStream("task03/src/com/example/task03/input.test"), Charset.forName("KOI8-R")));
        System.out.println(readAsString(new ByteArrayInputStream(new byte[]{48, 49, 50, 51}),
                Charset.forName("ASCII")));
    }

    public static String readAsString(InputStream inputStream, Charset charset) throws IOException {
        // your implementation here
/*        byte[] bt = inputStream.readAllBytes();
        return new String(bt,charset);*/

        if (inputStream == null)
            throw new IllegalArgumentException("Передача пустого аргумента");

        InputStreamReader reader = new InputStreamReader(inputStream,charset);
        BufferedReader bufferedReader = new BufferedReader(reader);
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = bufferedReader.readLine()) != null){
            sb.append(line).append("\n");
        }
        return sb.toString().trim();
    }
}
