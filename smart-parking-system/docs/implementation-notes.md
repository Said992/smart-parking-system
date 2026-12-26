# Implementation Notes

## Available source versions

| Component | Source | Status |
| --- | --- | --- |
| Java server | Group-Project-Server-master.zip (e66946f12efde04945a46d07f7a7774f40ed7f8b) | Original archived source |
| Android app | Parcking-Client-main.zip (51feb11debfef928990277bd669350c938796c5a) | Original archived source |
| Arduino parking detector | SmartPark.ino | Early sensor prototype |
| ESP32 vehicle | Physical prototype shown in project photographs | Source not available |

The original program files and assets are preserved. IDE-generated configuration, machine-specific workspace state and Kotlin error logs were omitted from the portfolio archive; no missing firmware was reconstructed.

## Server and app protocol

The server reads a client name as the first line of a TCP connection. The app registers as `App`. The server expects routed messages in the form `recipient;message_content`. The app uses `Car;{"ver":1,"hor":0}` as a forward movement example, and `Park;Open` for a barrier-opening request.

The app sends a `still alive!` heartbeat every two seconds. The server uses a six-second inactivity threshold checked periodically to disconnect inactive clients. The app expects parking-space status messages as JSON objects with an integer `id` and boolean `isOccupied`, in groups of four.

## Integration limitations

- The Java server listens on port 8887, while the app initially proposes 7777. Its UI allows the port to be changed.
- The Arduino sketch uses a static local IP address, connects to a server on port 5000 and emits plain-text statuses for three spaces. It does not implement the current server's registration, routing or heartbeat protocol.
- The physical parking environment has four numbered spaces; the Android code also expects four spots.
- The archived Arduino sketch does not implement a parking barrier. The app sends a request for one, but the receiving firmware is not available.
- The ESP32 vehicle firmware is missing, so motor control and self-parking behavior cannot be reproduced or verified from the repository alone.
- The server's shared client map is a plain `HashMap` accessed from multiple threads; concurrency handling would need review for a production implementation.
- No end-to-end build or hardware test has been performed for this assembled archive.

These differences are retained to represent the original project honestly. They are not defects silently corrected in the archived source.

## Before Public Release

Because this is a group project, confirm permission from the team and any applicable course rules before sharing the code. Review rights to the app's original image/animation assets and project photos, including consent from people visible in photos, before public distribution. No new open-source license has been assigned to the group's code.
