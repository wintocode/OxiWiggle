# macOS controller setup

The 0.0.49-port-pair candidate registers `OXI E16 Port 1` as both its input and its output on macOS. The automated test checks the pair Bitwig's API receives.

1. **Passed on 0.0.48-name.** Simon reported that the collapsed controller row reads `Oxi Instruments E16 (OxiWiggle)`. The installed extension matched the naming checkpoint by SHA-256.
2. **Upgrade check passed.** On 0.0.48-name, Simon confirmed that the existing controller showed `OXI E16 Port 1` for both MIDI input and MIDI output. After installing the verified 0.0.49-port-pair checkpoint and reopening Bitwig, Simon confirmed that both selectors still showed the same port before any manual changes.
3. **New entry check passed on 0.0.49-port-pair.** With the E16 unplugged, Simon removed the existing controller entry. On reconnect, Bitwig automatically added `OXI Instruments E16 (OxiWiggle)`. Both port selectors populated automatically and the controller worked.

**Reconnect check passed on 0.0.49-port-pair.** With Bitwig open, Simon unplugged and reconnected the E16. The OxiWiggle screen returned automatically. In Device mode, knob 1 moved the mapped Remote Control in Bitwig, and editing that control with the mouse updated the E16 ring.

The 0.0.48-name checkpoint can be reinstalled to repeat the comparison.

**About check passed on 0.0.56-about-click.** From Launcher with playback stopped, pressing 16 displayed the credit and version. Pressing a scene knob closed About and playback stayed stopped. A second press launched the scene.

### Mode headings on 0.0.59, 2026-11-29

Simon confirmed the installed version in About. With a device selected, the overview showed `Controls -` followed by the device name. Turning knob 13 briefly displayed the selected page name above its controls, then restored the device heading. Clockwise turns of knob 16 showed Mixer, Transport and Scenes with its visible range. Holding Shift in Mixer showed `Mixer - Pan / Sends`, and releasing Shift restored `Mixer`.
