# FocusForge v1.4.0

A Java 17 + Swing productivity application backed by SQLite.

## Run

```bash
mvn clean compile
mvn exec:java
```

The SQLite database (`focusforge.db`) is created in the project working directory. Back it up before testing a new version.

## v1.2 updates

### Focus Timer
- **Refresh Courses & Tasks** reloads course/task choices from SQLite after planner changes. Refresh is blocked while a focus session is active so its linked selections cannot change mid-session.
- Timer completion plays a system beep notification.
- Completed sessions are saved with course and task references, rewards are awarded, associated tasks are marked completed, badges are evaluated, and all open panels are refreshed.
- Cancelled sessions are not saved as completed and do not complete their associated task.

### Course and task management
- Add, rename and delete courses, including courses with no tasks.
- Add, edit and delete tasks.
- Set and edit deadlines, estimated duration and Low/Medium/High priority.
- Change task status with the Pending/Completed dropdown and save changes.
- Changes are persisted in SQLite. Existing databases are upgraded with a `priority` column automatically.

### Theme Shop
- Forest Green is included by default.
- Meadow, Night Grove and Sunrise can be purchased with Focus Coins.
- Purchases and the active theme are stored in SQLite. Restart the app after applying a theme so the full interface palette is reloaded.
- The GUI uses a Forest-inspired green, cream and natural palette. It is an original adaptation, not a pixel-for-pixel copy of Forest's proprietary interface or assets.

### Streaks and badges
- Consecutive study days are calculated from completed session dates.
- First Session, 5 Sessions, 20 Sessions, 3-Day Streak and 7-Day Streak badges unlock automatically and persist in SQLite.
- Clearing history does not remove lifetime rewards, unlocked themes or badges.

## Data notes
- Dashboard/History clear-history actions remove session records only.
- Planner reset removes courses and tasks only.
- Lifetime XP, Focus Coins, unlocked themes and achievements are stored separately and are not removed by those actions.

## v1.3 visual preferences
- Forest-inspired green gradient surfaces are used for the dashboard hero and focus timer.
- Analytics bars now use the active green theme instead of purple.
- Use **Settings** in the top header to toggle Dark mode, Minimalistic mode, distraction notifications, and the app-switch buzzer.
- Preferences are stored in SQLite (`user_settings`) and survive application restarts. Existing databases are upgraded automatically.
- During an active focus session, FocusForge detects when its main window loses focus. Depending on Settings, it plays a system beep and/or sends a desktop tray notification. This is a focus-loss warning, not a system-wide app blocker; exact foreground-app monitoring and blocking vary by operating system and are intentionally not attempted.


## v1.4 interface and focus reminders
- The header Settings control is now a compact gear-only button aligned to the far right.
- The sidebar brand now displays the complete name, **FOCUS FORGE**.
- Dashboard statistic cards use distinct green gradients that adapt to Light and Dark modes.
- Analytics has a separated summary surface, green gradient chart bars, and a softly graded chart background.
- Button hover transitions now switch to a contrasting text colour as well as a lighter/darker background, preventing labels from disappearing.
- Theme changes reapply the main workspace, sidebar and content backgrounds immediately.
- During an active session, switching away from either the main FocusForge window or the floating mini timer triggers the configured buzzer and/or a desktop tray notification with the message **COME BACK 🌱 — Your focus is waiting! Come back and finish what you started.**
- Notifications are rate-limited to one alert every 15 seconds to avoid repeated pop-ups. If the system tray is unavailable, FocusForge displays an in-app toast instead. OS notification permissions and tray support can still affect whether native desktop notifications appear.


## FocusForge v1.5 UI and focus-alert update

This release keeps the existing Java 17 / Swing application architecture and adds:
- Full `FOCUS FORGE` sidebar branding with the `DEEP WORK, MADE SIMPLE` subtitle.
- A workspace-wide sage-to-forest gradient in Light Mode and deep-evergreen-to-forest gradient in Dark Mode.
- Theme-aware combo-box arrows, popup menu surfaces, selection colors, and table styling.
- Alternating green-tinted Course & Tasks and History & Themes table rows, with theme-matched selection and borders.
- Focus-loss handling attached to both the main window and floating timer so switching away while the mini timer is active is detected.
- A 15-second distraction-alert cooldown and the updated `FOCUS FORGE 🌱` / `COME BACK!` reminder copy.

Desktop notifications depend on operating-system notification settings and Java's system-tray support. If a system tray is unavailable, FocusForge shows an in-app reminder instead. Enable notification and buzzer preferences in Settings, and grant OS notification permission where prompted.

## v1.5.1 visual separation and macOS alert refinements
- The workspace gradient remains the application background; each main screen now has its own contrasting theme-aware surface (Dashboard, Focus Timer, Courses & Tasks, Analytics, and History & Themes).
- The Dashboard welcome panel now uses theme-aware text colors and a bordered surface so **YOUR PERSONAL STUDY SPACE** and **Make today count.** remain readable in Light and Dark modes.
- Focus Timer uses a separate forest-green panel gradient rather than reusing the full-workspace gradient.
- The app-switch check waits briefly for macOS/Windows to finish updating the active window before deciding that focus has left FocusForge.
- The app-switch buzzer now plays a bundled short WAV alert, with the system beep retained as a fallback.
- On macOS, distraction reminders are sent through `osascript`'s native Notification Center command; other platforms retain the Java system-tray notification path and in-app fallback.
- The 15-second alert cooldown remains in place. Buzzer and notification preferences must both be enabled in the FocusForge Settings menu.

On macOS, allow notifications for the notification sender shown in **System Settings → Notifications** after the first reminder appears. If macOS does not show a sender entry, run one active focus session, switch to another app, and check Notifications again. Sound playback is independent of notification permission; check the Mac output device and alert volume if the buzzer is still inaudible.
