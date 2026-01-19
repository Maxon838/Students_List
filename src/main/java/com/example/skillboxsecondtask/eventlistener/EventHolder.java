package com.example.skillboxsecondtask.eventlistener;

import com.example.skillboxsecondtask.Student;
import lombok.Getter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

@Component
@Getter
@ConditionalOnBean(Student.class)
public class EventHolder extends ApplicationEvent {

    private Student student;

    private boolean removed;

    public EventHolder(Object source, Student student, boolean removed) {
        super(source);
        this.student = student;
        this.removed = removed;
    }

}
