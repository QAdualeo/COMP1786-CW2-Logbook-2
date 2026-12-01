package com.comp1786.cw2.logbook3;

public class EventRulesTest {
    private static int checks;
    private static void check(boolean value, String message) {
        if (!value) throw new AssertionError(message);
        checks++;
        System.out.println("PASS: " + message);
    }
    public static void main(String[] args) {
        for (String type : EventRules.TYPES) {
            check(EventRules.typeError(type) == null, "Allowed type " + type);
        }
        for (String status : EventRules.STATUSES) {
            check(EventRules.statusError(status) == null, "Allowed status " + status);
        }
        check(EventRules.statusError("Other") != null, "Unknown status rejected");
        check(EventRules.statusError(null) != null, "Null status rejected");
        check(EventRules.typeError("Select event type") != null, "Type placeholder rejected");
        check(EventRules.typeError(null) != null, "Null type rejected");
        check(EventRules.required(" ", "Name") != null, "Blank text rejected");
        check(EventRules.required(null, "Name") != null, "Null text rejected");
        check(EventRules.required("A".repeat(121), "Name") != null, "Overlong text rejected");
        check(EventRules.required("A".repeat(120), "Name") == null, "120 characters accepted");
        check(EventRules.dateError("29/02/2028") == null, "Leap day accepted");
        check(EventRules.dateError("29/02/2026") != null, "Invalid leap day rejected");
        check(EventRules.dateError("31/04/2026") != null, "Impossible day rejected");
        check(EventRules.dateError("15/12/2026") == null, "Valid date accepted");
        check(EventRules.dateError("1/12/2026") != null, "Two digit day required");
        check(EventRules.dateError("2026-12-15") != null, "Wrong format rejected");
        check(EventRules.dateError(null) != null, "Null date rejected");
        check(EventRules.dateError("") != null, "Empty date rejected");
        check(EventRules.dateError("01/01/1900") == null, "Lower year boundary accepted");
        check(EventRules.dateError("31/12/2100") == null, "Upper year boundary accepted");
        check(EventRules.dateError("31/12/1899") != null, "Year below range rejected");
        check(EventRules.dateError("01/01/2101") != null, "Year above range rejected");
        Event event = new Event(-1, " Test ", " 15/12/2026 ", " Room ", " Society ", "Other", "Upcoming");
        check(event.name.equals("Test") && event.location.equals("Room")
                && event.organiser.equals("Society"), "Text is trimmed");
        check(EventRules.eventError(event) == null, "Complete event accepted");
        check(EventRules.eventError(new Event(-1, "", event.date, "Room", "Society", "Other", "Upcoming")) != null,
                "Blank name rejected for database writes");
        check(EventRules.eventError(new Event(-1, "Test", "31/02/2026", "Room", "Society", "Other", "Upcoming")) != null,
                "Invalid date rejected for database writes");
        check(EventRules.eventError(new Event(-1, "Test", event.date, "", "Society", "Other", "Upcoming")) != null,
                "Blank location rejected for database writes");
        check(EventRules.eventError(new Event(-1, "Test", event.date, "Room", "", "Other", "Upcoming")) != null,
                "Blank organiser rejected for database writes");
        check(EventRules.eventError(new Event(-1, "Test", event.date, "Room", "Society", "Invalid", "Upcoming")) != null,
                "Invalid type rejected for database writes");
        check(EventRules.eventError(new Event(-1, "Test", event.date, "Room", "Society", "Other", "Invalid")) != null,
                "Invalid status rejected for database writes");
        System.out.println("ALL " + checks + " RULE CHECKS PASSED");
    }
}
