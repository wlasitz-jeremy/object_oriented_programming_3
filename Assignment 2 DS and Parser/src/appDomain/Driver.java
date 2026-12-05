package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import application.CommandLineArgs;
import application.ParserApplication;
import exceptions.EmptyQueueException;
import exceptions.ExcessiveArgumentsException;
import exceptions.InsufficientArgumentsException;
import exceptions.InvalidArgumentException;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;

/**
 * Runs the bracket-checking application and reports input or file errors.
 */
public class Driver {

	/**
	 * Parses the input path, checks that the file exists, and starts bracket
	 * validation.
	 *
	 * @param args the command-line arguments supplied by the user
	 * @throws InvalidFileTypeException       if the input file type is invalid
	 * @throws InvalidFileDataException       if the input file data is invalid
	 * @throws InvalidArgumentException       if a command-line argument is invalid
	 * @throws InsufficientArgumentsException if the input path is missing
	 * @throws ExcessiveArgumentsException    if too many arguments are supplied
	 * @throws IOException                    if the file cannot be read
	 * @throws EmptyQueueException            if an empty queue operation is
	 *                                        attempted
	 */
	public static void main(String[] args)
			throws InvalidFileTypeException, InvalidFileDataException, InvalidArgumentException,
			InsufficientArgumentsException, ExcessiveArgumentsException, IOException, EmptyQueueException {

		CommandLineArgs options;

		try {
			options = CommandLineArgs.parse(args);
		} catch (InvalidFileTypeException e) {
			System.out.println(e.getMessage());
			return;
		} catch (InvalidFileDataException e) {
			System.out.println(e.getMessage());
			return;
		} catch (InvalidArgumentException e) {
			System.out.println(e.getMessage());
			return;
		} catch (InsufficientArgumentsException e) {
			System.out.println(e.getMessage());
			return;
		} catch (ExcessiveArgumentsException e) {
			System.out.println(e.getMessage());
			return;
		}

		File file = new File(options.getFileName());

		// Check if the file exists and throw a custom exception when it does not.
		try {
			if (!file.exists()) {
				throw new FileNotFoundException();
			}
		} catch (FileNotFoundException e) {
			System.out.println("Cannot find the file \"" + options.getFileName() + "\". Check the file name and path.");
			return;
		}

		try {
			ParserApplication.run(options);
		} catch (InvalidFileTypeException e) {
			System.out.println(e.getMessage());
			return;
		} catch (InvalidFileDataException e) {
			System.out.println(e.getMessage());
			return;
		} catch (IOException e) {
			System.out.println(e.getMessage());
			return;
		}

	}

}
