package com.comp1786.cw2.logbook2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Events remain in memory until the app process stops. */
public final class MemoryStore {
    private static final ArrayList<Event> events = new ArrayList<>();

    private MemoryStore() {}

    public static void add(Event event) {
        String nameError = EventRules.required(event.name, "Event name");
        String dateError = EventRules.dateError(event.date);
        String locationError = EventRules.required(event.location, "Location");
        String organiserError = EventRules.required(event.organiser, "Organiser");
        String typeError = EventRules.typeError(event.type);

        if (nameError != null || dateError != null || locationError != null
                || organiserError != null || typeError != null) {
            throw new IllegalArgumentException("Invalid event");
        }
        events.add(event);
    }

    public static List<Event> all() {
        // Return a copy so the screen cannot change the stored list directly.
        ArrayList<Event> copy = new ArrayList<>(events);
        return Collections.unmodifiableList(copy);
    }
}
