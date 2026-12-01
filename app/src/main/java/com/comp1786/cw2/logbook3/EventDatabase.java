package com.comp1786.cw2.logbook3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class EventDatabase extends SQLiteOpenHelper {
    public EventDatabase(Context context) {
        this(context, "events.db");
    }

    EventDatabase(Context context, String filename) {
        super(context, filename, null, 1);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT NOT NULL, date TEXT NOT NULL, location TEXT NOT NULL, "
                + "organiser TEXT NOT NULL, type TEXT NOT NULL, status TEXT NOT NULL)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 is the first database version. A future version needs a migration.
        throw new IllegalStateException("No migration for this database version.");
    }

    private ContentValues values(Event event) {
        String message = EventRules.eventError(event);
        if (message != null) {
            throw new IllegalArgumentException(message);
        }
        ContentValues values = new ContentValues();
        values.put("name", event.name);
        values.put("date", event.date);
        values.put("location", event.location);
        values.put("organiser", event.organiser);
        values.put("type", event.type);
        values.put("status", event.status);
        return values;
    }

    public long add(Event event) {
        return getWritableDatabase().insertOrThrow("events", null, values(event));
    }

    public boolean update(Event event) {
        int rows = getWritableDatabase().update("events", values(event),
                "id = ?", new String[]{String.valueOf(event.id)});
        return rows == 1;
    }

    public boolean delete(long id) {
        int rows = getWritableDatabase().delete("events", "id = ?",
                new String[]{String.valueOf(id)});
        return rows == 1;
    }

    public ArrayList<Event> all() {
        ArrayList<Event> events = new ArrayList<>();
        String[] columns = {"id", "name", "date", "location", "organiser", "type", "status"};
        try (Cursor cursor = getReadableDatabase().query("events", columns,
                null, null, null, null, "id ASC")) {
            while (cursor.moveToNext()) {
                Event event = new Event(cursor.getLong(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3), cursor.getString(4),
                        cursor.getString(5), cursor.getString(6));
                events.add(event);
            }
        }
        return events;
    }
}
