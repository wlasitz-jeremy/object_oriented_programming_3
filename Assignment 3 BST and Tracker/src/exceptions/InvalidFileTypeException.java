package exceptions;

/**
 * Thrown when an input log file has an unsupported type or extension.
 */
public class InvalidFileTypeException extends Exception {
	/**
	 * Unique identifier for serialization.
	 */
	private static final long serialVersionUID = -3123023625228523113L;

	/**
	 * Creates the standard invalid-file-type exception.
	 */
	public InvalidFileTypeException() {
		super("Invalid file type or name, file name or type is incorrect or missing. Please provide a valid one.");
	}

}
