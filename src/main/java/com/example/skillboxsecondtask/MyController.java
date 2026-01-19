package com.example.skillboxsecondtask;

import com.example.skillboxsecondtask.eventlistener.EventHolder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import java.util.*;

@Getter
@Setter
@ShellComponent
public class MyController {

    private final ApplicationEventPublisher eventPublisher;

    private static List<Student> studentList = new ArrayList<>();

    public MyController(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @ShellMethod(key = "add")
    public void addStudent(String firstName, String lastName, int age) {
        Student student = new Student(firstName, lastName, age);
        studentList.add(student);
        eventPublisher.publishEvent(new EventHolder(this, student, false));
    }

    @ShellMethod(key = "delete")
    public void deleteStudent(String id) {
        Optional<Student> student = studentList.stream()
                        .filter(s -> s.getId().equals(id))
                        .findFirst();
        boolean removed = student.map(s -> {
            eventPublisher.publishEvent(new EventHolder(this, s, true));
            return studentList.remove(s);
        }).orElse(false);
        if (!removed) System.out.println("Студент с id <" + id + "> не найден");
    }

    @ShellMethod(key = "list")
    public void printStudentList() {
        if (studentList.isEmpty()) {
            System.out.println("Список студентов пуст");
            return;
        }
        System.out.println("Список студентов:");
        studentList.forEach(System.out::println);
    }

    @EventListener(ApplicationStartedEvent.class)
    @ShellMethod(key = "menu")
    public void showMenu() {
        System.out.println("********************** -Меню команд:- **********************" + "\n" +
                "1) menu - вернуться в меню" + "\n" +
                "2) add - добавить студента; введите данные через пробел после команды, формат ввода: имя фамилия возраст" + "\n" +
                "3) list - вывести список всех студентов" + "\n" +
                "4) delete - удалить студента по id; укажите id студента через пробел после команды" + "\n" +
                "5) deleteAll - полностью очистить список студентов" + "\n" +
                "6) exit - закрыть приложение" + "\n" +
                "************************************************************");
    }

    @ShellMethod(key = "deleteAll")
    public void clearStudentList() {
        studentList.clear();
        System.out.println("Список студентов очищен");
    }

    public static void setStudentList(ArrayList<Student> students) {
        studentList.addAll(students);
    }

}
