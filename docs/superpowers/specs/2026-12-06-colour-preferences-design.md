# Colour preferences

Use native Bitwig colour preferences with visible swatches for Project Remotes, Track Remotes, Device Remotes, Mixer, Transport and Scenes. Changes update the E16 immediately and persist through Bitwig preferences.

Defaults use the hardware-approved palette from 0.0.74. RGB reference values are Project (8, 0, 24), Track (0, 0, 24), Device (24, 3, 0), Mixer (16, 16, 16), Transport (24, 0, 16) and Scenes (18, 16, 0).

Fix colour output scaling at 24/255 (approximately 9.4%), matching the approved palette preview. The user removed the adjustable brightness preference after hardware testing.

Provide a checkbox for Mixer colours to follow Bitwig track colours, initially off. When enabled, volume and pan use the corresponding track colour. Preserve recognisable mute, solo, arm, playback and recording status colours. Retain the previously tested RGB intensities for status colours.

Bottom-row rings use the agreed functional mapping. Knob 13 uses the active Remote scope colour in Remotes and the Scenes colour in Scenes. Knob 14 uses the active Remote scope colour. Knob 15 follows the selected Bitwig track colour in every mode. Knob 16 uses the current mode colour, including the active Remote scope colour in Remotes. Unassigned knobs are dark. Navigation position uses lit segments with the remaining segments dark.

The first press of knob 16 opens About with branding and version. A second press opens the colour palette with the current preferences. A third press or another button closes the overlay.

## Approaches

Named palettes offer simple choices but restrict RGB selection. Native Bitwig colour settings displayed inconsistent hex shorthand in the hardware trial. After testing duplicate RGB fields, the user chose native settings with defaults that cannot be abbreviated. Custom colours use Bitwig’s formatting. A custom UI adds work that Bitwig’s native control already covers.

## Verification

Check preference updates and cache invalidation without parameter edits, scope and track changes, reconnects, fixed output scaling and About transitions. Check the actual preferences UI, brightness and track colour following on the E16. Keep hardware verification status explicit in the documentation.
