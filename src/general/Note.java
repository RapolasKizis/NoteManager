package general;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import exceptions.InvalidArgumentException;

/**
 * Abstract base class for all note types in the note management system.
 *
 * <p>Provides common fields shared by every note: title, content,
 * priority level, creation date, and a class-level counter.
 * Implements {@link Modifiable} for editing support,
 * {@link Comparable} for priority-based sorting,
 * and {@link Serializable} for file persistence.</p>
 *
 * <p>Concrete subclasses (e.g., {@code Meeting}, {@code Task}) extend
 * this class and add type-specific fields.</p>
 */
public abstract class Note implements Modifiable, Comparable<Note>, Serializable {
    private static final long serialVersionUID = 1L;

    /** Date formatter used when displaying note creation dates. */
    protected static final DateTimeFormatter NOTEFORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /** Tracks the total number of {@code Note} objects created. */
    private static int noteCount = 0;

    /** The note's title. */
    protected String title;

    /** The note's body text. */
    protected String content;

    /** Higher values indicate higher importance (default: 0). */
    private int priorityLevel;

    /** The exact moment this note was instantiated. */
    private LocalDateTime creationDate;

    /**
     * Creates a note with the default title {@code "New note"} and empty content.
     *
     * @throws InvalidArgumentException never thrown here, but declared for subclass compatibility
     */
    public Note() throws InvalidArgumentException {
        this("New note");
    }

    /**
     * Creates a note with the given title and empty content.
     *
     * @param title the note title; must not be null or empty
     * @throws InvalidArgumentException if the title is null or empty
     */
    public Note(String title) throws InvalidArgumentException {
        this(title, "");
    }

    /**
     * Creates a note with the given title and content.
     * Increments the global note counter.
     *
     * @param title   the note title; must not be null or empty
     * @param content the note body text
     * @throws InvalidArgumentException if the title is null or empty
     */
    public Note(String title, String content) throws InvalidArgumentException {
        setTitle(title);
        setContent(content);
        ++noteCount;
        priorityLevel = 0;
        creationDate = LocalDateTime.now();
    }

    /**
     * Returns the total number of {@code Note} objects created since the program started.
     *
     * @return total note count
     */
    public static final int getNoteCount() { return noteCount; }

    /**
     * Returns this note's title.
     *
     * @return the title
     */
    public String getTitle() { return title; }

    /**
     * Returns this note's content.
     *
     * @return the content
     */
    public String getContent() { return content; }

    /**
     * Returns this note's priority level.
     *
     * @return priority level (0 = lowest)
     */
    public int getPriorityLevel() { return priorityLevel; }

    /**
     * Sets the note's title.
     *
     * @param title the new title; must not be null or empty
     * @throws InvalidArgumentException if the title is null or empty
     */
    public void setTitle(String title) throws InvalidArgumentException {
        if (title == null || title.isEmpty())
            throw new InvalidArgumentException("Error: The title cannot be empty");
        this.title = title;
    }

    /**
     * Sets the note's content.
     *
     * @param content the new content
     */
    public void setContent(String content) { this.content = content; }

    /**
     * Returns the date and time this note was created.
     * This value is set once at construction and cannot be changed.
     *
     * @return the creation timestamp
     */
    public final LocalDateTime getCreationDate() { return creationDate; }

    /**
     * Increases this note's priority level by one.
     */
    public void raisePriority() {
        priorityLevel++;
    }

    /**
     * Compares this note to another by priority level.
     * Used by {@code Collections.sort()} to order notes from lowest to highest priority.
     *
     * @param other the note to compare against
     * @return positive if this note has higher priority, zero if equal, negative if lower
     */
    @Override
    public int compareTo(Note other) {
        if (this.priorityLevel > other.priorityLevel) return 1;
        if (this.priorityLevel == other.priorityLevel) return 0;
        else return -1;
    }

    /**
     * Modifies the note's title only.
     *
     * @param title the new title
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public void modifyNote(String title) throws InvalidArgumentException {
        setTitle(title);
    }

    /**
     * Modifies the note's title and content.
     * Prefixes the content with {@code "Note: "}.
     *
     * @param title   the new title
     * @param content the new content
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public void modifyNote(String title, String content) throws InvalidArgumentException {
        setTitle(title);
        setContent("Note: " + content);
    }
}
