package com.example.model;

import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "student")
@XmlAccessorType(XmlAccessType.FIELD)
public class Student {

    private int id;
    private String name;

    @XmlElementWrapper(name = "subjects")
    @XmlElement(name = "subject")
    private List<String> subjects;

    public Student() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<String> getSubjects() { return subjects; }
    public void setSubjects(List<String> subjects) { this.subjects = subjects; }
}

