# Project and Track Remotes hardware checks

On 2026-11-29, using the E16 with the local 0.0.61-scoped-remotes build, the tester confirmed:

- From Audio 2’s device, turning knob 14 anticlockwise reached Remotes - Track. Knob 1 edited the assigned parameter. Moving that parameter with the mouse updated its E16 ring.
- From Track, another anticlockwise step reached Remotes - Project. Knob 1 edited the distinct project assignment, and mouse edits updated the E16.
- Two clockwise steps from Project reached Track and then the device on Audio 2.
- After the last Track assignment was removed, one anticlockwise step from the device reached Project directly.
- Removing the last Project assignment while Project was active returned the E16 to the device without a knob turn.
- With Track page 1 selected and empty, and its only assignment on page 2, knob 14 reached Track and showed empty slots. Turning knob 13 clockwise revealed the assignment on knob 1.
- From Remotes - Track, selecting a device on a different track with the mouse updated the E16 heading and slot labels to match that device.
- From Remotes - Track on Audio 2, clicking the second device on that same track updated the E16 heading and labels to match it without an encoder turn.
- Selecting a new audio track with no devices automatically showed Remotes - Project. Knob 1 still moved the project-assigned parameter on Audio 2.
- With the empty track still selected, disabling and re-enabling OxiWiggle restored Remotes - Project after the welcome screen. Knob 1 still edited the assigned parameter on Audio 2.

The E16 firmware version was not recorded for this run.
