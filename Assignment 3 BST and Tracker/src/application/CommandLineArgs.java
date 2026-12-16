package application;

import exceptions.DuplicateArgumentException;

import exceptions.ExcessiveArgumentsException;
import exceptions.InsufficientArgumentsException;
import exceptions.InvalidArgumentException;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;
import exceptions.InvalidTraverseTypeException;

/**
 * Stores the input file path, traversal type, and optional output file path
 * supplied to the parser application.
 */
public class CommandLineArgs {

	private static final String TRAVERSE_TYPE = "flo";

	private String fileName;
	private char traverseType;
	private String outPutFileName;
	
	/**
     * Creates an options object; use {@link #parse(String[])} to populate it.
     */
	public CommandLineArgs() {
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
     * Sets the path of the input file.
     *
     * @param fileName the input file path
     */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	/**
     * Returns the selected traversal type.
     *
     * @return the traversal type (f, l, or o)
     */
	public char getTraverseType() {
		return traverseType;
	}

	/**
     * Sets the traversal type.
     *
     * @param traverseType the traversal type (f, l, or o)
     */
	public void setTraverseType(char traverseType) {
		this.traverseType = traverseType;
	}

	/**
     * Returns the path of the optional output file.
     *
     * @return the output file path
     */
	public String getOutPutFileName() {
		return outPutFileName;
	}

	/**
     * Sets the path of the optional output file.
     *
     * @param outPutFileName the output file path
     */
	public void setOutPutFileName(String outPutFileName) {
		this.outPutFileName = outPutFileName;
	}

	/**
     * Checks the argument count, validates the argument flags and traversal
     * type, and stores the supplied input and optional output paths.
     * This method does not validate file extensions or read file contents.
     *
     * @param args the command-line arguments supplied by the user
     * @return parsed options containing the input file path, traversal type,
     * and optional output file path
     * @throws InsufficientArgumentsException if fewer than two arguments are provided
     * @throws ExcessiveArgumentsException if more than three arguments are provided
     * @throws InvalidFileTypeException declared by this method but not thrown
     * by its current implementation
     * @throws InvalidFileDataException declared by this method but not thrown
     * by its current implementation
     * @throws InvalidArgumentException if an invalid argument flag is provided
     * or the optional output filename is empty
     * @throws InvalidTraverseTypeException if the required traversal flag is
     * missing or an invalid traversal type is provided
     * @throws DuplicateArgumentException if the -p or -f flag is provided
     * more than once
     */
	public static CommandLineArgs parse(String[] args) throws InsufficientArgumentsException,
			ExcessiveArgumentsException, InvalidFileTypeException, InvalidFileDataException, InvalidArgumentException,
			InvalidTraverseTypeException, DuplicateArgumentException {

		CommandLineArgs result = new CommandLineArgs();

		if (args == null || args.length == 0) {
			throw new InsufficientArgumentsException(
					"No arguments provided, (input_file_name/input_path) and -p(traverse_type) are both required, with an optional argument of -f(output_file_name/output_path).");
		}

		if (args.length < 2) {
			throw new InsufficientArgumentsException(
					"Insufficient arguments provided, (input_file_name/input_path) and -p(traverse_type) are both required, with an optional argument of -f(output_file_name/output_path).");
		}

		if (args.length > 3) {
			throw new ExcessiveArgumentsException(
					"An Excessive ammount of arguments have been provided, (input_file_name/input_path) and -p(traverse_type) are the only required arguments while there is an optional arguemnt of -f(output_file_name/output_path).");
		}

		boolean hasP = false, hasF = false;

		// The input path is positional and must be the first command-line argument.
		result.setFileName(args[0].trim());

		for (int i = 1; i < args.length; i++) {

			String argument = args[i];
			// Normalize copied en/em dashes so option flags use a standard hyphen.
			String arg = argument.trim().replace('\u2013', '-').replace('\u2014', '-');

			if (arg.length() < 2 || arg.charAt(0) != '-') {
				throw new InvalidArgumentException("Invalid argument type \"" + argument
						+ "\": arguments must start with -p with an optional argument flag of -f.");
			}

			char flag = Character.toLowerCase(arg.charAt(1));
			// Everything after the two-character flag is that option's value.
			String value = arg.substring(2).trim();

			if (value.length() >= 2 && value.startsWith("\"") && value.endsWith("\"")) {
				value = value.substring(1, value.length() - 1);
			}

			switch (flag) {
			case 'p':
				if (hasP) {
					throw new DuplicateArgumentException("-p");
				}
				result.traverseType = parseChoice(value, TRAVERSE_TYPE, "-p",
						"f (inorder traversal), l (preorder traversal), o (postorder traversal).");
				hasP = true;
				break;
			case 'f':
				if (hasF) {
					throw new DuplicateArgumentException("-f");
				}

				if (value.isEmpty()) {
					throw new InvalidArgumentException(
							"Output filename empty. If choosing to have the optional flag '-f' for the output file name please provide a valid one or remove the flag.");
				}
				result.setOutPutFileName(value);
				hasF = true;
				break;
			default:
				throw new InvalidArgumentException("Invalid argument type \"" + argument
						+ "\": arguments must start with -p with an optional argument flag of -f.");
			}
		}

		if (!hasP) {
			// A traversal choice is required even when an output path is supplied.
			throw new InvalidTraverseTypeException("Missing required argument -p(traverse_type).");
		}
		return result;
	}

	/**
     * Checks whether the supplied argument contains a valid traversal choice.
     * Converts the selected choice to lowercase before returning it.
     *
     * @param arg the argument value to validate
     * @param validFlags the accepted traversal choices
     * @param expectedFlag the flag associated with the argument
     * @param description the description of the expected values
     * @return the validated argument choice as a lowercase character
     * @throws InvalidArgumentException if an invalid value is provided
     * for a flag other than -p
     * @throws InvalidTraverseTypeException if an invalid traversal type
     * is provided for the -p flag
     */
	private static char parseChoice(String arg, String validFlags, String expectedFlag, String description)
			throws InvalidArgumentException, InvalidTraverseTypeException {

		if (arg.length() != 1 || validFlags.indexOf(Character.toLowerCase(arg.charAt(0))) < 0) {
			if ("-p".equals(expectedFlag)) {
				throw new InvalidTraverseTypeException("Invalid traversal type \"" + arg + "\" for " + expectedFlag
						+ ". Expected " + description + ".");
			}
			throw new InvalidArgumentException(
					"Invalid argument \"" + arg + "\" for " + expectedFlag + ". Expected " + description + ".");
		}
		return Character.toLowerCase(arg.charAt(0));
	}
}
