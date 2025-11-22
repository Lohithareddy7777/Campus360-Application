# Campus360

## Introduction

Campus360 is designed to support both full-time students and working professionals who
require centralized access to academic information, campus navigation, communication
tools, and administrative services. This section includes two user personas and their user
journeys.

TODO: Add one or more screenshots of the app, when you finalized the UI.

## Architecture Overview

![Architecture](https://github.com/user-attachments/assets/67709731-bcbe-47f5-8125-4cbb8a2ed157)


## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                  | **Acceptance Criteria** |
| ----- | ----------------------- | ------------------------------------------------------------------ | ------------------------------------------------ | ----------------------- |
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.  | Search results display room name, number, and location on map.                    |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms. | Filter options include room types (e.g., Lecture, Meeting, Lab), and applying a filter updates the list/map view.|
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.  | Display a step-by-step route and a line on the map from my current position to the destination.|
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.            | A list/map of predefined campus Points of Interest (POIs) is accessible, and selecting a POI shows details and navigation option.                    |
| US5   | As a student,| I want to save my favorite locations (e.g., lecture hall, preferred study spot),| so that I can quickly access directions to frequently visited places.| A "Save/Favorite" button is available on location details, and a dedicated "Favorites" list is accessible from the main menu.|
| US6   | As a visitor,           | I want to find the nearest parking garage or visitor lot           | so that I don’t waste time searching for a place to park.| Search for ”Parking” displays of car and cycle parking.|
| US7   | As a security officer,| I want a real-time view of emergency exit locations,| so that I can respond quickly and efficiently to safety incidents.| search for emergency exits, displays all emergency equipment/exits, which are visible even offline.|
| US8   | As a facility cleaner,  |I want a route optimized for visiting multiple designated rooms in sequence, | so that I can complete my rounds in the shortest amount of time.                 |The user selects a list of rooms, and the app calculates and displays the shortest possible route connecting all of them.                  |

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[ ] US1

[ ] US2

[ ] US3

[ ] US4

[ ] US5

[ ] US6

[ ] US7

[ ] US8

## How to Use

### Build

The Campus360 app is built into an APK using Android Studio. After cloning the repository, open the project in Android Studio and let Gradle finish syncing. To build the APK, go to Build → Build Bundle(s) / APK(s) → Build APK(s). Once the build is complete, Android Studio will show a notification with the location of the generated APK file, which can usually be found in the app/build/outputs/apk/debug/ folder. Alternatively, you can also build the APK by running ./gradlew assembleDebug in the terminal. This makes sure the app builds correctly and can be installed on any Android device for testing or demonstration.

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

To run the Campus360 app, open the project in Android Studio and make sure the Gradle sync is completed successfully. Connect a physical Android device using a USB cable (with USB debugging enabled) or start an Android Emulator from the Device Manager. Once a device or emulator is selected, click the Run ▶ button in Android Studio. The app will be installed and launched automatically on the selected device. This allows you to explore all features such as searching for locations, viewing floor maps, and navigating through the campus directly from the app interface.

## License

MIT License

Copyright (c) [2025] [Campus360]

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
