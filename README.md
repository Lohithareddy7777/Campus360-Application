# Campus360

## Introduction

Campus360 is designed to support both full-time students and working professionals who
require centralized access to academic information, campus navigation, communication
tools, and administrative services. It includes two user personas and their user
journeys.

<p align="center">
  <img src="https://github.com/user-attachments/assets/3966c6b8-ad93-4586-9417-da370f09b7d6" width="300"/>
  <img src="https://github.com/user-attachments/assets/bbd01d34-4e2c-4b74-afcc-818b89e27041" width="300"/>
</p>
![WhatsApp Image 2026-01-04 at 20 10 45](https://github.com/user-attachments/assets/3966c6b8-ad93-4586-9417-da370f09b7d6) 
![WhatsApp Image 2026-01-04 at 20 06 40](https://github.com/user-attachments/assets/bbd01d34-4e2c-4b74-afcc-818b89e27041)
![WhatsApp Image 2026-01-04 at 20 10 45 (1)](https://github.com/user-attachments/assets/4c0b45bd-fe82-425d-b62f-c1721c696b53)
![WhatsApp Image 2026-01-04 at 20 10 45 (2)](https://github.com/user-attachments/assets/112e6a88-2fa7-4780-a072-6587976799e7)
![WhatsApp Image 2026-01-04 at 20 06 40](https://github.com/user-attachments/assets/e6003f17-b31f-4888-b04a-4ea40de9184c)
![1](https://github.com/user-attachments/assets/9789c927-31c8-4b0a-8f90-871ac4c11fc1)
![WhatsApp Image 2026-01-04 at 20 10 45 (4)](https://github.com/user-attachments/assets/0111ae1b-cbbd-42bd-b7d9-c0b267fca500)
![2](https://github.com/user-attachments/assets/f4ccea95-ab2e-4927-925e-4dfb211ed171)



## Architecture Overview

![Architecture diagram](https://github.com/user-attachments/assets/4a2d641e-0295-49f2-908a-edbd2b4a2957)


The Campus360 application works by using a predefined digital model of the campus buildings to guide users to their desired locations. Instead of relying on GPS, the app uses a graph-based navigation system where important points such as entrances, corridors, stairs, and rooms are represented as nodes, and the pathways between them are represented as edges with distance values. These nodes and connections are defined as Kotlin data class instances (GraphNode and GraphEdge) in a GraphDatabase singleton. When a user selects their current location (manually or via QR code) and chooses a destination, the app applies Dijkstra’s shortest path algorithm to calculate the most efficient route. The calculated path is then visually displayed on the floor plan along with step-by-step navigation instructions, ensuring accurate and easy indoor guidance.


## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                  | **Acceptance Criteria** |
| ----- | ----------------------- | ------------------------------------------------------------------ | ------------------------------------------------ | ----------------------- |
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.  | Search results display room name, number, and location.                    |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms. | Filter options include room types (e.g., Lecture, Meeting, Lab), and applying a filter gives the list of locations.|
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.  | Display a step-by-step route from my current position to the destination.|
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.            | A list/map of predefined campus Points of Interest (POIs) is accessible, and selecting a POI shows details and navigation option.                    |
| US5   | As a student,| I want to save my favorite locations (e.g., lecture hall, preferred study spot),| so that I can quickly access directions to frequently visited places.| A "Save/Favorite" button is available on location details, and a dedicated "Favorites" list is accessible from the main menu.|
| US6   | As a visitor,           | I want to find the nearest parking garage or visitor lot           | so that I don’t waste time searching for a place to park.| Search for ”Parking” displays all parking areas.|
| US7   | As a security officer,| I want a real-time view of emergency exit locations,| so that I can respond quickly and efficiently to safety incidents.| Search for emergency exits, displays all emergency equipment/exits, which are visible even offline.|
| US8   | As a facility cleaner,  |I want a route optimized for visiting any rooms, | so that I can complete my rounds in the shortest amount of time.                 |The user selects a list of rooms, then the app calculates and displays the shortest possible route connecting all of them.                  |

### Development Status


[x] US1

[x] US2

[x] US3

[x] US4

[x] US5

[x] US6

[x] US7

[x] US8

## How to Use

### Build

After cloning the Campus360 project, open a terminal in the project directory. To generate the APK via the command line, execute:

```sh
./gradlew assembleDebug
```

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

After opening the Campus360 project in Android Studio, you can run the app directly from the command line by executing:
```sh
./gradlew installDebug
```

This command builds the app, installs it on a connected device or emulator, and prepares it for immediate testing.

## License

MIT License

Copyright (c) 2025 Campus360- Saiharshitha Adari, Lohitha Naga Gayathri Yarram, Bhagya Harini Padavala, Sri Harshita Velugubantla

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
