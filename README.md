# COMP1786 CW2 Logbook 3

This is Exercise 3, continued from the standalone CW2 Logbook 2 app. It uses Java and Android SQLiteOpenHelper. It is separate from the Individual Coursework Event Manager project.

Features: add and list events, choose Upcoming/Completed/Cancelled, edit, confirm deletion, and restore saved events after the app is reopened. Each event has a stable database ID. Required text, event type, status and real dates are checked before saving.

The application ID is `com.comp1786.cw2.logbook3`. Event data is stored locally in `events.db`. Logbook 2 remains a separate app with its in-memory implementation.

## Build

Open this folder in Android Studio with JDK 17 or newer and Android SDK 35. Set the local SDK path in local.properties, or let Android Studio create it. Run `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`). Gradle wrapper version: 8.11.1. An internet connection is required on the first build to download build tools. The ZIP includes the Gradle wrapper JAR. This public branch contains the text source; if the JAR is unavailable, use installed Gradle 8.11.1 or generate a wrapper using `gradle wrapper --gradle-version 8.11.1`.

## Tests

`tests/EventRulesTest.java` is a standalone Java test for field validation. `app/src/androidTest/java/com/comp1786/cw2/logbook3/DatabaseTestRunner.java` tests SQLite CRUD and reopening using a separate test database. Build the test APK with `./gradlew assembleDebugAndroidTest`, install both APKs, then run `adb shell am instrument -w com.comp1786.cw2.logbook3.test/com.comp1786.cw2.logbook3.DatabaseTestRunner`.

Database version 1 is the initial schema. No upgrade from the earlier in-memory app is needed. A future schema change would need a database migration. The small coursework app runs local database calls on the UI thread; a larger application should use background work. Uninstalling or clearing app data removes local events. Physical-device testing has not been performed.

OpenAI Codex assisted with implementation, tests and the logbook. The student should review the work and follow module rules on permitted assistance.
