# Launcher frame and navigation preferences

In Scenes mode, request Bitwig’s Clip Launcher feedback for the bank that supplies the eight E16 scene buttons. Follow the same scene window when scrolling and clear the indication on leaving Scenes or stopping the extension. Keep viewport scrolling under the user's control. Verify how Bitwig renders the frame, including with fewer than eight scenes and with the user's frame setting disabled.

Add two preferences in Bitwig’s OxiWiggle controller settings.

- **Page and track scrolling** defaults to **Deliberate** for the trial build. Apply it to knob 13 in Remotes and knob 15 in every mode. Each knob tracks its own timing. Accept the first turn immediately, accept a reversal immediately, and otherwise accept at most one step every 150 ms during continued movement. Drop excess messages without scheduling later steps. Reset timing on mode or preference changes and reconnect. **Standard** restores the 0.0.61 behaviour.
- **Skip FX and Master when selecting tracks** defaults to off. When enabled, ordinary knob 15 turns skip FX and Master. Holding Shift while turning restores access to the full track range. Preserve group tracks and their existing click action. Stop at the last eligible track without wrapping. Mouse selection and the mixer's displayed columns continue to follow Bitwig. Verify the API track classifications and traversal before implementation.

For the hardware trial, compare both scrolling settings with a nudge, a continuous sweep, and a quick reversal. Use an instrument, audio, group, FX and Master track to check the filter in both directions. In a nine-scene project, compare the Bitwig indication with the OLED at 1–8 and 2–9 and check that leaving Scenes clears it.
