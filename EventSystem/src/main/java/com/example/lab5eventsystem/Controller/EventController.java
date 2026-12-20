package com.example.lab5eventsystem.Controller;

import com.example.lab5eventsystem.Api.ApiResponse;
import com.example.lab5eventsystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    private final List<Event> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event) {
        for (Event e : events) {
            if (e.getId().equals(event.getId())) {
                return new ApiResponse("An event with that id already exists");
            }
        }

        events.add(event);
        return new ApiResponse("Event added successfully");
    }

    @GetMapping("/get")
    public List<Event> getEvents() {
        return events;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateEvent(@PathVariable String id, @RequestBody Event event) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                event.setId(id);
                events.set(i, event);
                return new ApiResponse("Event updated successfully");
            }
        }

        return new ApiResponse("Event with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteEvent(@PathVariable String id) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.remove(i);
                return new ApiResponse("Event deleted successfully");
            }
        }

        return new ApiResponse("Event with that id not found");
    }

    @PutMapping("/update-capacity/{id}/{capacity}")
    public ApiResponse updateCapacity(@PathVariable String id, @PathVariable int capacity) {
        for (Event event : events) {
            if (event.getId().equals(id)) {
                event.setCapacity(capacity);
                return new ApiResponse("Event capacity updated successfully");
            }
        }

        return new ApiResponse("Event with that id not found");
    }

    @GetMapping("/get-by-id/{id}")
    public Event getEventById(@PathVariable String id) {
        for (Event event : events) {
            if (event.getId().equals(id)) {
                return event;
            }
        }
        return null;
    }
}