package com.comp1786.cw2.logbook3;

public class Event {
    public final long id;
    public final String name, date, location, organiser, type, status;
    public Event(long id, String name, String date, String location,
                 String organiser, String type, String status) {
        this.id = id;
        this.name = name.trim();
        this.date = date.trim();
        this.location = location.trim();
        this.organiser = organiser.trim();
        this.type = type;
        this.status = status;
    }
}
