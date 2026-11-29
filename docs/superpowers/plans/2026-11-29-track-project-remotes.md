# Project and Track Remote Controls Implementation Plan

Use superpowers:executing-plans for inline implementation.

**Goal** — Navigate populated project and track remotes before devices with knob 14.

**Architecture** — BitwigRemotePage owns the Bitwig page bindings. A target selection model resolves the current editing page and position. Separate inspection cursors determine availability across pages. RemoteSession uses the resolved target for display, edits and rings.

**Stack** — Java 21, Bitwig Controller API 25, the existing shell build and Java fixtures. Preserve the single extension and current MIDI routing.

**Design** — [Navigation and selection rules](../specs/2026-11-29-track-project-remotes.md).

## 1. Verify Bitwig binding behaviour

- [x] Build a temporary versioned probe in the Bitwig adapter. Bind a project inspection cursor on the root track group and a second cursor on the selected track. Log scope, track identity, selected page, slot existence and names after each index change.
- [ ] In Bitwig, give each scope a distinct assigned parameter on its second page. Leave its first page empty and visible. Scan both scopes, switch tracks during a scan, then add and remove an assignment while its page is hidden.
- [ ] Record how an assigned slot differs from an empty slot, how to detect settled values, and which callbacks reveal hidden-page changes. Confirm that inspection leaves the visible selection intact. If hidden changes produce no notification, rescan before navigation with a cancellable pass. Confirm the project binding matches the Project panel. Remove temporary logging from the feature build.

**Observed with 0.0.60-remotes-probe** — Project and Serum 2 each had an empty first page and a populated second page. Slot 1 reported existence and the assigned name (Main Vol and Filter 1 Stereo respectively). Both delayed snapshots agreed. The user saw a brief page message but no visible page switch. Removing Main Vol while inspecting page 1 produced no apparent slot callback. Revisiting page 2 confirmed its removal. Selecting Audio 2 changed the track identity, reported zero pages and cleared all eight slots, while the project identity and two-page count persisted. This checks a settled track switch. The timing of a switch during a pending scan remains unverified.

## 2. Resolve targets and availability

- [ ] Add a pure Java target-order test alongside RemoteSessionTest. Cover all four Project/Track availability combinations, zero devices, traversal in both directions, endpoint clamping and removal of the active target.
- [ ] Implement the order and fallback rules from the design. Extend BitwigRemotePage with separate editing bindings and scoped inspection state. Reject scan results from an earlier track or page list. Keep unknown availability distinct from confirmed empty.
- [ ] Exercise stale callbacks with the fixture, including changing tracks during inspection. Run sh scripts/test.sh and verify all four suites pass.

## 3. Route physical controls and feedback

- [ ] Extend RemotePage and SessionFixture with the active target name and position. In RemoteSession use that target for knob 14 navigation and its progress ring. Preserve existing turn timing.
- [ ] Bind knob 13 and knobs 1–8 to the same active editing page. Refresh labels and rings together on selection changes. Suppress writes while a new binding is pending.
- [ ] In RemoteSessionTest give each target distinct names and values. Check the edited destination, framebuffer heading and ring after each switch, including a mouse device selection and a rapid turn immediately after switching.

## 4. Build and test on the E16

- [ ] Update the extension version and metadata test. Run sh scripts/build.sh, install the generated build and confirm its version in About.
- [ ] In a scratch project navigate Project → Track → device and back. Turn knob 1 at each stop and verify the intended Bitwig parameter moves. Edit it by mouse and verify the ring follows. Turn knob 13 and verify page labels.
- [x] Remove assignments one scope at a time and confirm knob 14 skips each empty scope. Repeat with only a later page populated, then on a track with no devices. Check reconnect and track switching.
- [ ] Update README.md and PROJECT.md with verified behaviour. Record the build, firmware, Bitwig version and observations under docs/hardware-tests/.
