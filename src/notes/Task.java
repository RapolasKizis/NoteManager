package notes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.Serializable;

import exceptions.InvalidArgumentException;
import general.Note;

/**
 * Represents a task note with a due date (deadline).
 *
 * <p>Extends {@link Note} with a {@code dueDate} field.
 * The due date must always be in the future at the time it is set.
 * Implements {@link Serializable} for file persistence.</p>
 */
public class Task extends Note implements Serializable {
    private static final long serialVersionUID = 3L;

    /** Formatter used when displaying the due date. */
    private static final DateTimeFormatter DEADLINEFORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /** The deadline for completing this task. */
    private LocalDateTime dueDate;

    /**
     * Creates a task with default title {@code "New deadline"} and the given due date.
     *
     * @param dueDate the deadline; must not be null or in the past
     * @throws InvalidArgumentException if dueDate is null or in the past
     */
    public Task(LocalDateTime dueDate) throws InvalidArgumentException {
        this("New deadline", "", dueDate);
    }

    /**
     * Creates a task with the given title and due date, and empty content.
     *
     * @param title   the task title; must not be null or empty
     * @param dueDate the deadline; must not be null or in the past
     * @throws InvalidArgumentException if the title is invalid or dueDate is null/past
     */
    public Task(String title, LocalDateTime dueDate) throws InvalidArgumentException {
        this(title, "", dueDate);
    }

    /**
     * Creates a task with all fields specified.
     *
     * @param title   the task title; must not be null or empty
     * @param content the task description
     * @param dueDate the deadline; must not be null or in the past
     * @throws InvalidArgumentException if the title is invalid or dueDate is null/past
     */
    public Task(String title, String content, LocalDateTime dueDate) throws InvalidArgumentException {
        super(title, content);
        setDueDate(dueDate);
    }

    /**
     * Returns this task's due date.
     *
     * @return the deadline
     */
    public LocalDateTime getDueDate() { return dueDate; }

    /**
     * Sets the due date. The date must not be null or in the past.
     *
     * @param dueDate the new deadline
     * @throws InvalidArgumentException if dueDate is null or before the current moment
     */
    public void setDueDate(LocalDateTime dueDate) throws InvalidArgumentException {
        if (dueDate == null)
            throw new InvalidArgumentException("Error: The deadline must be a proper date");
        if (dueDate.isBefore(LocalDateTime.now()))
            throw new InvalidArgumentException("Error: Cannot set the deadline to the past date");
        this.dueDate = dueDate;
    }

    /**
     * Extends the due date by the given number of days.
     *
     * @param days the number of days to add; must be at least 1
     * @throws InvalidArgumentException if days is less than 1
     */
    public void extendDueDate(int days) throws InvalidArgumentException {
        if (days < 1)
            throw new InvalidArgumentException(
                "Error: The deadline can only be extended by a positive number of days");
        dueDate = dueDate.plusDays(days);
    }

    /**
     * Modifies the task's title and content.
     * Prefixes the content with {@code "Deadline: "}.
     *
     * @param title   the new title
     * @param content the new content
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public void modifyNote(String title, String content) throws InvalidArgumentException {
        setTitle(title);
        setContent("Deadline: " + content);
    }

    /**
     * Returns a formatted string representation of this task.
     *
     * @return title | content | creation date | due date
     */
    @Override
    public String toString() {
        return getTitle() + " | " + getContent() + " | " +
               getCreationDate().format(NOTEFORMATTER) + " | " +
               getDueDate().format(DEADLINEFORMATTER);
    }
}
