package main;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

import exceptions.InvalidArgumentException;
import exceptions.InvalidAttendeeException;
import general.Note;
import factories.*;

/**
 * Entry point for the note management system.
 *
 * <p>Provides a command-line interface for creating, listing,
 * saving, and loading notes. Supported note types are
 * {@link notes.Meeting} and {@link notes.Task}.</p>
 *
 * <p>Notes are persisted to {@value #FILE_NAME} using Java
 * object serialization.</p>
 *
 * <h2>Available commands</h2>
 * <ul>
 *   <li>{@code /help} – list all commands</li>
 *   <li>{@code /help add} – show the format for adding notes</li>
 *   <li>{@code /add} – add a new note (prompts for details)</li>
 *   <li>{@code /list} – print all stored notes</li>
 *   <li>{@code /save} – persist notes to disk</li>
 *   <li>{@code /load} – load notes from disk</li>
 *   <li>{@code /exit} – exit (warns if there are unsaved changes)</li>
 *   <li>{@code /exit f} – force exit without warning</li>
 * </ul>
 */
public class Main {

    /** The file used for saving and loading notes. */
    private static final String FILE_NAME = "notesData.dat";

    /** The in-memory list of all notes. */
    private static ArrayList<Note> notes = new ArrayList<>();

    /** Prevents concurrent save/load operations. */
    private static volatile boolean isBusy = false;

    /** Tracks whether there are unsaved changes. */
    private static boolean unsavedChanges = false;

    /**
     * Program entry point. Starts the command loop.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Note manager started. Type /help for available commands.");

            while (true) {
                String input = scanner.nextLine().trim();
                switch (input) {
                    case "/help": {
                        printHelp();
                        break;
                    }
                    case "/help add": {
                        printHelpAdd();
                        break;
                    }
                    case "/load": {
                        load();
                        unsavedChanges = false;
                        break;
                    }
                    case "/save": {
                        save();
                        unsavedChanges = false;
                        break;
                    }
                    case "/add": {
                        try {
                            add(scanner);
                            unsavedChanges = true;
                        } catch (InvalidArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                        break;
                    }
                    case "/list": {
                        list();
                        break;
                    }
                    case "/exit": {
                        if (unsavedChanges) {
                            System.out.println("There are unsaved changes, are you sure you want to exit? Type \"yes\", if you want to proceed");
                            String temp = scanner.nextLine().trim();
                            if (temp.equals("yes")) {
                                scanner.close();
                                return;
                            }
                        } else {
                            scanner.close();
                            return;
                        }
                        break;
                    }
                    case "/exit f": {
                        scanner.close();
                        return;
                    }
                    default:
                        System.out.println("Unknown command. Type /help for available commands.");
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Prints the list of available commands.
     */
    private static void printHelp() {
        System.out.println("Available commands:");
        System.out.println("  /help        - show this help");
        System.out.println("  /help add    - show the format for adding notes");
        System.out.println("  /load        - load notes from file");
        System.out.println("  /save        - save notes to file");
        System.out.println("  /add         - add a new note");
        System.out.println("  /list        - list all notes");
        System.out.println("  /exit        - exit (warns if unsaved changes exist)");
        System.out.println("  /exit f      - force exit without warning");
    }

    /**
     * Prints the input format for the {@code /add} command.
     */
    private static void printHelpAdd() {
        System.out.println("After /add, enter one of the following on the next line:");
        System.out.println();
        System.out.println("  Meeting [; location [; title [; content]]]");
        System.out.println("    Examples:");
        System.out.println("      Meeting");
        System.out.println("      Meeting; Conference room B");
        System.out.println("      Meeting; Conference room B; Sprint review");
        System.out.println("      Meeting; Conference room B; Sprint review; Discuss progress");
        System.out.println();
        System.out.println("  Task; year; month; day; hour; minute [; title [; content]]");
        System.out.println("    Examples:");
        System.out.println("      Task; 2026; 6; 15; 9; 0");
        System.out.println("      Task; 2026; 6; 15; 9; 0; Submit report");
        System.out.println("      Task; 2026; 6; 15; 9; 0; Submit report; Final version");
    }

