package general;

import exceptions.InvalidArgumentException;

/**
 * Defines the basic contract for modifying a note's core fields.
 * All note types that support editing must implement this interface.
 *
 * <p>This interface is part of the note modification hierarchy:
 * {@code Modifiable} &larr; {@code DetailedModifiable}</p>
 */
public interface Modifiable {

    /**
     * Modifies the note's title.
     *
     * @param title the new title; must not be null or empty
     * @throws InvalidArgumentException if the title is null or empty
     */
    public void modifyNote(String title) throws InvalidArgumentException;

    /**
     * Modifies the note's title and content.
     *
     * @param title   the new title; must not be null or empty
     * @param content the new content
     * @throws InvalidArgumentException if the title is null or empty
     */
    public void modifyNote(String title, String content) throws InvalidArgumentException;
}
