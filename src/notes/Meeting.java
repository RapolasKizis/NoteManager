package notes;

import java.io.Serializable;
import java.util.ArrayList;

import exceptions.InvalidArgumentException;
import exceptions.InvalidAttendeeException;
import general.DetailedModifiable;
import general.Note;

/**
 * Represents a meeting note with a location and a list of attendees.
 *
 * <p>Extends {@link Note} and implements {@link DetailedModifiable},
 * allowing the location to be updated alongside title and content.
 * Implements {@link Cloneable} for copying meetings and
 * {@link Serializable} for file persistence.</p>
 */
public class Meeting extends Note implements DetailedModifiable, Cloneable, Serializable {
    private static final long serialVersionUID = 2L;

    /** The physical or virtual location of the meeting. */
    private String location;

    /** The list of people attending this meeting. */
    private ArrayList<String> attendees;

    /**
     * Creates a meeting with default title {@code "New meeting"} and no location.
     *
     * @throws InvalidArgumentException if the default title were invalid (does not occur)
     */
    public Meeting() throws InvalidArgumentException {
        super("New meeting", "");
        this.location = "";
        this.attendees = new ArrayList<>();
    }

    /**
     * Creates a meeting with default title and the given location.
     *
     * @param location the meeting location
     * @throws InvalidArgumentException if the default title were invalid (does not occur)
     */
    public Meeting(String location) throws InvalidArgumentException {
        super("New meeting", "");
        this.location = location;
        this.attendees = new ArrayList<>();
    }

    /**
     * Creates a meeting with the given title and location, and empty content.
     *
     * @param title    the meeting title; must not be null or empty
     * @param location the meeting location
     * @throws InvalidArgumentException if the title is null or empty
     */
    public Meeting(String title, String location) throws InvalidArgumentException {
        super(title, "");
        this.location = location;
        this.attendees = new ArrayList<>();
    }

    /**
     * Creates a meeting with all fields specified.
     *
     * @param title    the meeting title; must not be null or empty
     * @param content  the meeting description
     * @param location the meeting location
     * @throws InvalidArgumentException if the title is null or empty
     */
    public Meeting(String title, String content, String location) throws InvalidArgumentException {
        super(title, content);
        this.location = location;
        this.attendees = new ArrayList<>();
    }

    /**
     * Creates a shallow clone of this meeting.
     * The attendees list is shared with the original; to get an independent copy,
     * uncomment the deep-copy line in the method body.
     *
     * @return a clone of this meeting
     * @throws CloneNotSupportedException if cloning is not supported (does not occur)
     */
    @Override
    public Meeting clone() throws CloneNotSupportedException {
        Meeting clone = (Meeting) super.clone();
        // clone.attendees = new ArrayList<>(this.attendees); // deep copy
        return clone;
    }

    /**
     * Returns the meeting location.
     *
     * @return the location string
     */
    public String getLocation() { return location; }

    /**
     * Sets the meeting location.
     *
     * @param location the new location
     */
    public void setLocation(String location) { this.location = location; }

    /**
     * Adds an attendee to this meeting.
     *
     * @param attendee the name of the person to add
     */
    public void addAttendee(String attendee) {
        attendees.add(attendee);
    }

    /**
     * Removes an attendee from this meeting.
     *
     * @param attendee the name of the person to remove
     * @throws InvalidAttendeeException if the attendee is not in the list
     */
    public void removeAttendee(String attendee) throws InvalidAttendeeException {
        if (!attendees.contains(attendee))
            throw new InvalidAttendeeException(attendee);
        attendees.remove(attendee);
    }

    /**
     * Modifies the meeting's title, content, and location.
     *
     * @param title    the new title
     * @param content  the new content
     * @param location the new location
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public void modifyNote(String title, String content, String location) throws InvalidArgumentException {
        setTitle(title);
        setContent(content);
        setLocation(location);
    }

    /**
     * Modifies the meeting's title and content.
     * Prefixes the content with {@code "Meeting: "}.
     *
     * @param title   the new title
     * @param content the new content
     * @throws InvalidArgumentException if the title is null or empty
     */
    @Override
    public void modifyNote(String title, String content) throws InvalidArgumentException {
        setTitle(title);
        setContent("Meeting: " + content);
    }

    /**
     * Returns a formatted string representation of this meeting.
     *
     * @return title | content | creation date | location | attendees
     */
    @Override
    public String toString() {
        return getTitle() + " | " + getContent() + " | " +
               getCreationDate().format(NOTEFORMATTER) + " | " +
               getLocation() + " | " + attendees.toString();
    }
}
