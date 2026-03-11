package com.example.net;

import com.example.transform.XmlTransformer;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.Socket;

public class XmlClient {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream in = socket.getInputStream();
             FileOutputStream fos = new FileOutputStream("received_student.xml")) {

            in.transferTo(fos);
            System.out.println("XML received from server");

        } catch (Exception e) {
            e.printStackTrace();
        }

        XmlTransformer transformer = new XmlTransformer();
        transformer.transformToPOJO("received_student.xml");
    }
}

