package factories;

import exceptions.InvalidArgumentException;
import general.Note;

/**
 * Abstract factory for creating {@link Note} objects.
 *
 * <p>Implements the <strong>Factory Method</strong> design pattern:
 * this class defines the algorithm skeleton ({@link #createAndPrint()}),
 * while concrete subclasses ({@link MeetingCreator}, {@link TaskCreator})
 * decide which specific {@code Note} type to instantiate.</p>
 *
 * <p>It also demonstrates the <strong>Template Method</strong> pattern:
 * {@code createAndPrint()} calls the abstract {@code createNote()},
 * whose behavior is filled in by each subclass.</p>
 */
public abstract class NoteCreator {

    /**
     * Creates and returns a new {@link Note} of the appropriate subtype.
     * Each concrete subclass determines which type of note is created.
     *
     * @return the newly created note
     * @throws InvalidArgumentException if the note's fields are invalid
     */
    public abstract Note createNote() throws InvalidArgumentException;

    /**
     * Creates a note via {@link #createNote()}, prints a confirmation message,
     * and returns the note.
     *
     * <p>This is a <strong>Template Method</strong>: the creation step is
     * delegated to the subclass, while the printing step is defined here.</p>
     *
     * @return the newly created note
     * @throws InvalidArgumentException if the note's fields are invalid
     */
    public Note createAndPrint() throws InvalidArgumentException {
        Note note = createNote();
        System.out.println(note.getClass().getSimpleName() + " created: " + note.getTitle());
        return note;
    }
}
