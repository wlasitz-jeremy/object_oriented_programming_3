package appDomain;

/**
 * Stores a bracket character and its source line, with helpers for recognizing
 * and matching bracket pairs.
 */
public class BracketTypes {

	/** The one-based line number where this bracket was found. */
	private int lineNumber;

	/** The bracket character represented by this object. */
	private char bracket;

	/**
	 * Creates a bracket record with its source line number.
	 *
	 * @param lineNumber the one-based source line number
	 * @param bracket    the bracket character
	 */
	public BracketTypes(int lineNumber, char bracket) {
		this.lineNumber = lineNumber;
		this.bracket = bracket;
	}

	/**
	 * Returns the one-based source line number for this bracket.
	 *
	 * @return the line number
	 */
	public int getLineNumber() {
		return lineNumber;
	}

	/**
	 * Sets the source line number for this bracket.
	 *
	 * @param lineNumber the one-based source line number
	 */
	public void setLineNumber(int lineNumber) {
		this.lineNumber = lineNumber;
	}

	/**
	 * Returns the bracket character.
	 *
	 * @return the bracket character
	 */
	public char getBracket() {
		return bracket;
	}

	/**
	 * Sets the bracket character.
	 *
	 * @param bracket the bracket character
	 */
	public void setBracket(char bracket) {
		this.bracket = bracket;
	}

	/**
	 * Checks whether this opening bracket pairs with the supplied closing bracket.
	 *
	 * @param that the bracket to compare with this one
	 * @return {@code true} if the brackets form a matching pair; {@code false}
	 *         otherwise
	 */
	public boolean matches(BracketTypes that) {
		if (that == null) {
			return false;
		}

		if (this.bracket == '(' && that.bracket == ')') {
			return true;
		} else if (this.bracket == '{' && that.bracket == '}') {
			return true;
		} else if (this.bracket == '[' && that.bracket == ']') {
			return true;
		} else if (this.bracket == '<' && that.bracket == '>') {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Checks whether this character is an opening bracket.
	 *
	 * @return {@code true} for {@code '('}, {@code '{'}, {@code '['}, or
	 *         {@code '<'}
	 */
	public boolean isOpeningBracket() {
		return bracket == '(' || bracket == '{' || bracket == '[' || bracket == '<';
	}

	/**
	 * Checks whether this character is a closing bracket.
	 *
	 * @return {@code true} for {@code ')'}, {@code '}'}, {@code ']'}, or
	 *         {@code '>'}
	 */
	public boolean isClosingBracket() {
		return bracket == ')' || bracket == '}' || bracket == ']' || bracket == '>';
	}

	/**
	 * Extracts the character immediately after the first double quote in a
	 * formatted bracket entry.
	 *
	 * @param object the formatted entry containing a quoted bracket
	 * @return the bracket character
	 * @throws StringIndexOutOfBoundsException if the entry has no character after a
	 *                                         double quote
	 */
	public static char extractBracket(String object) {

		int quoteIndex = object.indexOf('"');
		char bracketChar = object.charAt(quoteIndex + 1);
		return bracketChar;
	}

	/**
	 * Checks whether a formatted entry's bracket pairs with the supplied bracket.
	 *
	 * @param entry   the formatted bracket entry
	 * @param closing the bracket to compare against
	 * @return {@code true} if the entry and supplied bracket match
	 */
	public static boolean matchesBracketString(String entry, BracketTypes closing) {

		char extractedChar = extractBracket(entry);
		BracketTypes opening = new BracketTypes(0, extractedChar);
		return opening.matches(closing);
	}

	/**
	 * Checks whether two formatted bracket entries contain a matching pair in
	 * either order.
	 *
	 * @param opening the first formatted bracket entry
	 * @param closing the second formatted bracket entry
	 * @return {@code true} if the entries contain matching brackets
	 */
	public static boolean matchesBracketString(String opening, String closing) {
		char openingChar = extractBracket(opening);
		char closingChar = extractBracket(closing);
		BracketTypes openingBracket = new BracketTypes(0, openingChar);
		BracketTypes closingBracket = new BracketTypes(0, closingChar);
		return openingBracket.matches(closingBracket) || closingBracket.matches(openingBracket);
	}

	/**
	 * Formats this bracket as a syntax error with its source line number.
	 *
	 * @return the line and bracket character in the parser's error format
	 */
	@Override
	public String toString() {
		return "Line " + lineNumber + ": " + "Syntax error on " + '"' + bracket + '"' + ".";
	}

}