    /**
     * Loads notes from {@value #FILE_NAME} into memory.
     * Runs in a separate thread; the main thread waits for completion.
     */
    private static void load() {
        if (isBusy) {
            System.out.println("Saving/Loading in progress. Please wait.");
            return;
        }

        Runnable loadData = () -> {
            isBusy = true;
            System.out.println("Loading...");
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                notes = (ArrayList<Note>) ois.readObject();
            } catch (IOException e) {
                System.out.println("Error loading: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.out.println("Error loading: " + e.getMessage());
            }
            System.out.println("Done loading.");
            isBusy = false;
        };

        Thread t = new Thread(loadData);
        t.start();
        try {
            t.join();
        } catch (InterruptedException e) {
            System.out.println("Loading interrupted.");
        }
    }

    /**
     * Saves the current notes list to {@value #FILE_NAME}.
     * Runs in a separate thread; the main thread waits for completion.
     */
    private static void save() {
        if (isBusy) {
            System.out.println("Saving/Loading in progress. Please wait.");
            return;
        }

        Runnable saveData = () -> {
            isBusy = true;
            System.out.println("Saving...");
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                oos.writeObject(notes);
            } catch (IOException e) {
                System.out.println("Error saving: " + e.getMessage());
            }
            System.out.println("Done saving.");
            isBusy = false;
        };

        Thread t = new Thread(saveData);
        t.start();
        try {
            t.join();
        } catch (InterruptedException e) {
            System.out.println("Saving interrupted.");
        }
    }

    /**
     * Reads note details from the scanner and adds the new note to the list.
     *
     * <p>Expected format — see {@link #printHelpAdd()} for full details.</p>
     *
     * @param scanner the active input scanner
     * @throws InvalidArgumentException if the input format or field values are invalid
     */
    private static void add(Scanner scanner) throws InvalidArgumentException {
        String[] temp = scanner.nextLine().trim().split(";");
        NoteCreator creator = null;

        if ((temp[0].trim()).equals("Meeting")) {
            if (temp.length == 1)
                creator = new MeetingCreator();
            else if (temp.length == 2)
                creator = new MeetingCreator(temp[1].trim());
            else if (temp.length == 3)
                creator = new MeetingCreator(temp[2].trim(), temp[1].trim());
            else if (temp.length == 4)
                creator = new MeetingCreator(temp[2].trim(), temp[3].trim(), temp[1].trim());
            else
                throw new InvalidArgumentException("Error: Invalid arguments");
        } else if ((temp[0].trim()).equals("Task")) {
            try {
                if (temp.length > 5) {
                    int year   = Integer.parseInt(temp[1].trim());
                    int month  = Integer.parseInt(temp[2].trim());
                    int day    = Integer.parseInt(temp[3].trim());
                    int hour   = Integer.parseInt(temp[4].trim());
                    int minute = Integer.parseInt(temp[5].trim());
                    LocalDateTime dueDate = LocalDateTime.of(year, month, day, hour, minute);

                    if (temp.length == 6)
                        creator = new TaskCreator(dueDate);
                    else if (temp.length == 7)
                        creator = new TaskCreator(temp[6].trim(), dueDate);
                    else if (temp.length == 8)
                        creator = new TaskCreator(temp[6].trim(), temp[7].trim(), dueDate);
                    else
                        throw new InvalidArgumentException("Error: Invalid arguments");
                } else {
                    throw new InvalidArgumentException("Error: Invalid arguments");
                }
            } catch (NumberFormatException e) {
                throw new InvalidArgumentException("Error: Invalid arguments");
            }
        } else {
            throw new InvalidArgumentException("Error: the type of note does not exist.");
        }

        notes.add(creator.createNote());
    }

    /**
     * Prints all notes to standard output, or a message if none exist.
     */
    private static void list() {
        if (notes.isEmpty()) {
            System.out.println("No existing notes were found.");
            return;
        }
        for (Note note : notes) {
            System.out.println(note);
        }
    }
}
