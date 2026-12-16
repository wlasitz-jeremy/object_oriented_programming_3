package exceptions;

/**
 * Thrown when a traversal option is missing or is not one of the supported
 * choices.
 */
public class InvalidTraverseTypeException extends Exception {

	/**
	 * Unique identifier for serialization.
	 */
	private static final long serialVersionUID = 2335361885384000918L;

	/**
	 * Creates an exception with a message describing the invalid traversal type.
	 *
	 * @param message the explanation to provide to the caller
	 */
	public InvalidTraverseTypeException(String message) {
		super(message);
	}
}
