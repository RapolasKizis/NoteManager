package factories;

import java.time.LocalDateTime;

import exceptions.InvalidArgumentException;
import notes.Task;
import general.Note;

/**
 * Concrete factory for creating {@link Task} notes.
 *
 * <p>Part of the <strong>Factory Method</strong> pattern:
 * stores the construction parameters and produces a {@code Task}
 * when {@link #createNote()} is called.</p>
 *
 * <p>Input format expected by {@code Main}:
 * {@code Task; year; month; day; hour; minute [; title [; content]]}</p>
 */
public class TaskCreator extends NoteCreator {

    /** The task title. */
    String title;

    /** The task description. */
    String content;

    /** The task deadline. */
    LocalDateTime dueDate;

    /**
     * Creates a factory for a fully specified task.
     *
     * @param title   the task title
     * @param content the task description
     * @param dueDate the deadline
     */
    public TaskCreator(String title, String content, LocalDateTime dueDate) {
        this.title = title;
        this.content = content;
        this.dueDate = dueDate;
    }

    /**
     * Creates a factory for a task with title and deadline, and empty content.
     *
     * @param title   the task title
     * @param dueDate the deadline
     */
    public TaskCreator(String title, LocalDateTime dueDate) {
        this(title, "", dueDate);
    }

    /**
     * Creates a factory for a task with a deadline and default title.
     *
     * @param dueDate the deadline
     */
    public TaskCreator(LocalDateTime dueDate) {
        this("New deadline", "", dueDate);
    }

    /**
     * Constructs and returns a new {@link Task} using the stored parameters.
     *
     * @return a new {@code Task}
     * @throws InvalidArgumentException if the title is invalid or dueDate is null/past
     */
    @Override
    public Note createNote() throws InvalidArgumentException {
        return new Task(title, content, dueDate);
    }
}
