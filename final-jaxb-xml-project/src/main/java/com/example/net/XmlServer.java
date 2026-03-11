package com.example.net;

import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class XmlServer {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(8080)) {
            System.out.println("Server started...");
            Socket socket = server.accept();
            System.out.println("Client connected");

            try (OutputStream out = socket.getOutputStream();
                 FileInputStream fis = new FileInputStream("src/main/resources/student.xml")) {

                fis.transferTo(out);
                System.out.println("XML sent");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}