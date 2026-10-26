package h09.exceptions;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Common superclass of {@link h09.Basin}-related exceptions.
 */
@DoNotTouch
public class BasinException extends RuntimeException {

    /**
     * Constructs a new {@link BasinException}.
     *
     * @param message the detail message
     */
    public BasinException(String message) {
        super(message);
    }
}
