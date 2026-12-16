package appDomain;

import java.io.Serializable;

/**
 * Records one occurrence of an error code in a log file.
 * <p>
 * The error code identifies the BST entry; the filename and one-based line
 * number identify where this occurrence was found. Instances are serializable
 * because they are stored as part of the repository tree.
 * </p>
 */
public class ErrorOccurrence implements Serializable {

	/**
	 * Serialization version identifier for repository compatibility.
	 */
	private static final long serialVersionUID = -9133999662969428862L;

	/** The error code found at this occurrence. */
	private String errorCode;

	/** The path or name of the log file containing this occurrence. */
	private String fileName;

	/** The one-based line number containing this occurrence. */
	private int lineNumber;

	/**
	 * Returns the error code for this occurrence.
	 *
	 * @return the error code
	 */
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * Sets the error code for this occurrence.
	 *
	 * @param errorCode the error code
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * Returns the file associated with this occurrence.
	 *
	 * @return the log file path or name
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * Sets the file associated with this occurrence.
	 *
	 * @param fileName the log file path or name
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * Returns the one-based line number for this occurrence.
	 *
	 * @return the source line number
	 */
	public int getLineNumber() {
		return lineNumber;
	}

	/**
	 * Sets the one-based line number for this occurrence.
	 *
	 * @param lineNumber the source line number
	 */
	public void setLineNumber(int lineNumber) {
		this.lineNumber = lineNumber;
	}

	/**
	 * Creates an occurrence record.
	 *
	 * @param errorCode the error code found in the log
	 * @param fileName the log file path or name
	 * @param lineNumber the one-based line number containing the code
	 */
	public ErrorOccurrence(String errorCode, String fileName, int lineNumber) {
		super();
		this.errorCode = errorCode;
		this.fileName = fileName;
		this.lineNumber = lineNumber;
	}

}
