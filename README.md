# COMP1786 CW2 Logbook 2

Standalone Android Java application for Exercise 2: add and list events in process memory.

## Build

Open this project in Android Studio with JDK 17+ and Android SDK 35. Let Android Studio create local.properties for the SDK path. The Gradle 8.11.1 wrapper is included. Run `./gradlew assembleDebug lintDebug` (Windows: `gradlew.bat assembleDebug lintDebug`). The first build needs an internet connection to download the build tools.

## Features

Each event includes name, date, location, organiser and one of Conference, Workshop, Seminar, Social or Other. All fields are required. Dates use strict DD/MM/YYYY validation and an optional date picker. Events are lost when the app process restarts.

Application ID: `com.comp1786.cw2.logbook2`. No database, account login, network permission or remote service.

## Verification

30 independent Java checks and 16 emulator UI checks passed. Android debug build and lint completed with zero errors. Tested on emulator-5554; physical-device testing has not been performed.

Implementation, testing and logbook preparation were assisted by OpenAI Codex.
