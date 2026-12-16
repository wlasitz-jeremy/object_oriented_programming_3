package exceptions;

/**
 * Thrown when a log file or saved repository contains invalid or unreadable
 * data.
 */
public class InvalidFileDataException extends Exception {
	/**
	 * Unique identifier for serialization.
	 */
	private static final long serialVersionUID = -2086244739516341885L;

	/**
	 * Creates an exception with a message describing the invalid data.
	 * 
	 * @param message The message describing the exception.
	 */
	public InvalidFileDataException(String message) {
		super(message);
	}

}
