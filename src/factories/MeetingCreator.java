package factories;

import exceptions.InvalidArgumentException;
import general.Note;
import notes.Meeting;

/**
 * Concrete factory for creating {@link Meeting} notes.
 *
 * <p>Part of the <strong>Factory Method</strong> pattern:
 * stores the construction parameters and produces a {@code Meeting}
 * when {@link #createNote()} is called.</p>
 *
 * <p>Input format expected by {@code Main}:
 * {@code Meeting [; location [; title [; content]]]}</p>
 */
public class MeetingCreator extends NoteCreator {

    /** The meeting title. */
    String title;

    /** The meeting description. */
    String content;

    /** The meeting location. */
    String location;

    /**
     * Creates a factory for a fully specified meeting.
     *
     * @param title    the meeting title
     * @param content  the meeting description
     * @param location the meeting location
     */
    public MeetingCreator(String title, String content, String location) {
        this.title = title;
        this.content = content;
        this.location = location;
    }

    /**
     * Creates a factory for a meeting with title and location, and empty content.
     *
     * @param title    the meeting title
     * @param location the meeting location
     */
    public MeetingCreator(String title, String location) {
        this(title, "", location);
    }

    /**
     * Creates a factory for a meeting with a location and default title.
     *
     * @param location the meeting location
     */
    public MeetingCreator(String location) {
        this("New meeting", "", location);
    }

    /**
     * Creates a factory for a meeting with all default values.
     */
    public MeetingCreator() {
        this("New meeting", "", "");
    }

    /**
     * Constructs and returns a new {@link Meeting} using the stored parameters.
     *
     * @return a new {@code Meeting}
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public Note createNote() throws InvalidArgumentException {
        return new Meeting(title, content, location);
    }
}
