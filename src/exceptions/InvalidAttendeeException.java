package exceptions;

/**
 * Thrown when an operation references a meeting attendee
 * who is not present in the attendee list.
 *
 * <p>Extends {@link InvalidArgumentException} so callers that catch
 * the parent type still handle this case correctly.</p>
 */
public class InvalidAttendeeException extends InvalidArgumentException {

    /** The name of the attendee that was not found. */
    private String attendee;

    /**
     * Constructs an exception with a generic attendee-not-found message.
     */
    public InvalidAttendeeException() {
        super("Error: the attendee is not included in the list of attendees");
    }

    /**
     * Constructs an exception naming the missing attendee.
     *
     * @param attendee the name of the attendee that was not found
     */
    public InvalidAttendeeException(String attendee) {
        super("Error: " + attendee + " is not included in the list of attendees");
        this.attendee = attendee;
    }

    /**
     * Returns the name of the attendee that caused this exception.
     *
     * @return the attendee name, or {@code null} if the no-arg constructor was used
     */
    public String getAttendee() { return attendee; }
}
