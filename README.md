
# 🌱 FOCUS FORGE
### Deep Work, Made Simple.

**Your Personal Productivity & Study Management Application**

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven)
![SQLite](https://img.shields.io/badge/Database-SQLite-003B57?logo=sqlite)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-green)
![Version](https://img.shields.io/badge/Version-1.5.2-brightgreen)

---

## 📌 1. Introduction

**FocusForge** is a Java-based desktop productivity application designed to help students organise their academic workload, manage study sessions, minimise distractions and monitor their productivity.

It brings together focus timers, course and task management, productivity analytics, session history and a reward-based motivation system in one application.

Whether you are preparing for examinations, completing assignments or working on long-term academic projects, FocusForge provides a structured environment to help you stay organised and focused.

### ✨ Key Features

- ⏱️ **Focus Timer:** Pomodoro, Deep Focus and custom Study Sprint sessions.
- 📚 **Course & Task Management:** Organise subjects, assignments, deadlines and priorities.
- 📊 **Productivity Analytics:** Visualise daily, weekly and course-wise study activity.
- 📖 **Session History:** Track completed sessions and export records to CSV.
- 🪙 **Reward System:** Earn Focus Coins and XP through completed focus sessions.
- 🏅 **Streaks & Achievements:** Track consistency and unlock achievement badges.
- 🎨 **Theme Shop:** Unlock different visual themes using Focus Coins.
- 🔔 **Distraction Alerts:** Receive reminders when switching away from FocusForge during an active session.
- ⚙️ **Customisation:** Switch between Light Mode, Dark Mode and other interface preferences.
- 💾 **Persistent Storage:** Store application information using an SQLite database.

---

## 🖥️ 2. Understanding the Interface

FocusForge has a simple navigation layout consisting of a sidebar, a main workspace and a settings menu.

### Main Navigation Menu

| Menu Item | Purpose |
|---|---|
| Dashboard | View an overview of productivity and quick actions. |
| Focus Timer | Start and manage study sessions. |
| Courses & Tasks | Organise courses, assignments and deadlines. |
| Analytics | Analyse productivity through visual reports. |
| History & Themes | View past sessions, achievements and customise the application. |

The top-right corner contains the **Settings** icon, where users can customise the application.

The sidebar also displays the FocusForge branding and the default Student profile.

---

## 🏠 3. Dashboard

The Dashboard is the main landing page of FocusForge. It provides a quick overview of your productivity and allows you to navigate to important application features.

### Dashboard Statistics

| Statistic | Description |
|---|---|
| Completed Sessions | Total number of successfully completed focus sessions. |
| Focus Minutes | Total accumulated focus time from recorded sessions. |
| Focus Coins | Total reward coins earned through focus sessions. |
| Tasks in Planner | Number of tasks currently stored in the planner. |

### Dashboard Actions

**1. Refresh**

Reloads the dashboard statistics using the latest information stored in the database.

**2. Clear All History**

Deletes all previously recorded focus-session entries.

This action does not delete courses, tasks, lifetime XP, Focus Coins, unlocked themes or achievements.

**3. Start Focusing**

Directly navigates to the Focus Timer section.

**4. Open Planner**

Directly navigates to Courses & Tasks, allowing users to organise their academic workload.

### Dashboard Screenshot

![FocusForge Dashboard](assets/screenshots/dashboard.png)

---

## ⏱️ 4. Focus Timer

The Focus Timer is the central feature of FocusForge. It allows users to conduct structured study sessions using different timing methods.

### A. Session Types

FocusForge provides three session types:

| Session | Duration | Description |
|---|---:|---|
| Pomodoro | 25 minutes | A structured focus block based on the Pomodoro technique. |
| Deep Focus | 50 minutes | A longer, uninterrupted study session. |
| Study Sprint | Custom | Allows users to select their own study duration. |

**Pomodoro**

- Runs a 25-minute focus session.
- Allows a maximum of two pauses per session.
- Includes a configured 5-minute break duration in the session model.

**Deep Focus**

- Runs a 50-minute focus session.
- Designed for longer, uninterrupted study periods.
- Pausing is disabled in this mode.
- Includes a configured 10-minute break duration in the session model.

**Study Sprint**

- Allows users to enter a custom duration.
- The permitted duration is between 1 and 600 minutes.
- Suitable for short revision sessions or longer individual study tasks.

### B. Course Selection

Users can associate their focus sessions with a course.

- Select an existing course from the dropdown.
- Select CUSTOM to manually enter a course name.
- The selected course is recorded with the completed session.

### C. Task Selection

Users can associate a focus session with a particular task.

- Select an existing pending task from the dropdown.
- Select CUSTOM to manually enter a task title.
- The task is associated with the session when it is completed.

Only pending tasks are displayed in the existing task selector.

### D. Refresh Courses & Tasks

Reloads the latest courses and pending tasks from the SQLite database.

The timer also automatically refreshes its course and task selections periodically.

### E. Timer Controls

| Button | Function |
|---|---|
| Start | Starts the selected focus session. |
| Pause | Temporarily pauses the active session, subject to its session rules. |
| Resume | Continues a paused session. |
| Cancel | Ends the active session without recording it as completed. |

**Important:** A cancelled session is not saved as a completed session, and its associated task remains pending.

### F. Floating Mini Timer

During an active session, FocusForge displays a floating mini timer.

This allows users to monitor their remaining study time while working in another application.

### G. Distraction Alerts

FocusForge includes a distraction-reminder feature that detects when its main window or floating timer loses focus.

When enabled, the application can:

- Play a distraction buzzer.
- Display a desktop notification.
- Remind users to return to their active study session.

Notifications are rate-limited using a 15-second cooldown to prevent repeated alerts.

If native desktop notification delivery is unavailable, an in-app reminder fallback may be displayed.

**Note:** FocusForge provides focus reminders, not a system-wide application blocker. It does not prevent users from opening other applications.

### H. Session Completion

When a focus timer reaches zero:

1. The completed session is saved in SQLite.
2. Focus Coins and XP are awarded according to the reward system.
3. The associated task is automatically marked as completed, if linked to an existing task.
4. Eligible achievements are checked and unlocked.
5. A completion alert is displayed.
6. The relevant dashboard and productivity information can be refreshed.

### Focus Timer Screenshot

![FocusForge Focus Timer](assets/screenshots/focus-timer.png)

---

## 📚 5. Courses & Tasks

The Courses & Tasks section helps users organise their academic responsibilities in one place.

Users can create courses, add assignments, manage deadlines and track task completion.

### A. Add Course

Creates a new course independently, without requiring a task to be added immediately.

For example:
- Data Structures
- Object-Oriented Programming
- Mathematics
- Physics

### B. Add Course + Task

Creates a task under an existing course or automatically creates the course if it does not already exist.

The task form contains:

| Field | Description |
|---|---|
| Course Name | Subject or course associated with the task. |
| Task Title | Name of the assignment or activity. |
| Deadline | Submission date in YYYY-MM-DD format. |
| Estimate (min) | Estimated time required to complete the task. |
| Priority | Low, Medium or High. |

### C. Edit Task

Allows users to modify an existing task.

The following information can be updated:

- Task title
- Deadline
- Estimated duration
- Priority

Select a task from the table before clicking Edit Task.

### D. Delete Task

Removes the selected task from the planner after confirmation.

### E. Manage Course

A course dropdown allows users to select an existing course for course-related operations.

### F. Rename Course

Changes the name of an existing course without requiring users to recreate its tasks.

### G. Delete Course

Deletes the selected course and all its associated tasks.

A confirmation is requested before deletion.

### H. Task Status

Every task has one of the following statuses:

| Status | Meaning |
|---|---|
| Task Pending | The task has not yet been completed. |
| Task Completed | The task has been marked as completed. |

To update a task:

1. Select the desired status from the dropdown in the task table.
2. Click **Save Status**.
3. The updated status is saved in the database.

### I. Refresh Courses & Tasks

Reloads the course and task information and synchronises the planner with the Focus Timer.

### J. Reset Planner

Removes all courses and tasks from the planner after confirmation.

**Important:** Reset Planner does not delete session history, XP, Focus Coins, unlocked themes or achievements.

### Courses & Tasks Screenshot

![FocusForge Courses and Tasks](assets/screenshots/courses-tasks.png)

---

## 📊 6. Analytics

The Analytics section provides a visual representation of the user's productivity and study activity.

It helps users understand how much time they spend studying and how their workload is distributed.

### Summary Statistics

The top section displays:

- **Focus Time:** Total accumulated focus time in minutes.
- **Completed Sessions:** Total number of completed focus sessions.
- **Tasks:** Completed tasks compared with the total number of tasks.

### Available Analytical Views

FocusForge provides four analytical views:

**1. Weekly Productivity**

Displays focus time across the week, helping users understand their weekly study patterns.

**2. Daily Trend**

Displays the distribution of focus time across individual days.

**3. Course-wise Focus**

Shows how much focus time has been allocated to different courses.

This helps users understand which subjects receive the most study attention.

**4. Task Statistics**

Displays the number of completed and pending tasks, providing an overview of academic progress.

### Refresh

Reloads the summary statistics and chart information using the latest database records.

### Analytics Screenshot

![FocusForge Analytics](assets/screenshots/analytics.png)

---

## 📖 7. History & Themes

The History & Themes section combines session tracking, productivity rewards, achievements and application customisation.

### A. Session History

Displays previously completed focus sessions in a structured table.

The table contains:

| Column | Description |
|---|---|
| Type | Type of focus session completed. |
| Course | Course associated with the session. |
| Duration | Original session duration. |
| Elapsed sec | Actual elapsed focus time in seconds. |
| Efficiency % | Calculated focus efficiency. |
| Completed at | Date and time when the session was completed. |
| Task | Task associated with the session, if applicable. |

This allows users to review their previous study activity.

### B. Refresh

Reloads the session history from the database.

### C. Clear History

Deletes all recorded focus-session entries after confirmation.

This action does not delete:

- Courses and tasks.
- Lifetime XP.
- Focus Coins.
- Purchased themes.
- Unlocked achievements.

### D. Export CSV

Allows users to export their session history into a CSV file.

The exported file can be opened using spreadsheet applications such as:

- Microsoft Excel
- Google Sheets
- LibreOffice Calc

To export:

1. Click **Export CSV**.
2. Choose the desired file location.
3. Enter a filename.
4. Save the file.

### E. Theme Shop

FocusForge includes four visual themes that allow users to customise the appearance of the application.

| Theme | Cost | Description |
|---|---:|---|
| Forest Green | Free | Default green and cream theme. |
| Meadow | 80 Coins | Soft green and warm cream appearance. |
| Night Grove | 120 Coins | Dark evergreen and sage appearance. |
| Sunrise | 150 Coins | Warm amber and leaf-green appearance. |

**How to purchase and apply a theme:**

1. Open History & Themes.
2. Click Theme Shop.
3. Review your available Focus Coins.
4. Select a theme.
5. Confirm the purchase if the theme is locked.
6. The theme is unlocked and selected.
7. Restart FocusForge to apply the complete interface palette.

Purchased themes remain unlocked and can be applied again without purchasing them a second time.

### F. Streaks & Badges

FocusForge includes a reward-based achievement system to encourage consistent study habits.

The application tracks consecutive study days based on completed session dates.

Available achievements include:

| Achievement | Requirement |
|---|---|
| First Focus Session | Complete your first focus session. |
| Five Sessions | Complete five focus sessions. |
| Twenty Sessions | Complete twenty focus sessions. |
| 3-Day Streak | Maintain a three-day study streak. |
| 7-Day Streak | Maintain a seven-day study streak. |

Achievements are unlocked automatically when their requirements are met.

The Streaks & Badges button displays the current streak and achievement status.

### History & Themes Screenshot

![FocusForge History and Themes](assets/screenshots/history-themes.png)

---

## ⚙️ 8. Application Settings

The Settings menu is accessible through the gear icon in the top-right corner of the application.

It allows users to customise the appearance and distraction-reminder behaviour.

### Available Settings

**1. Dark Mode**

Switches the application between its light and dark visual appearances.

**2. Minimalistic Mode**

Provides a minimalistic interface preference.

**3. Distraction Notifications**

Enables or disables desktop notifications when FocusForge loses focus during an active session.

**4. Buzzer When Switching Apps**

Enables or disables the audio distraction alert when switching away from FocusForge during an active session.

**5. Test Notification**

Allows users to test the distraction notification feature.

### Settings Screenshot

![FocusForge Settings](assets/screenshots/settings.png)

### Important Notification Notes

Notification delivery depends on operating-system permissions and desktop notification support.

On macOS:

- Open System Settings.
- Navigate to Notifications.
- Allow notifications for the notification sender used by FocusForge, if it appears.

If native notifications are unavailable, FocusForge may use its in-app reminder fallback.

The buzzer operates independently of notification permissions. Check your system volume and audio output if sound is not audible.

---

# 💻 9. Installation & Setup Guide

This section explains how to download, configure, build and run FocusForge on a new device.

No previous Java project setup is required, but the necessary development tools must be installed.

## Step 1: Download the Project from GitHub

Open the FocusForge GitHub repository:

**Repository:** https://github.com/wmokshitagrover/FocusForge

There are two ways to download the project.

### Option A: Download ZIP

1. Open the GitHub repository.
2. Click the green **Code** button.
3. Select **Download ZIP**.
4. Wait for the download to finish.
5. Extract the downloaded ZIP file.
6. Open the extracted FocusForge folder.

### Option B: Clone Using Git

If Git is installed, open Terminal and execute:

```bash
git clone https://github.com/wmokshitagrover/FocusForge.git
```

This creates a local copy of the repository on your device.

---

## Step 2: Install Java JDK 17

FocusForge is developed using Java 17.

Download and install a Java Development Kit (JDK) 17 distribution.

Recommended download:

https://adoptium.net/

Select:

- Version: 17
- Operating System: Your device's operating system.
- Architecture: Appropriate for your processor.

Follow the installation instructions.

### Verify Java Installation

Open Terminal (macOS/Linux) or Command Prompt (Windows).

Execute:

```bash
java -version
```

Then:

```bash
javac -version
```

You should see Java version 17.

If Java is not recognised, check that the JDK installation directory is configured correctly in your system PATH.

---

## Step 3: Install Apache Maven

FocusForge uses Maven to manage dependencies and build the application.

Download Maven from:

https://maven.apache.org/download.cgi

Follow the installation instructions for your operating system.

Make sure Maven is added to your system PATH.

### Verify Maven Installation

Open a new terminal and execute:

```bash
mvn -version
```

You should see the installed Maven version and the Java version Maven is using.

Make sure Maven is using JDK 17.

---

## Step 4: Install Visual Studio Code

Download Visual Studio Code from:

https://code.visualstudio.com/

Install and launch the application.

### Recommended Extensions

Open the Extensions panel in VS Code and install:

1. **Extension Pack for Java** – Microsoft.
2. **Maven for Java** – Microsoft.

These extensions make it easier to work with Java source files and Maven projects.

---

## Step 5: Open FocusForge in VS Code

1. Launch Visual Studio Code.
2. Select **File → Open Folder**.
3. Navigate to the extracted FocusForge project directory.
4. Select the main `FocusForge` folder.
5. Click Open.
6. Wait for VS Code to recognise the Java and Maven project.

Make sure the `pom.xml` file is visible in the root directory.

The project structure should look similar to the following:

```text
FocusForge/
│
├── pom.xml
├── README.md
├── FOCUSFORGE_V1_5_2_NOTES.txt
│
└── src/
    └── main/
        ├── java/
        │   └── edu/
        │       └── focusforge/
        │           │
        │           ├── Main.java
        │           │
        │           ├── analytics/
        │           │   └── AnalyticsManager.java
        │           │
        │           ├── database/
        │           │   └── DatabaseManager.java
        │           │
        │           ├── exception/
        │           │   ├── InvalidDurationException.java
        │           │   ├── InsufficientCoinsException.java
        │           │   ├── SessionAlreadyActiveException.java
        │           │   └── StrictModeViolationException.java
        │           │
        │           ├── interfaces/
        │           │   ├── Rewardable.java
        │           │   ├── Schedulable.java
        │           │   └── Trackable.java
        │           │
        │           ├── model/
        │           │   ├── WorkSession.java
        │           │   ├── PomodoroCycle.java
        │           │   ├── DeepFocusBlock.java
        │           │   ├── StudySprint.java
        │           │   ├── Course.java
        │           │   ├── Task.java
        │           │   └── User.java
        │           │
        │           ├── policy/
        │           │   ├── DistractionPolicy.java
        │           │   ├── WarnOnlyPolicy.java
        │           │   ├── ScorePenaltyPolicy.java
        │           │   └── StrictKillPolicy.java
        │           │
        │           ├── report/
        │           │   └── CSVExporter.java
        │           │
        │           ├── reward/
        │           │   └── RewardManager.java
        │           │
        │           └── ui/
        │               ├── MainFrame.java
        │               ├── FocusCockpitPanel.java
        │               ├── PlannerPanel.java
        │               ├── AnalyticsPanel.java
        │               ├── HistoryPanel.java
        │               ├── ThemeManager.java
        │               ├── FloatingMiniWidget.java
        │               ├── HoverEffects.java
        │               ├── GradientPanel.java
        │               ├── ApplicationBackgroundPanel.java
        │               └── ThemeTableStyle.java
        │
        └── resources/
            └── sounds/
                └── focusforge-buzzer.wav
```

---

## Step 6: Build the Project

Open the integrated terminal in VS Code:

**Terminal → New Terminal**

Make sure the terminal is inside the main FocusForge directory, where `pom.xml` is located.

Execute:

```bash
mvn clean compile
```

### What happens during this step?

Maven will:

1. Read the project configuration from `pom.xml`.
2. Download the required external dependencies.
3. Compile the Java source files.
4. Check for compilation errors.

FocusForge uses the following Maven dependencies:

| Dependency | Purpose |
|---|---|
| SQLite JDBC 3.46.1.0 | Connects Java to the SQLite database. |
| FlatLaf 3.5.4 | Provides modern Swing interface styling. |

**Important:** You do not need to download SQLite JDBC or FlatLaf separately. Maven automatically manages these dependencies.

If the build completes successfully, the project is ready to run.

---

## Step 7: Run FocusForge

In the same terminal, execute:

```bash
mvn exec:java
```

Maven uses the configured main class:

```text
edu.focusforge.Main
```

The application should launch in a new desktop window.

You can now start creating courses, adding tasks and conducting focus sessions.

### First-Time Launch

During the first launch:

- The application initialises its SQLite database.
- A default Student profile is created.
- The default Forest Green theme is configured.
- The application settings are initialised.
- The Dashboard opens.

---

## Step 8: Database and Data Storage

FocusForge uses **SQLite** for persistent data storage.

The database file is:

```text
focusforge.db
```

It is automatically created in the application's working directory when the application is first launched.

### Information Stored in the Database

| Data | Purpose |
|---|---|
| Users | Stores the application user profile. |
| Courses | Stores academic courses. |
| Tasks | Stores assignments, deadlines and completion status. |
| Sessions | Stores completed focus-session records. |
| User Settings | Stores appearance and notification preferences. |
| User Themes | Stores unlocked themes. |
| Achievements | Stores unlocked badges and achievement records. |

The database ensures that information remains available when the application is closed and reopened.

### Important Backup Recommendation

The `focusforge.db` file contains important user information.

If you want to preserve your study history, courses, tasks, rewards and settings:

1. Close FocusForge.
2. Locate `focusforge.db` in the project working directory.
3. Copy the file to a safe backup location.
4. Keep the backup before replacing or testing a new project version.

Do not delete the database file unless you intentionally want to initialise a fresh application database.

---

# 🛠️ 10. Troubleshooting

The following table covers some common installation and application issues.

| Problem | Possible Solution |
|---|---|
| `java: command not found` | Install JDK 17 and configure the system PATH. |
| `javac: command not found` | Check that a JDK, rather than only a Java runtime, is installed. |
| `mvn: command not found` | Install Apache Maven and configure the PATH. |
| Maven cannot download dependencies | Check internet connectivity and retry the Maven command. |
| Project does not compile | Run `mvn clean compile` and inspect the error messages. |
| Application does not launch | Check that JDK 17 is installed and Maven is using the correct Java version. |
| Analytics displays no data | Complete at least one focus session or add planner tasks. |
| Notifications do not appear | Check operating-system notification permissions and tray support. |
| Buzzer is not audible | Check system volume, audio output and the application sound settings. |
| Theme does not fully update | Restart FocusForge after selecting the theme. |
| Previous data is missing | Check whether the original `focusforge.db` file is still present in the working directory. |

---

# 🧰 11. Technology Stack

FocusForge is developed using the following technologies:

| Technology | Application |
|---|---|
| Java 17 | Core programming language and application logic. |
| Java Swing | Desktop graphical user interface. |
| SQLite | Persistent relational database. |
| JDBC | Java database connectivity. |
| Apache Maven | Dependency management and project building. |
| FlatLaf | Modern Swing look and feel. |
| CSV | Exporting focus-session records. |

---

# 🔐 12. Important Application Notes

- FocusForge is a desktop application and requires a compatible Java environment.
- An internet connection is required initially to download Maven dependencies, but the application uses a local SQLite database for its stored information.
- Distraction alerts depend on operating-system focus events, notification support and user permissions.
- FocusForge does not block or restrict access to other applications.
- Completed focus sessions are stored in the database; cancelled sessions are not recorded as completed.
- Clearing session history does not remove lifetime rewards or unlocked achievements.
- Resetting the planner removes courses and tasks but preserves session history and reward information.
- Purchased themes and user preferences are stored persistently.

---

# 🌱 13. Final Note

FocusForge is designed to make productivity more structured, measurable and rewarding.

By combining focused study sessions, academic planning, progress analytics and a motivational reward system, it encourages users to develop consistent study habits and take control of their academic workload.

**Plan your work. Protect your focus. Track your progress.**

### FOCUS FORGE — DEEP WORK, MADE SIMPLE.

---

<p align="center">
  Made with ☕ and dedication.
  <br>
  <strong>FOCUS FORGE 🌱</strong>
</p>
