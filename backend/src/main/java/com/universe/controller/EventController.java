package com.universe.controller;

import com.universe.model.Event;
import com.universe.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin
public class EventController {

    @Autowired private EventService eventService;

    @PostMapping("/create")
    public Event create(@RequestBody Event e) {
        return eventService.createEvent(e);
    }

    @GetMapping("/all")
    public List<Event> getAll() {
        return eventService.getAllEvents();
    }
}
