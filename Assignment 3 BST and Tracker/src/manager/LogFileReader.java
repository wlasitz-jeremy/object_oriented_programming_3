package manager;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import exceptions.InvalidFileDataException;
import implementations.MyArrayList;

/**
 * Reads the lines of a log input file into a list.
 */
public class LogFileReader {

	/**
     * Reads all lines from the specified file.
     *
     * @param filePath the path to the text file
     * @return the file lines in their original order
     * @throws FileNotFoundException if the file cannot be found
     * @throws InvalidFileDataException if the file is empty
     * @throws IOException if an I/O error occurs while reading the
     * file
     */
	public static MyArrayList ReadFile(String filePath)
			throws FileNotFoundException, InvalidFileDataException, IOException {
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

			String line;
			MyArrayList lines = new MyArrayList();
			// Append each line as read to preserve the source file's order.
			while ((line = reader.readLine()) != null) {
				lines.add(line);
			}

			// Treat a zero-line file as invalid; blank lines within a file are retained.
			if (lines.isEmpty()) {
				throw new InvalidFileDataException("The file: " + filePath + " is empty. Please check the file data.");
			}

			return lines;

		} catch (FileNotFoundException e) {
			throw new FileNotFoundException(
					"The file: " + filePath + " was not found. Please check the file name and path.");
		}
	}
}
