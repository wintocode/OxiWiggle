# Navigation, ring feedback and encoder response through 0.0.72

On 0.0.63, Deliberate takes two same-direction messages per step, including after reversal. After trying it on the E16, the tester felt this was an improvement over 0.0.62. Feedback from the user who originally reported overshooting is still pending.

On 0.0.63, entering Scenes with **Show Frame in Clip Launcher** switched off in Bitwig left the frame hidden. The tester found the switch in the E16 controller pop-up and confirmed that switching it back on worked. Disabling OxiWiggle while Scenes was active immediately cleared the visible frame.

The frame and track-selection observations below were made on 0.0.62.

With Show Frame in Clip Launcher enabled, the nine-scene hardware check passed. The frame covered scenes 1–8 on entry, moved to 2–9 after one clockwise step on knob 13, and cleared on leaving Scenes. The exact Bitwig and firmware versions for this run were not recorded.

With track skipping enabled, a clockwise turn of knob 15 stopped on the last regular track before FX and Master. Holding Shift and continuing clockwise reached FX and then Master. From Master, releasing Shift and turning one step anticlockwise skipped FX and selected the last regular track. With skipping switched off, two ordinary clockwise steps from the last regular track selected FX and then Master. With skipping enabled, knob 15 selected a group and pressing it expanded and collapsed the group.

Deliberate felt fairly quick in the first hardware trial. Further use confirmed that the tester wants less movement through the track and page lists for a given knob turn.

Build with `sh scripts/build.sh` and install the resulting extension using the README instructions. Press knob 16 to verify the installed version.

1. Create nine scenes. With Bitwig’s **Show Frame in Clip Launcher** enabled, enter Scenes and compare the frame with OLED scenes 1–8. Turn 13 once for 2–9. Leave Scenes and check the frame clears. Repeat with three scenes and with Bitwig’s frame setting off. Check whether the viewport moves when the frame changes. Disable the controller while Scenes is open and check the frame clears.
2. Under the controller’s Navigation settings, compare Deliberate and Standard. Nudge knob 13 in Remotes, sweep, reverse quickly and release. Repeat on 15. Check that a reversal needs a fresh pair of turn messages, releasing stops movement, and a quick turn of 13 does not delay 15.
3. Include instrument, audio, group, FX and Master tracks. Enable skipping and traverse in both directions in each mode. Check group expansion, both ends of the track list, Shift-turn access to FX and Master, and turning away from a mouse-selected FX track. Turn skipping off and repeat.

## 0.0.64 ring trial

On the E16, an assigned Remote at zero showed exactly one lit segment while the adjacent empty slot stayed dark. Pulling an unmuted track’s volume to minimum with the mouse left one green segment on its top-row mixer knob.

An assigned send at minimum showed one segment on its middle-row knob. With pan centred, holding Shift showed the centre position on the top-row knob.

Raising a Remote with the mouse lit several segments. Returning it to zero restored one segment.

## 0.0.65-turn-probe — encoder travel measurement

Press knob 16 to open About. With About open, turn knob 1 clockwise slowly through a comfortable arc and return to the starting hand position more quickly. Press 16 again to print the final leg. Bitwig’s controller console prints one “Encoder leg” line per direction run, with its message count and summed signed MIDI delta. Pauses do not split a leg. The measurement consumes the turns before parameter editing. Repeat with speeds swapped. These comparisons measure repeatability over a similar arc; they do not establish counts per full revolution.

First out-and-back run on Bitwig 6.1.7, API 25: clockwise 24 messages, summed delta +44; anticlockwise 18 messages, summed delta −35. The return covered 75% of the outward message count and about 80% of its delta magnitude. The hand endpoints were approximate.

Speeds swapped: faster clockwise 24 messages, summed delta +148; slow anticlockwise 20 messages, summed delta −26. The return was 83% of the outward message count but only 18% of its delta magnitude. Mean magnitude was 6.17 per outward message versus 1.30 on return. These approximate arcs favour testing one fixed increment per message for mixer volume. They do not establish messages per revolution.

## 0.0.66-volume trial

In Mixer, start a track fader near the middle and note its dB value. Turn slowly up and briskly back through a comfortable arc, then swap speeds. Try landing on the starting value with small turns. Check the step size near your usual mix level and verify both endpoints are reachable.

Simon could return to the original value, but reaching maximum took four or five regrips.

## 0.0.67-volume trial

Mixer volume now uses the signed turn level divided by 256. Start near your usual level, turn slowly, then speed up in the same gesture. Check the number of regrips to maximum and whether slow turns can recover a previous level.

Simon wanted finer slow adjustments and faster sweeps at the upper end.

## 0.0.68-volume trial

Reload the extension and confirm the version in About. In Mixer, start low and accelerate halfway through one comfortable twist. Check how many regrips it takes to reach maximum. Around your usual mixing level, check whether slow turns let you dial back to a previous value.

Simon confirmed fine control and fast travel. Accelerating mid-turn felt jumpy.

## 0.0.69-volume trial

Start slowly on a Mixer fader and accelerate through one comfortable twist. Check for a lurch, then slow down to land on a value. Try a short fast flick from rest to judge whether the ramp feels sluggish.

Simon reported that accelerating mid-turn still felt uncomfortable with the ramp.

## 0.0.70-volume trial

In Mixer, start with a slow volume adjustment and accelerate to a brisk turn. Check how the transition into the fast range feels, then ease off and try to recover the original level.

Simon still felt a lurch when accelerating.

## 0.0.71-volume trial

Levels 2–4 now move by 6, 12 and 22 units per message. Repeat the slow-to-brisk Mixer volume sweep.

Simon accepted the 0.0.71 Mixer volume response on hardware.

## 0.0.72-controls trial

The same curve now applies to Mixer pan, send amounts and continuous Remotes. Simon reported that the shared curve felt good on hardware after the slow-to-brisk sweep check for continuous Remotes, Mixer pan and send amounts.
