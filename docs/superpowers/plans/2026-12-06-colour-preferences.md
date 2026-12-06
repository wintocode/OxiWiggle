# Colour preferences implementation plan

Implement the approved colour preferences design inline.

- Add a shared colour model with six defaults and global brightness.
- Bind native Bitwig colour preferences and Mixer track-colour following.
- Expose observed track colours and Remote scope through the existing adapters.
- Apply colours at output, invalidate affected caches, and retain status colours.
- Keep About branding on first press and a live palette on second press.
- Build and run existing regression checks, update expected colour frames, document hardware checks and install the local trial.
