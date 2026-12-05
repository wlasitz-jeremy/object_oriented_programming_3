package manager;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import exceptions.InvalidFileDataException;
import implementations.MyArrayList;

/**
 * Reads the lines of a parser input file into a list.
 */
public class ParserFileReader {

	/**
	 * Reads all lines from the specified file.
	 *
	 * @param filepath the path to the text file
	 * @return the file lines in their original order
	 * @throws InvalidFileDataException if the file is empty
	 * @throws FileNotFoundException    if the file cannot be found
	 * @throws IOException              if an I/O error occurs while reading the
	 *                                  file
	 */
	public static MyArrayList ReadFile(String filepath)
			throws InvalidFileDataException, FileNotFoundException, IOException {

		try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {

			String line;
			MyArrayList lines = new MyArrayList();
			while ((line = reader.readLine()) != null) {
				lines.add(line);
			}

			if (lines.isEmpty()) {
				throw new InvalidFileDataException("The file: " + filepath + " is empty. Please check the file data.");
			}

			return lines;
		} catch (FileNotFoundException e) {
			throw new FileNotFoundException(
					"The file: " + filepath + " was not found. Please check the file name and path.");
		}
	}
}
