package com.universe.service;

import com.universe.model.Event;
import com.universe.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventService {
    @Autowired private EventRepository eventRepo;

    public Event createEvent(Event e) {
        return eventRepo.save(e);
    }

    public List<Event> getAllEvents() {
        return eventRepo.findAll();
    }
}
