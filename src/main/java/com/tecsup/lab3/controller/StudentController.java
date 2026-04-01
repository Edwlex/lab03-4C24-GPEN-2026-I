package com.tecsup.lab3.controller;

import com.tecsup.lab3.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentController {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Estudiante agregado: " + student.getName());
    }

    public List<Student> getStudents() {
        return students;
    }
}