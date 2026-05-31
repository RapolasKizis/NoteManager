# Note Manager — Project Description

## Purpose

Note Manager is a command-line Java application for creating, managing, and persisting notes. It supports two note types — **Meetings** (with a location and attendee list) and **Tasks** (with a deadline) — and saves them to disk across sessions.

---

## Running the Program

Requires Java 11 or later.

```
java -jar NoteManager.jar
```

The program reads commands from standard input.

---

## Functionality

| Command      | Description                                              |
|--------------|----------------------------------------------------------|
| `/help`      | Lists all available commands                             |
| `/help add`  | Shows the input format for adding notes                  |
| `/add`       | Prompts for note details and adds a note to the list     |
| `/list`      | Prints all notes                                         |
| `/save`      | Serialises the note list to `notesData.dat`              |
| `/load`      | Deserialises notes from `notesData.dat`                  |
| `/exit`      | Exits with a warning if there are unsaved changes        |
| `/exit f`    | Force-exits without warning                              |

### Adding a Meeting

```
Meeting [; location [; title [; content]]]
```

Examples:
```
Meeting
Meeting; Conference room B
Meeting; Conference room B; Sprint review
Meeting; Conference room B; Sprint review; Discuss progress
```

### Adding a Task

```
Task; year; month; day; hour; minute [; title [; content]]
```

Examples:
```
Task; 2026; 6; 15; 9; 0
Task; 2026; 6; 15; 9; 0; Submit report
Task; 2026; 6; 15; 9; 0; Submit report; Final version
```

---

## Main Classes

| Class / Interface       | Package      | Role                                                                 |
|-------------------------|--------------|----------------------------------------------------------------------|
| `Modifiable`            | `general`    | Interface: basic note editing (title, content)                       |
| `DetailedModifiable`    | `general`    | Interface: extends `Modifiable` with a third field (e.g. location)   |
| `Note`                  | `general`    | Abstract base class: title, content, priority, creation date         |
| `Meeting`               | `notes`      | Concrete note with location and attendee list                        |
| `Task`                  | `notes`      | Concrete note with a due date                                        |
| `NoteCreator`           | `factories`  | Abstract factory base class                                          |
| `MeetingCreator`        | `factories`  | Factory for `Meeting` objects                                        |
| `TaskCreator`           | `factories`  | Factory for `Task` objects                                           |
| `InvalidArgumentException` | `exceptions` | Thrown for invalid field values (null title, past date, etc.)    |
| `InvalidAttendeeException` | `exceptions` | Thrown when removing an attendee not in the list                 |
| `Main`                  | `main`       | Entry point; command-line interface and I/O loop                     |

---

## Class Diagram

```
<<interface>>               <<interface>>
Modifiable                  Comparable<Note>
  + modifyNote(title)
  + modifyNote(title,content)
       ^                          ^
       |                          |
<<interface>>                     |
DetailedModifiable                |
  + modifyNote(title,content,     |
               detail)            |
       ^                          |
       |                          |
  [abstract] Note  <--------------+      (implements Serializable)
       ^
       |
      Note  (concrete, see package general)
     /    \
Meeting   Task
(notes)  (notes)


NoteCreator  (abstract, factories)
  + createNote() : Note          <- Factory Method
  + createAndPrint() : Note      <- Template Method
       ^
      / \
MeetingCreator  TaskCreator
```

---

## Design Patterns Used

### 1. Factory Method (`factories` package)

`NoteCreator` declares the abstract method `createNote()`. Subclasses `MeetingCreator` and `TaskCreator` each implement it to instantiate the correct `Note` subtype. `Main` only ever talks to the `NoteCreator` interface — it does not call `new Meeting(...)` or `new Task(...)` directly after the factory is chosen.

### 2. Template Method (`NoteCreator.createAndPrint()`)

`createAndPrint()` defines the algorithm: *create a note, then print a confirmation*. The creation step is delegated to `createNote()`, which subclasses fill in. The printing step is fixed in the base class.

### 3. Prototype (`Meeting.clone()`)

`Meeting` implements `Cloneable` and overrides `clone()`, allowing an existing meeting to be copied without going through a constructor. Currently a shallow copy; the deep-copy line is present but commented out.

---

## Java Collections Used

- `ArrayList<Note>` in `Main` — the primary in-memory storage for all notes, loaded and saved as a unit.
- `ArrayList<String>` in `Meeting` — the attendee list; supports ordered insertion and removal by value.

Both are from `java.util`, part of the Java Collections Framework.

---

## Extension Possibilities

- **New note types** — add a class extending `Note` (e.g. `Reminder`, `ShoppingList`) with its own `Creator`; `Main` needs only a new branch in the `add()` switch.
- **Sorting** — `Note` implements `Comparable<Note>` by priority level, so `Collections.sort(notes)` works out of the box.
- **Edit and delete commands** — `/edit <index>` and `/delete <index>` could be added using the existing `modifyNote()` methods on the `Modifiable` interface.
- **Multiple save files** — the file name is a constant; it could be made a parameter to support named note lists.
- **GUI** — the `Note` class hierarchy is fully decoupled from I/O; a Swing or JavaFX front-end could replace `Main` without touching any other class.
