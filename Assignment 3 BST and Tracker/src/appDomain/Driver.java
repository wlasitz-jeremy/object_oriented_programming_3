package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import application.CommandLineArgs;
import application.TrackerApplication;
import exceptions.DuplicateArgumentException;
import exceptions.ExcessiveArgumentsException;
import exceptions.InsufficientArgumentsException;
import exceptions.InvalidArgumentException;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;
import exceptions.InvalidTraverseTypeException;

/**
 * Entry point for the error-tracking command-line application.
 * <p>
 * Parses the arguments, verifies that the input file exists, and delegates
 * scanning and reporting to {@link TrackerApplication}.
 * </p>
 */
public class Driver {

	/**
	 * Starts the tracker with the supplied command-line arguments.
	 *
	 * @param args arguments containing the input path, traversal option, and
	 *             optional output path
	 * @throws InvalidTraverseTypeException if the traversal option is invalid
	 * @throws DuplicateArgumentException if an option is supplied more than once
	 */
	public static void main(String[] args) throws InvalidTraverseTypeException, DuplicateArgumentException {

		CommandLineArgs options;

		// Parse and validate the command-line flags before using any paths.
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

		// Confirm the required input path exists before the tracker attempts to read it.
		try {
			if (!file.exists()) {
				throw new FileNotFoundException();
			}
		} catch (FileNotFoundException e) {
			System.out.println("Cannot find the file \"" + options.getFileName() + "\". Check the file name and path.");
			return;
		}

		// Pass the validated options to the class that performs scanning and reporting.
		try {
			TrackerApplication.run(options);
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
