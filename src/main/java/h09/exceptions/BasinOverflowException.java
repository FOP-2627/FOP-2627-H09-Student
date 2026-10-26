package h09.exceptions;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * This exception indicates that a {@link h09.Basin} is full or holds too much water to perform the task.
 */
@DoNotTouch
public class BasinOverflowException extends BasinException {

    /**
     * Constructs a new {@link BasinOverflowException}.
     *
     * @param message the detail message
     */
    public BasinOverflowException(String message) {
        super(message);
    }
}
