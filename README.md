````markdown
# Scrum Simulator

A Java-based Scrum Simulator application developed to model and manage Scrum project activities such as simulations, user stories, sprints, roles, blockers, and solutions through a desktop GUI.

The project is built using **Java 21**, **Gradle**, and **Java Swing**, with additional support for JSON-based simulation data, unit testing, code quality checks, and static analysis.

---

## Project Overview

Scrum Simulator is a desktop application designed to simulate basic Scrum project management workflows. It allows users to create and manage user stories, organize them into sprints, assign Scrum roles, track blockers, and update user story states.

The application provides a GUI-based interface using Java Swing and follows object-oriented programming principles with separate packages for core models, implementation classes, UI panels, widgets, state management, and utilities.

---

## Features

- Create and manage Scrum simulations
- Create, edit, and view user stories
- Assign story points and business value to user stories
- Create and manage sprints
- Add user stories to sprints
- Track user story status
- Add blockers to user stories
- Add solutions for blockers
- Manage Scrum roles such as Scrum Master, Product Owner, and Developer
- Select simulation roles through the UI
- Store and read simulation data using JSON
- Desktop GUI using Java Swing
- Unit testing with JUnit
- Code quality checks using Checkstyle
- Static analysis using SpotBugs

---

## Tech Stack

- Java 21
- Java Swing
- Gradle 8.10.1
- JUnit 5
- JSON
- FlatLaf
- Checkstyle
- SpotBugs
- JaCoCo

---

## Project Structure

```text
ser515-RCB/
│
├── src/
│   ├── main/
│   │   ├── java/com/groupesan/project/java/scrumsimulator/mainpackage/
│   │   │   ├── StartSimulator.java
│   │   │   ├── core/
│   │   │   ├── impl/
│   │   │   ├── state/
│   │   │   ├── ui/
│   │   │   │   ├── dialogs/
│   │   │   │   ├── panels/
│   │   │   │   ├── utils/
│   │   │   │   └── widgets/
│   │   │   └── utils/
│   │   │
│   │   └── resources/
│   │       └── simulation.JSON
│   │
│   └── test/
│       └── java/
│
├── config/
│   ├── checkstyle/
│   └── spotbugs/
│
├── docs/
│   └── project/
│       └── Quality_Policy.md
│
├── gradle/
├── build.gradle
├── gradlew
├── gradlew.bat
└── README.md
````

---

## Main Modules

### Core

Contains base Scrum-related classes and interfaces such as:

* User
* Player
* Teacher
* ScrumObject
* ScrumRole
* Simulation
* ScrumIdentifier

### Implementation

Contains main Scrum entities and stores such as:

* UserStory
* Sprint
* ScrumMaster
* ProductOwner
* Developer
* RoleStore
* SprintStore
* UserStoryStore
* BlockerStore
* SolutionStore

### State Management

Handles user story and simulation state behavior, including:

* UserStorySelectedState
* UserStoryUnselectedState
* UserStoryCompletedState
* UserStoryDeletedState
* SimulationStateManager
* UserStoryStateManager

### UI

Contains the Java Swing user interface, including:

* Main app window
* Simulation panels
* Sprint forms
* User story forms
* Role selection panels
* Dialogs
* Reusable widgets

### Testing

Includes JUnit test cases for core classes, implementation logic, state behavior, and selected UI panels.

---

## Requirements

Before running the project, make sure you have:

* Java JDK 21
* Gradle 8.10.1 or project Gradle wrapper
* VS Code, IntelliJ IDEA, Eclipse, or any Java-supported IDE

You do not need to install Gradle separately if you use the included Gradle wrapper.

---

## How to Build and Run

### 1. Clone the Repository

```bash
git clone <your-repository-url>
```

```bash
cd project
```

---

## Build the Project

### Windows / Command Prompt / PowerShell

```bash
.\gradlew.bat build
```

### macOS / Linux / Git Bash / WSL

```bash
./gradlew build
```

---

## Run the Project

### Windows / Command Prompt / PowerShell

```bash
.\gradlew.bat run
```

### macOS / Linux / Git Bash / WSL

```bash
./gradlew run
```

The Scrum Simulator desktop application will open.

---

## Clean the Project

To remove build artifacts, run:

### Windows / Command Prompt / PowerShell

```bash
.\gradlew.bat clean
```

### macOS / Linux / Git Bash / WSL

```bash
./gradlew clean
```

---

## Run Tests

To execute the test suite, run:

### Windows

```bash
.\gradlew.bat test
```

### macOS / Linux

```bash
./gradlew test
```

---

## Code Quality Checks

### Run Checkstyle

```bash
./gradlew checkstyleMain
```

On Windows:

```bash
.\gradlew.bat checkstyleMain
```

### Run SpotBugs

```bash
./gradlew spotbugsMain
```

On Windows:

```bash
.\gradlew.bat spotbugsMain
```

---

## Data File

The project includes a JSON resource file:

```text
src/main/resources/simulation.JSON
```

This file stores sample simulation data such as:

* Simulation name
* Simulation ID
* Status
* Number of sprints
* Users
* Events
* Sprints

---

## Usage

1. Run the application using Gradle.
2. Open the Scrum Simulator desktop window.
3. Create or view simulations.
4. Create user stories with name, description, story points, and business value.
5. Create sprints and assign user stories.
6. Update user story status.
7. Add blockers and solutions.
8. Select or switch Scrum roles.
9. Use the GUI panels to manage Scrum workflow activities.

---

## Future Enhancements

* Add persistent database storage
* Improve JSON save/load functionality
* Add authentication for different Scrum roles
* Add sprint burndown charts
* Add drag-and-drop backlog planning
* Add better dashboard analytics
* Add export reports as PDF or CSV
* Improve UI design and navigation
* Add cloud-based project storage
* Add integration with Jira or GitHub Issues

---

## Project Purpose

This project was developed as a software engineering course project to practice object-oriented design, Java GUI development, Scrum workflow modeling, testing, and code quality practices.

---

## Author

**Harshith Basavaraju**

GitHub: [Harshith-123](https://github.com/Harshith-123)

---

