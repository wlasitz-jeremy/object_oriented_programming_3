package application;

import java.io.IOException;

import appDomain.BracketTypes;
import exceptions.EmptyQueueException;
import exceptions.InvalidFileDataException;
import exceptions.InvalidFileTypeException;
import implementations.MyArrayList;
import implementations.MyQueue;
import implementations.MyStack;
import manager.ParserFileReader;
import utilities.Iterator;

/**
 * Reads a text file and reports unmatched opening and closing brackets.
 */
public class ParserApplication {

	/**
	 * Checks bracket pairs in the supplied file and prints any syntax errors. If
	 * the file extension is not {@code .txt}, the method prints an error message
	 * and returns.
	 *
	 * @param options the validated command-line options containing the file path
	 * @throws InvalidFileDataException if the input file is empty or invalid
	 * @throws IOException              if the input file cannot be read
	 * @throws EmptyQueueException      if an empty queue operation is attempted
	 */
	public static void run(CommandLineArgs options)
			throws InvalidFileTypeException, InvalidFileDataException, IOException, EmptyQueueException {

		try {
			if (!options.getFileName().endsWith(".txt")) {
				throw new InvalidFileTypeException();
			}
		} catch (InvalidFileTypeException e) {
			System.out.println(e.getMessage());
			return;
		}

		MyStack stack = new MyStack();
		// Keep unmatched openings on the stack; collect unmatched bracket errors in
		// queues so opening and closing errors can be paired after scanning.
		MyQueue errorQueue = new MyQueue();
		MyQueue extrasQueue = new MyQueue();

		MyArrayList lines = ParserFileReader.ReadFile(options.getFileName());

		for (int i = 0; i < lines.size(); i++) {
			String currentLine = lines.get(i);
			int lineNumber = i + 1;

			for (int j = 0; j < currentLine.length(); j++) {
				char currentChar = currentLine.charAt(j);
				BracketTypes current = new BracketTypes(lineNumber, currentChar);

				if (current.isOpeningBracket()) {
					stack.push(current.toString());
				} else if (current.isClosingBracket()) {
					if (!stack.isEmpty() && BracketTypes.matchesBracketString(stack.peek(), current)) {
						stack.pop();
					} else if (!errorQueue.isEmpty() && BracketTypes.matchesBracketString(errorQueue.peek(), current)) {
						errorQueue.dequeue();
					} else if (stack.isEmpty()) {
						errorQueue.enqueue(current.toString());
					} else {
						// Look below the stack top in case this closing bracket matches an
						// earlier opening bracket with unmatched openings above it.
						boolean matchFound = false;
						Iterator iterator = stack.iterator();

						while (iterator.hasNext()) {
							if (BracketTypes.matchesBracketString(iterator.next(), current)) {
								matchFound = true;
								break;
							}
						}
						if (matchFound) {
							while (!stack.isEmpty()) {
								if (BracketTypes.matchesBracketString(stack.peek(), current)) {
									stack.pop();
									break;
								} else {
									String error = stack.pop();
									errorQueue.enqueue(error);
								}
							}
						} else {
							extrasQueue.enqueue(current.toString());
						}
					}
				}

			}
		}

		while (!stack.isEmpty()) {
			errorQueue.enqueue(stack.pop());
		}

		// Compare the queue heads and save errors in the order they are detected.
		boolean hasErrors = false;
		while (!errorQueue.isEmpty() && !extrasQueue.isEmpty()) {
			if (BracketTypes.matchesBracketString(errorQueue.peek(), extrasQueue.peek())
					&& openingPrecedesClosing(errorQueue.peek(), extrasQueue.peek())) {
				errorQueue.dequeue();
				extrasQueue.dequeue();
			} else {
				if (!hasErrors) {
					System.out.println("Errors in file " + options.getFileName() + ":");
					hasErrors = true;
				}
				if (getLineNumber(errorQueue.peek()) <= getLineNumber(extrasQueue.peek())) {
					System.out.println(errorQueue.dequeue());
				} else {
					System.out.println(extrasQueue.dequeue());
				}
			}
		}

		while (!errorQueue.isEmpty()) {
			if (!hasErrors) {
				System.out.println("Errors in file " + options.getFileName() + ":");
				hasErrors = true;
			}
			System.out.println(errorQueue.dequeue());
		}
		while (!extrasQueue.isEmpty()) {
			if (!hasErrors) {
				System.out.println("Errors in file " + options.getFileName() + ":");
				hasErrors = true;
			}
			System.out.println(extrasQueue.dequeue());
		}

		if (!hasErrors) {
			System.out.println("File: " + options.getFileName() + " has no errors.");
		}
	}

	/**
	 * Extracts the source line number from a formatted bracket error.
	 *
	 * @param error the formatted bracket error
	 * @return the line number recorded in the error
	 */
	private static int getLineNumber(String error) {
		int colonIndex = error.indexOf(':');
		return Integer.parseInt(error.substring("Line ".length(), colonIndex));
	}

	/**
	 * Checks that the queued opening bracket occurs no later than its closing
	 * bracket.
	 *
	 * @param openingError the formatted opening bracket error
	 * @param closingError the formatted closing bracket error
	 * @return {@code true} if the opening bracket is on the same or an earlier line
	 */
	private static boolean openingPrecedesClosing(String openingError, String closingError) {
		BracketTypes opening = new BracketTypes(getLineNumber(openingError), BracketTypes.extractBracket(openingError));
		BracketTypes closing = new BracketTypes(getLineNumber(closingError), BracketTypes.extractBracket(closingError));

		return opening.isOpeningBracket() && closing.isClosingBracket()
				&& opening.getLineNumber() <= closing.getLineNumber();
	}

}
