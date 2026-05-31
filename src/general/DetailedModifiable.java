package general;

import exceptions.InvalidArgumentException;

/**
 * Extends {@link Modifiable} with support for a third detail field.
 * Implemented by note types that carry an extra piece of information
 * beyond title and content (e.g., a meeting location).
 */
public interface DetailedModifiable extends Modifiable {

    /**
     * Modifies the note's title, content, and an additional detail.
     *
     * @param title   the new title; must not be null or empty
     * @param content the new content
     * @param detail  the type-specific detail (e.g., location for a meeting)
     * @throws InvalidArgumentException if the title is null or empty
     */
    public void modifyNote(String title, String content, String detail) throws InvalidArgumentException;
}
