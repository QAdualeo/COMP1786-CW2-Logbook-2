package com.comp1786.cw2.logbook2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Process-local state. Nothing is written to disk or shared with another app. */
public final class MemoryStore {
    private static final List<Event> EVENTS = new ArrayList<>();
    private MemoryStore() {}

    public static void add(Event event) {
        if (EventRules.required(event.name, "Event name") != null
                || EventRules.dateError(event.date) != null
                || EventRules.required(event.location, "Location") != null
                || EventRules.required(event.organiser, "Organiser") != null
                || EventRules.typeError(event.type) != null) {
            throw new IllegalArgumentException("Invalid event");
        }
        EVENTS.add(event);
    }

    public static List<Event> all() {
        return Collections.unmodifiableList(new ArrayList<>(EVENTS));
    }
}
