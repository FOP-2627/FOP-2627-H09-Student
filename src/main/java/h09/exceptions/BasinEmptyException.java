package h09.exceptions;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * This exception indicates that a {@link h09.Basin} is empty or does not hold enough water to perform the task.
 */
@DoNotTouch
public class BasinEmptyException extends BasinException {

    /**
     * Constructs a new {@link BasinEmptyException}.
     *
     * @param message the detail message
     */
    public BasinEmptyException(String message) {
        super(message);
    }
}
