package com.comp1786.cw2.logbook2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/** Check the event fields before adding an event to the list. */
public final class EventRules {
    public static final String[] TYPES = {
            "Conference", "Workshop", "Seminar", "Social", "Other"
    };
    private static final DateTimeFormatter DATE = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private EventRules() {}

    public static String required(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            return label + " is required.";
        }
        if (value.trim().length() > 120) {
            return label + " must be 120 characters or fewer.";
        }
        return null;
    }

    public static String dateError(String value) {
        if (value == null) {
            return "Enter the event date.";
        }
        String input = value.trim();
        if (!input.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}")) {
            return "Use DD/MM/YYYY, for example 15/12/2026.";
        }

        try {
            // Strict parsing also checks the days in each month.
            LocalDate date = LocalDate.parse(input, DATE);
            int year = date.getYear();
            if (year < 1900 || year > 2100) {
                return "Choose a year between 1900 and 2100.";
            }
            return null;
        } catch (DateTimeParseException e) {
            return "Enter a real calendar date.";
        }
    }

    public static String typeError(String value) {
        for (int i = 0; i < TYPES.length; i++) {
            if (TYPES[i].equals(value)) {
                return null;
            }
        }
        return "Select an event type.";
    }
}
