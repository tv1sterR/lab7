package ru.university.echo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class NetworkScanner {

    public static void main(String[] args) {
        String baseIp = "ip";
        int port = 12345;

        System.out.println("Сканируем сеть на наличие эхо-серверов...");

        for (int i = 1; i <= 254; i++) {
            String ip = baseIp + i;

            try (Socket socket = new Socket()) {

                // Пытаемся подключиться с таймаутом 300–500 мс
                socket.connect(new InetSocketAddress(ip, port), 300);

                System.out.println("✓ Найден эхо-сервер на " + ip);

                // Создаём потоки
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8)
                );

                // Тестируем сервер
                out.println("ping");
                String response = in.readLine();

                System.out.println("  Ответ: " + response);

            } catch (IOException ignored) {
                // Нет сервера — это нормально, ничего не выводим
            }
        }

        System.out.println("Сканирование завершено.");
    }
}
