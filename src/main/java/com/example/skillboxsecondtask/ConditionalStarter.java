package com.example.skillboxsecondtask;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;

public class ConditionalStarter {

    @PostConstruct
    public void initStudents() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Егор", "Кузнецов", 23));
        students.add(new Student("Василий", "Чугунов", 25));
        MyController.setStudentList(students);
        System.out.println("Записи студентов были добавлены в список.");
    }

}
