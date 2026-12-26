# Smart Parking System

A first-year Computer Engineering group project at Malmö University (2025), combining a robotic vehicle, a networked parking prototype, a Java TCP server and an Android application.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![C++](https://img.shields.io/badge/C%2B%2B-00599C?style=flat-square&logo=cplusplus&logoColor=white)
![Arduino](https://img.shields.io/badge/Arduino-00878F?style=flat-square&logo=arduino&logoColor=white)
![ESP32](https://img.shields.io/badge/ESP32-E7352C?style=flat-square&logo=espressif&logoColor=white)
![TCP/IP](https://img.shields.io/badge/TCP%2FIP-Networking-334155?style=flat-square)

<img src="docs/images/robot-car.webp" alt="ESP32-based four-wheel robotic vehicle with motor driver and battery pack" width="420">

*The physical robotic vehicle prototype.*

## Project Overview

Smart Parking System explored how embedded hardware, network communication and mobile software can work together in a parking environment. The project involved a self-parking vehicle prototype and a mobile application for manual vehicle control, parking-space monitoring and interaction with the parking infrastructure.

This repository preserves the available project components. The vehicle firmware, final parking-controller firmware and complete end-to-end integration are not included.

## Features

- Android driving interface with forward, reverse, left and right controls.
- Parking-space availability display based on received JSON data.
- Parking-barrier open request when a space is available.
- Multi-client Java TCP server with message routing and heartbeat monitoring.
- Early Arduino parking sensor prototype using photoresistors, analog input and digital outputs.

## System Architecture

The following diagram illustrates the intended architecture of the system, rather than a verified deployment of the archived code versions.

```mermaid
flowchart LR
    A["Android app<br/>Kotlin / Jetpack Compose"] <-->|TCP| S["Java TCP server<br/>Message routing"]
    S <-->|Intended TCP link| C["ESP32 robotic vehicle<br/>Firmware not included"]
    S <-->|Intended TCP link| P["Parking controller<br/>Early Arduino prototype included"]
    P --- L["LDR sensors and<br/>status indicators"]
```

The Android app sends recipient-addressed commands through the server and expects parking-space updates. The server handles named clients using TCP sockets, routes messages to their recipients and monitors periodic heartbeat messages.

See [implementation notes](docs/implementation-notes.md) for the available versions, protocol details and integration limitations.

## Technologies

| Area | Technologies and concepts |
| --- | --- |
| Android | Kotlin, Jetpack Compose, ViewModel, coroutines, Gson |
| Server | Java, TCP sockets, multithreading, message routing, heartbeat monitoring |
| Embedded systems | Arduino, C/C++, analog inputs (ADC), GPIO, SPI, Ethernet |
| Vehicle hardware | ESP32-based robotic platform, motor driver |
| Development tools | Android Studio, IntelliJ IDEA, Git, Gradle |

## My Contributions

**Said Moussa Isman** — group member and software contributor.

The source code credits me as a co-author or contributor to:

- Java server and client connection handling, including the first server/client versions and subsequent revisions.
- Android driving screen and press-and-hold control components.
- Direction updates and transmission of vehicle control messages.
- Android ViewModel and main-screen integration.

This was a collaborative project; other team members contributed to the software and hardware. Original source-code attribution is retained.

## Project Gallery

### Physical parking environment

<img src="docs/images/parking-environment.webp" alt="Four numbered parking spaces and the robotic vehicle parked in space three" width="540">

*Parking environment with four marked spaces and status indicators.*

### Android driving interface

![Android driving interface with directional buttons](docs/images/driving-interface.webp)

*The interface for manual control of the physical vehicle.*

### TCP connection interface

![TCP configuration screen showing server address, port and disconnected status](docs/images/tcp-client.webp)

*The Android application's configurable server connection interface, shown disconnected.*

## Repository Structure

```text
smart-parking-system/
├── android-app/         # Original Android application and Gradle wrapper
├── server/
│   └── src/             # Java TCP server and client classes
├── arduino/
│   └── SmartPark/       # Early parking detection sketch
├── docs/
│   ├── images/          # Project photographs and app screenshots
│   └── implementation-notes.md
├── .gitignore
└── README.md
```

## Exploring the Code

### Java server

From the repository root, with JDK 11 or later installed:

```bash
cd server
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

The original server listens on TCP port `8887`. Use a trusted, isolated development network; the prototype has no authentication or transport encryption.

### Android application

Open `android-app/` in Android Studio and sync the Gradle project. The project is configured for Android SDK 35 (minimum SDK 24). Set up the compatible Android development environment and use the included Gradle wrapper. In the app, enter the reachable server IP and port `8887` instead of its original default port.

The app can be inspected independently. Full operation depends on compatible vehicle and parking clients that are not included in this archive.

### Arduino prototype

Open `arduino/SmartPark/SmartPark.ino` in Arduino IDE with the Ethernet library and suitable hardware. The sketch is an early, standalone sensor prototype with three analog sensors and three digital outputs. Its original network settings and message protocol differ from the Java server and Android app.

See [implementation notes](docs/implementation-notes.md) before attempting to connect the components.

## What I Learned

- Integrating mobile interfaces with networked hardware.
- Using threads and sockets to manage multiple client connections.
- Handling asynchronous communication and UI state.
- Working with sensor data and embedded inputs and outputs.
- Collaborating across software and hardware components in a team.

## Project Status

Academic project archive. The original implementation is retained for learning and portfolio documentation, not presented as a production-ready parking system. The vehicle firmware and final parking-controller implementation are unavailable, so autonomous parking and the complete system cannot be reproduced or verified from these files alone.
