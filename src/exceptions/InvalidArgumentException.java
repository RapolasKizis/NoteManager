package exceptions;

import java.time.LocalDateTime;

/**
 * Thrown when a method receives an argument that violates its contract
 * (e.g., a null or empty title, a past due date).
 *
 * <p>Each instance records the exact date and time it was created,
 * which can be useful for logging and debugging.</p>
 */
public class InvalidArgumentException extends Exception {

    /** The date and time this exception was created. */
    private LocalDateTime exceptionDate;

    /**
     * Constructs an exception with a generic error message.
     */
    public InvalidArgumentException() {
        super("Error: Invalid argument");
        this.exceptionDate = LocalDateTime.now();
    }

    /**
     * Constructs an exception with the given message.
     *
     * @param message a description of what went wrong
     */
    public InvalidArgumentException(String message) {
        super(message);
        this.exceptionDate = LocalDateTime.now();
    }

    /**
     * Returns the date and time this exception was created.
     *
     * @return creation timestamp
     */
    public LocalDateTime getExceptionDate() { return exceptionDate; }
}
