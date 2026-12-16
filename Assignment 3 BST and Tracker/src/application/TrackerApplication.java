package application;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;

import appDomain.ErrorOccurrence;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;
import implementations.BSTree;
import implementations.BSTreeNode;
import implementations.MyArrayList;
import manager.LogFileReader;
import utilities.Iterator;

/**
 * Coordinates log scanning, repository persistence, and error-code reporting.
 * The application stores one BST node per distinct error code and records each
 * code's source file and line occurrences on that node. A non-{@code .txt}
 * input path is reported to the console and causes the run to return early.
 */
public class TrackerApplication {

	/**
	 * Reads the input file, adds its error occurrences to the saved tree, writes
	 * the updated tree to {@code repository.ser}, and generates a report using
	 * the selected traversal. The report is sent to the console unless an output
	 * path was supplied.
	 *
	 * @param options validated command-line options containing the input path,
	 *                traversal choice, and optional report path
	 * @throws InvalidFileDataException if a non-empty input line has an invalid
	 *                                  error code or the repository class cannot
	 *                                  be loaded
	 * @throws IOException if the input, repository, or report file cannot be read
	 *                     or written
	 */
	public static void run(CommandLineArgs options)
			throws InvalidFileTypeException, InvalidFileDataException, IOException {

		try {
			if (!options.getFileName().endsWith(".txt")) {
				throw new InvalidFileTypeException();
			}
		} catch (InvalidFileTypeException e) {
			System.out.println(e.getMessage());
			return;
		}

		MyArrayList lines = LogFileReader.ReadFile(options.getFileName());
		Iterator lineIterator = lines.iterator();
		File repositoryFile = new File("repository.ser");
		BSTree tree;
		int lineNumber = 0;

        // Load the existing repository or create a new binary search tree.
		if (repositoryFile.exists()) {
			try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(repositoryFile))) {
				tree = (BSTree) input.readObject();
			} catch (ClassNotFoundException e) {
				throw new InvalidFileDataException("File: " + repositoryFile
						+ " could not be read, please check file data as it might be corrupted or missing.");
			}
		} else {
			tree = new BSTree();
		}

        // Read each line and store valid error codes and their occurrences.
		while (lineIterator.hasNext()) {
			String line = lineIterator.next().trim();
			lineNumber++;

			if (!line.isEmpty()) {
				String[] fields = line.split("\\s+");
				String errorCode = fields[0];

				if (errorCode.matches("[A-Za-z]+-\\d{4}")) {
					ErrorOccurrence error = new ErrorOccurrence(errorCode, options.getFileName(), lineNumber);
					tree.add(errorCode);
					BSTreeNode treeNode = tree.search(errorCode);
					// Avoid counting the same file and line twice if this input is reprocessed.
					if (!treeNode.codeExists(options.getFileName(), lineNumber)) {
						treeNode.addErrorOccurrence(error);
					}
				} else {
					throw new InvalidFileDataException(
							errorCode + " -> [" + options.getFileName() + ": " + lineNumber + "]");
				}
			}
		}
		
        // Save the updated binary search tree to the repository file.
		try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(repositoryFile))) {
			output.writeObject(tree);
		}

        // Select the tree traversal based on the supplied command-line option.
		Iterator traversalIterator;

		switch (options.getTraverseType()) {

		case 'f':
			traversalIterator = tree.inorderIterator();
			break;
		case 'l':
			traversalIterator = tree.preorderIterator();
			break;
		case 'o':
			traversalIterator = tree.postorderIterator();
			break;
		default:
			throw new IllegalArgumentException();
		}
		
		MyArrayList outLines = new MyArrayList();
		
        // Collect error occurrences and format the report for each error code.
		while (traversalIterator.hasNext()) {
			String errorCode = traversalIterator.next();
			BSTreeNode treeNode = tree.search(errorCode);

			Set<String> fileNames = new LinkedHashSet<>();

			// Keep each filename once, in the order its occurrences were recorded.
			for (ErrorOccurrence occurrence : treeNode.getErrorOccurrences()) {
				fileNames.add(occurrence.getFileName());
			}
			
			String reportDetails = "";

			for (String fileName : fileNames) {
				String lineNumbers = "";

				for (ErrorOccurrence occurrence : treeNode.getErrorOccurrences()) {
					if (occurrence.getFileName().equals(fileName)) {
						if (!lineNumbers.isEmpty()) {
							lineNumbers += ", ";
						}
						lineNumbers += occurrence.getLineNumber();
					}
				}
				
				if (!reportDetails.isEmpty()) {
					reportDetails += " ";
				}
				reportDetails += "[" + fileName + ": " + lineNumbers + "] ";
			}
			String lineOut;
			
			// In-order reports list files only; the other modes include line details.
			if (options.getTraverseType() == 'f') {
				lineOut = errorCode + " -> " + fileNames;
			} else {
				lineOut = errorCode + " -> " + reportDetails;

				if (options.getTraverseType() == 'o') {
					lineOut += " (Frequency: " + treeNode.getErrorOccurrences().size() + ")";
				}
			}
			outLines.add(lineOut);
			
		}

        // Print the report to the console or write it to the specified output file.
		Iterator outputIterator;
		if(options.getOutPutFileName() == null) {
			outputIterator = outLines.iterator();
			
			while (outputIterator.hasNext()) {
				String line = outputIterator.next();
				System.out.println(line);
			}
		} else {
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(options.getOutPutFileName()))) {
				outputIterator = outLines.iterator();
				while(outputIterator.hasNext()) {
					writer.write(outputIterator.next());
					writer.newLine();
				}
			}
		}
	}
}
