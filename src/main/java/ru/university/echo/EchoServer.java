package ru.university.echo;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class EchoServer {

    private static final int PORT = 12345; // порт сервера

    public static void main(String[] args) {
        System.out.println("Сервер запущен на порту " + PORT);

        // try-with-resources для ServerSocket
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Подключился клиент: " + clientSocket.getInetAddress());
                handleClient(clientSocket);
            }

        } catch (IOException e) {
            System.err.println("Ошибка в работе сервера: " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket) {
        // try-with-resources для clientSocket и потоков
        try (clientSocket;
             BufferedInputStream bis = new BufferedInputStream(clientSocket.getInputStream());
             BufferedOutputStream bos = new BufferedOutputStream(clientSocket.getOutputStream());
             InputStreamReader isr = new InputStreamReader(bis, StandardCharsets.UTF_8);
             OutputStreamWriter osw = new OutputStreamWriter(bos, StandardCharsets.UTF_8);
             BufferedReader in = new BufferedReader(isr);
             PrintWriter out = new PrintWriter(osw, true)) {

            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Получено от клиента: " + inputLine);

                // Вариант 7: Эхо с префиксом
                String response = "[ECHO]: " + inputLine;
                out.println(response);
            }

            System.out.println("Клиент отключился: " + clientSocket.getInetAddress());

        } catch (IOException e) {
            System.err.println("Ошибка при обработке клиента: " + e.getMessage());
        }
    }
}
