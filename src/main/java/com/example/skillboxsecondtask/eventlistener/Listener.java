package com.example.skillboxsecondtask.eventlistener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class Listener {

    @EventListener
    public void studentAddedEvent(EventHolder eventHolder) {
        if (!eventHolder.isRemoved()) System.out.println("Добавлен студент: " + eventHolder.getStudent());
        else System.out.println("Студент: " + eventHolder.getStudent() + " удалён из списка");
    }

}
