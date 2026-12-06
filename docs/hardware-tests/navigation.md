# Navigation, ring feedback and encoder response through 0.0.72

On 0.0.63, Deliberate takes two same-direction messages per step, including after reversal. After trying it on the E16, the tester felt this was an improvement over 0.0.62.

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

## Field checks on release 0.0.72

Field feedback supports the Deliberate default and the revised low-speed response. Launcher frame visibility and FX/Master filtering were confirmed. The Arranger Overdub report is closed following clarification of the distinction between Record and Overdub.

## 0.0.73-colour-probe

Temporary colour experiment, hardware check pending. The mode ring on knob 16 uses RGB (12, 5, 1) in Scenes and (24, 0, 16) in Transport. Compare Scenes with Mixer’s orange ring. Check whether brown is recognisable and distinct from orange and whether hot pink is sufficiently distinct from the red recording ring. Record firmware and Bitwig versions with the result.

Press knob 16 for a simultaneous palette on rings 1–6, labelled on the OLED. In order, RGB values are (16, 0, 24), (0, 0, 24), (22, 5, 2), (16, 16, 16), (24, 0, 16), (12, 5, 1). Any button dismisses the palette.

## 0.0.74-colour-probe

Hardware check pending. Press knob 16 once for branding and version, again for the colour palette, and again to return. Other button presses close About or the palette. Purple now uses RGB (8, 0, 24), orange (24, 3, 0), and Scenes yellow (18, 16, 0). Compare purple with hot pink and blue, and evaluate the stronger orange. The palette remains a temporary experiment.

## 0.0.75-colours

The six-colour defaults from 0.0.74 were accepted on hardware. Preferences and dynamic bottom-row colours now await testing.

1. Reload and confirm 0.0.75-colours in About. Press 16 again for the palette and again to return. Check that another button closes either overlay without performing its normal action.
2. Open the controller Colours preferences. Change each picker and check its palette ring and corresponding mode. Change a Remote scope colour while its value stays fixed and check the ring updates.
3. Adjust brightness, including 0% and 100%, then restore a comfortable level. Check parameter, navigation and status rings.
4. Change the selected track’s Bitwig colour and check knob 15. Enable Mixer track following and check each column’s volume, pan and sends. Toggle mute, solo and arm and check their status colours.
5. Browse Project, Track and Device Remotes and Scenes. Check bottom-row colours and navigation segments, including endpoints and unassigned knobs.
6. Re-enable the controller and restart Bitwig to check preference persistence. Record Bitwig and E16 firmware versions.

## 0.0.76-colours

Hardware check pending. The six native colour settings are replaced by string settings suffixed RGB to avoid colliding with the earlier setting type. This trial starts these new fields at the agreed defaults. Enter six hex digits, with optional #. Valid entries are normalized to uppercase #RRGGBB. Invalid or incomplete entries retain the last valid active colour until corrected. Check #0000FF remains six digits after editing and after restarting Bitwig.

## 0.0.77-colours

Native swatches are restored alongside the six-digit RGB fields. Hardware check pending. Edit each representation and check its companion updates, then restart Bitwig and verify persistence. API 25 provides numeric preference settings but no slider style selector, so brightness uses the standard Bitwig numeric setting.

## 0.0.78-colours

The adjustable brightness preference was removed after hardware feedback. Output colour scaling is fixed at 24/255 (approximately 9.4%) and status RGB values keep their tested intensities. Reload and check the brightness control is gone and the palette matches its original appearance.

## 0.0.79-colours

Removed duplicate RGB text rows, retaining one native swatch-backed setting per colour. Bitwig controls hex shorthand formatting. Check the panel after reload and confirm editing a colour still updates rings and the About palette.

## 0.0.80-colours

Default RGB values now avoid Bitwig hex shorthand. Project is #5500FE, Track #0000FE, Device #FF2000, Mixer #AAAAA9, Transport #FF00A9 and Scenes #BFAA00. The four single-unit changes produce the same integer LED RGB at fixed brightness. Existing preferences retain their values. Hardware check pending: reset colour preferences to their new defaults or enter these values, and check all six display in full. Custom colours retain Bitwig’s native formatting.
