package com.example.transform;

import com.example.model.Student;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;

public class XmlTransformer {

    public void transformToPOJO(String xmlPath) {
        try {
            JAXBContext context = JAXBContext.newInstance(Student.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            Student student = (Student) unmarshaller.unmarshal(new File(xmlPath));

            System.out.println("\nStudent:");
            System.out.println("id=" + student.getId());
            System.out.println("name=" + student.getName());
            System.out.println("subjects=" + student.getSubjects().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void transformToXML(Student student) {
        try {
            JAXBContext context = JAXBContext.newInstance(Student.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            marshaller.marshal(student, System.out);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

