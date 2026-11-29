# Project and track remote navigation

## Agreed interaction

Remotes mode uses knob 14 to navigate Project, Track, then the selected track’s devices in order. Project and Track appear independently when they contain assigned remote controls. Empty scopes are skipped across all their pages. Knob 13 selects a page within the current target. Knobs 1–8 edit its controls. Overview headings show Remotes - Project, Remotes - Track, or Remotes - device name. Page navigation briefly displays the page name.

## API investigation

The pinned API 25 JAR exposes Track.createCursorRemoteControlsPage and Project.getRootTrackGroup. These provide candidate entry points for track remotes and project remotes respectively. The existing adapter binds only device remotes. CursorRemoteControlsPage exposes pageCount, pageNames and selectedPageIndex, but its visible parameters describe the current page. The installed Track Javadoc explicitly documents the named three-argument createCursorRemoteControlsPage overload as independent of the page selected in the user interface. An additional named cursor can therefore inspect pages asynchronously without moving the user’s visible page. Observe each page’s eight parameter existence values after its index and bindings settle, then retain whether any assignment exists. Callback ordering and settling require hardware validation. Project remotes remain a root-group candidate pending that validation.

## Required validation

Verify root-group remote semantics against Bitwig’s Javadoc. Determine a supported way to detect assigned controls across pages. Exercise empty scopes, assignment on a later page, track changes, device mouse selection, removal of the active target, and edits arriving from Bitwig. Hardware validation must confirm target, parameter edits, and ring feedback agree.

## Status

The 0.0.60 probe confirmed both scope bindings and later-page assignment detection. Local build 0.0.61 implements navigation and editing for E16 testing.

## Implementation direction

Use separate named inspection cursors for track and root-group availability, while keeping editing cursors linked to user selection. Invalidate cached availability on track identity and page-list changes. Inspect asynchronously and avoid drawing or editing parameters from a previous target while bindings are changing. A project/track assignment created after startup must update navigation availability. Before integrating navigation, validate root-group project remotes and inspection callback ordering with an isolated hardware probe.

## Navigation and feedback

An anticlockwise step from the first device reaches Track if populated, otherwise Project if populated. Clockwise retraces those stops. Navigation stops at either end. Devices retain their existing order and remain reachable even with no device remote assignments. Project and Track can be used on a track with no devices.

Proposed selection rule: entering a scope restores its selected page, including an empty selected page when another page has assignments. A mouse selection of another device returns control to that device. When the active scope disappears, prefer the selected device, then the nearest available scope. With no target, show Controls with empty slots. Knob 14’s ring reflects the position among available targets. Display, edit binding and rings all use the same resolved target.
