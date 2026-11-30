package com.comp1786.cw2.logbook2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;

/** Input rules have no Android dependency so they can be checked independently. */
public final class EventRules {
    public static final String[] TYPES = {"Conference", "Workshop", "Seminar", "Social", "Other"};
    private static final DateTimeFormatter DATE = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private EventRules() {}

    public static String required(String value, String label) {
        if (value == null || value.trim().isEmpty()) return label + " is required.";
        if (value.trim().length() > 120) return label + " must be 120 characters or fewer.";
        return null;
    }

    public static String dateError(String value) {
        if (value == null || !value.trim().matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"))
            return "Use DD/MM/YYYY, for example 15/12/2026.";
        try {
            LocalDate date = LocalDate.parse(value.trim(), DATE);
            if (date.getYear() < 1900 || date.getYear() > 2100)
                return "Choose a year between 1900 and 2100.";
            return null;
        } catch (DateTimeParseException e) {
            return "Enter a real calendar date.";
        }
    }

    public static String typeError(String value) {
        return Arrays.asList(TYPES).contains(value) ? null : "Select an event type.";
    }
}
