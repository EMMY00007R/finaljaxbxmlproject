package com.example.net;

import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple XML server that sends student.xml to client
 */
public class XmlServer {

    public static void main(String[] args) {
        int port = 8080;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port " + port);
            Socket socket = serverSocket.accept();
            System.out.println("Client connected");

            try (OutputStream out = socket.getOutputStream();
                 FileInputStream fis = new FileInputStream("src/main/resources/student.xml")) {

                fis.transferTo(out);
                System.out.println("XML sent successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

