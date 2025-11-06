package com.test.students.db;

import com.test.students.entity.Student;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DB {

    @Getter
    public static List<Student> studentList = new ArrayList<>();

    static {
        studentList.add(new Student(1, "Serik Serikov", "KZ", "Astana", 2.0, 20));
        studentList.add(new Student(2, "Berik Berikov", "KZ", "Almaty", 3.0, 21));
        studentList.add(new Student(3, "Merik Merikov", "KZ", "Shymkent", 4.0, 22));
        studentList.add(new Student(4, "Jerik Jerikov", "KZ", "Taraz", 5.0, 23));
    }

    private static int id = 5;

    public static void addStudent(Student student) {
        student.setId(id);
        id++;
        studentList.add(student);
    }


}
