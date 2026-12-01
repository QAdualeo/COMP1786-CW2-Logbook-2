package com.comp1786.cw2.logbook3;

import android.app.Instrumentation;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

public class DatabaseTestRunner extends Instrumentation {
    private int checks;
    private final StringBuilder log = new StringBuilder();

    private void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        checks++;
        log.append("PASS: ").append(message).append('\n');
    }

    @Override public void onCreate(Bundle args) {
        super.onCreate(args);
        start();
    }

    @Override public void onStart() {
        Bundle result = new Bundle();
        Context context = getTargetContext();
        String filename = "logbook3-test.db";
        context.deleteDatabase(filename);
        EventDatabase db = new EventDatabase(context, filename);
        try {
            check(db.all().isEmpty(), "New database is empty");
            long first = db.add(new Event(-1, "  John's Workshop  ", "29/02/2028",
                    "Room 1", "Computing Society", "Workshop", "Upcoming"));
            long second = db.add(new Event(-1, "Winter Social", "20/12/2026",
                    "Main Hall", "Student Union", "Social", "Cancelled"));
            check(first > 0 && second > first, "Separate records have unique IDs");
            check(db.all().size() == 2, "Two events are stored");
            check(db.all().get(0).name.equals("John's Workshop"), "Trimmed name and apostrophe round trip");
            db.close();
            db = new EventDatabase(context, filename);
            ArrayList<Event> rows = db.all();
            check(rows.size() == 2, "Events survive closing and reopening the database");
            check(rows.get(0).date.equals("29/02/2028"), "Date survives reopening");
            check(rows.get(0).location.equals("Room 1"), "Location survives reopening");
            check(rows.get(0).organiser.equals("Computing Society"), "Organiser survives reopening");
            check(rows.get(0).type.equals("Workshop"), "Type survives reopening");
            check(rows.get(0).status.equals("Upcoming"), "Upcoming status survives reopening");
            check(rows.get(1).status.equals("Cancelled"), "Cancelled status survives reopening");
            check(db.update(new Event(first, "Updated", "01/03/2028", "Lab 2",
                    "New Organiser", "Seminar", "Completed")), "Update finds the event by ID");
            db.close();
            db = new EventDatabase(context, filename);
            Event updated = db.all().get(0);
            check(updated.id == first, "Update keeps the original ID");
            check(updated.name.equals("Updated") && updated.date.equals("01/03/2028")
                    && updated.location.equals("Lab 2") && updated.organiser.equals("New Organiser")
                    && updated.type.equals("Seminar"), "All edited fields survive reopening");
            check(updated.status.equals("Completed"), "Completed status survives reopening");
            check(db.all().get(1).name.equals("Winter Social"), "Updating one event leaves the other unchanged");
            try {
                db.add(new Event(-1, "Bad", "31/02/2026", "Room", "Society", "Other", "Upcoming"));
                throw new AssertionError("Invalid date accepted");
            } catch (IllegalArgumentException expected) {
                check(db.all().size() == 2, "Invalid insertion leaves the database unchanged");
            }
            try {
                db.update(new Event(first, "Bad", "01/03/2028", "Room", "Society", "Other", "Invalid"));
                throw new AssertionError("Invalid status accepted");
            } catch (IllegalArgumentException expected) {
                check(db.all().get(0).name.equals("Updated"), "Invalid update preserves the saved event");
            }
            check(!db.update(new Event(999999, "Missing", "01/03/2028", "Room", "Society",
                    "Other", "Upcoming")), "Updating a missing ID returns false");
            check(db.delete(first), "Delete removes the selected event");
            check(!db.delete(first), "Deleting a missing ID returns false");
            db.close();
            db = new EventDatabase(context, filename);
            check(db.all().size() == 1 && db.all().get(0).id == second,
                    "Deletion survives reopening and preserves the other event");
            db.delete(second);
            db.close();
            db = new EventDatabase(context, filename);
            check(db.all().isEmpty(), "Deleting all events leaves a persistent empty list");
            result.putString("stream", log + "ALL " + checks + " DATABASE CHECKS PASSED\n");
            finish(-1, result);
        } catch (Throwable error) {
            result.putString("stream", log + "FAILED: " + error + "\n");
            finish(0, result);
        } finally {
            db.close();
            context.deleteDatabase(filename);
        }
    }
}
