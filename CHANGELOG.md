# OxiWiggle changelog

## 0.0.80-colours — 2026-12-06

- Added independent colour preferences for Project Remotes, Track Remotes, Device Remotes, Mixer, Transport and Scenes, with visible swatches.
- Added an option for Mixer volume, pan and send rings to follow Bitwig track colours.
- Bottom-row navigation rings now use their function’s colour. Knob 15 follows the selected track colour and knob 16 follows the current mode or Remote scope.
- Press knob 16 once for About and again for a live preview of the six configured colours. Press again or another button to return.
- Ring brightness uses the fixed level approved during palette testing. Mute, solo, arm, playback and recording retain their status colours.
- New defaults use six-digit hex values. Existing saved colours are preserved. Bitwig may abbreviate custom colours using hex shorthand.


## 0.0.72-controls — 2026-12-01

- In Scenes mode, Bitwig’s Clip Launcher frame follows the scene buttons on the E16. Enable **Show frame in Clip Launcher** in the controller pop-up to see it.
- Page and track scrolling now defaults to **Deliberate** to reduce overshooting. Choose **Standard** in the controller’s Navigation settings for one step per encoder message.
- Optionally skip FX and Master when selecting tracks with knob 15. Hold Shift while turning to reach them.
- Continuous Project, Track and Device Remotes, Mixer volume, pan and sends share a tuned response for fine adjustments and faster sweeps. Stepped Remotes move one choice per message.
- Assigned Remotes, unmuted track volumes and assigned sends show one LED segment at minimum. Empty Remote slots stay dark.

## 0.0.61-scoped-remotes — 2026-11-29

- Turn knob 14 to browse Project, Track and device Remote Controls. Empty Project and Track scopes are skipped. Knob 13 selects a page and knobs 1–8 edit its controls.
- OLED page headings use consistent capitalization.

## 0.0.58-record-play — 2026-11-27

- Shift-press a scene to record into empty slots on armed tracks and start playback from stopped. Existing clips are preserved.
- With all tracks disarmed, the screen shows “No armed tracks” and playback stays stopped.

## 0.0.56-about-click — 2026-11-27

- Press knob 16 for About. Press any knob or Shift to return.
- The Transport position includes subdivisions and ticks.
- In Launcher, press knob 9 to stop. Turn knob 13 to scroll one scene or Shift-turn to move eight.
