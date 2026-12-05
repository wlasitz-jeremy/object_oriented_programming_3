package application;

import exceptions.ExcessiveArgumentsException;
import exceptions.InsufficientArgumentsException;
import exceptions.InvalidArgumentException;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;

/**
 * Stores the input file path supplied to the parser application.
 */
public class CommandLineArgs {

	private String fileName;

	/**
	 * Creates an options object; use {@link #parse(String[])} to populate it.
	 */
	private CommandLineArgs() {
	}

	/**
	 * Returns the path of the input file.
	 *
	 * @return the input file path
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * Checks the argument count and stores the supplied input path. This method
	 * does not validate the file extension or read the file contents.
	 *
	 * @param args the command-line arguments supplied by the user
	 * @return parsed options containing the input file path
	 * @throws InsufficientArgumentsException if no input path is provided
	 * @throws ExcessiveArgumentsException    if more than one argument is provided
	 * @throws InvalidFileTypeException       declared by this method but not thrown
	 *                                        by its current implementation
	 * @throws InvalidFileDataException       declared by this method but not thrown
	 *                                        by its current implementation
	 * @throws InvalidArgumentException       declared by this method but not thrown
	 *                                        by its current implementation
	 */
	public static CommandLineArgs parse(String[] args) throws InsufficientArgumentsException,
			ExcessiveArgumentsException, InvalidFileTypeException, InvalidFileDataException, InvalidArgumentException {

		CommandLineArgs result = new CommandLineArgs();

		if (args == null || args.length == 0) {
			throw new InsufficientArgumentsException("No arguments provided, (file_name/path) is required.");
		}

		if (args.length > 1) {
			throw new ExcessiveArgumentsException(
					"Excessive arguments have been provided, (file_name/path) is the only one allowed.");
		}

		for (String argument : args) {

			String value = argument.trim();

			result.fileName = value;
		}
		return result;
	}
}
