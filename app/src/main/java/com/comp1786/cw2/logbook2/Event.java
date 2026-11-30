package com.comp1786.cw2.logbook2;

/** Immutable event record containing exactly the five coursework fields. */
public final class Event {
    public final String name, date, location, organiser, type;
    public Event(String name, String date, String location, String organiser, String type) {
        this.name = name.trim();
        this.date = date.trim();
        this.location = location.trim();
        this.organiser = organiser.trim();
        this.type = type;
    }
}
