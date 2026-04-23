package ru.university.echo;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;

public class EchoClient {

    private static final String HOST = "localhost"; // позже можно заменить на IP
    private static final int PORT = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PORT);
             BufferedInputStream bis = new BufferedInputStream(socket.getInputStream());
             BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
             InputStreamReader isr = new InputStreamReader(bis, StandardCharsets.UTF_8);
             OutputStreamWriter osw = new OutputStreamWriter(bos, StandardCharsets.UTF_8);
             BufferedReader in = new BufferedReader(isr);
             PrintWriter out = new PrintWriter(osw, true);
             BufferedReader stdIn = new BufferedReader(
                     new InputStreamReader(System.in, StandardCharsets.UTF_8))) {

            System.out.println("Подключено к серверу " + HOST + ":" + PORT);
            System.out.println("Вводите строки (Ctrl+D/Ctrl+C для выхода):");

            String userInput;
            while ((userInput = stdIn.readLine()) != null) {
                out.println(userInput);
                String response = in.readLine();
                if (response == null) {
                    System.out.println("Соединение закрыто сервером.");
                    break;
                }
                System.out.println("Ответ сервера: " + response);
            }

        } catch (UnknownHostException e) {
            System.err.println("Неизвестный хост: " + HOST);
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
