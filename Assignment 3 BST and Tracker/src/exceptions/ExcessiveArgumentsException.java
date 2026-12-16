package exceptions;

/**
 * Thrown when the user supplies more command-line arguments than the
 * application accepts.
 */
public class ExcessiveArgumentsException extends Exception {

	/**
	 * Unique identifier for serialization.
	 */
	private static final long serialVersionUID = 5494919064984340329L;

	/**
	 * Creates an exception with a message describing the excessive arguments.
	 * 
	 * @param message the explanation to provide to the caller
	 */
	public ExcessiveArgumentsException(String message) {
		super(message);
	}

}
