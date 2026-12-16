package implementations;

import appDomain.ErrorOccurrence;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * A single node in a Binary Search Tree (BST), used as the building block for
 * BST implementations in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} error code, its file and line occurrences,
 * and references to its left and right child nodes. The left child holds a value that is
 * lexicographically less than this node's element, and the right child holds a
 * value that is lexicographically greater, consistent with BST ordering via
 * {@link String#compareTo(String)}.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTreeNode<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the node. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its usages.
 * </p>
 */
public class BSTreeNode implements Serializable {

	/**
	 * Serialization version identifier for repository compatibility.
	 */
	private static final long serialVersionUID = -6783701409026289346L;

	/** The error code stored at this node. */
	private String element;

	/** The left subtree, containing lexicographically smaller codes. */
	private BSTreeNode left;

	/** The right subtree, containing lexicographically larger codes. */
	private BSTreeNode right;

	/** All file and line occurrences recorded for this error code. */
	private ArrayList<ErrorOccurrence> errorOccurrences;

	/**
	 * Returns this node's error code.
	 *
	 * @return the error code stored in this node
	 */
	public String getElement() {
		return element;
	}

	/**
	 * Replaces this node's error code.
	 *
	 * @param element the new error code; must not be {@code null}
	 * @throws NullPointerException if {@code element} is {@code null}
	 */
	public void setElement(String element) throws NullPointerException {
		if (element == null) {
			throw new NullPointerException("Element cannot be null");
		}
		this.element = element;
	}

	/**
	 * Returns the left child of this node.
	 *
	 * @return the left child, or {@code null} if there is none
	 */
	public BSTreeNode getLeft() {
		return left;
	}

	/**
	 * Sets the left child of this node.
	 *
	 * @param left the new left child, or {@code null} to clear it
	 */
	public void setLeft(BSTreeNode left) {
		this.left = left;
	}

	/**
	 * Returns the right child of this node.
	 *
	 * @return the right child, or {@code null} if there is none
	 */
	public BSTreeNode getRight() {
		return right;
	}

	/**
	 * Sets the right child of this node.
	 *
	 * @param right the new right child, or {@code null} to clear it
	 */
	public void setRight(BSTreeNode right) {
		this.right = right;
	}

	/**
	 * Adds a file and line record to this error code's occurrence list.
	 *
	 * @param occurrence the occurrence record to add
	 */
	public void addErrorOccurrence(ErrorOccurrence occurrence) {
		errorOccurrences.add(occurrence);
	}

	/**
	 * Returns the occurrence records associated with this error code.
	 *
	 * @return the mutable list of file and line records
	 */
	public ArrayList<ErrorOccurrence> getErrorOccurrences() {
		return errorOccurrences;
	}
	
	/**
	 * Checks whether this node already records the specified file and line.
	 *
	 * @param filename the log file path or name to find
	 * @param linenumber the one-based line number to find
	 * @return {@code true} if that file and line are already recorded;
	 *         {@code false} otherwise
	 */
	public boolean codeExists(String filename, int linenumber) {
		for (ErrorOccurrence o : errorOccurrences) {
			if(o.getFileName().equals(filename) && o.getLineNumber() == linenumber) {
				return true;
			} 
		}
		return false;
	}

	/**
	 * Creates a node with the supplied error code and children.
	 *
	 * @param element the error code to store; must not be {@code null}
	 * @param left the left child, or {@code null} if there is none
	 * @param right the right child, or {@code null} if there is none
	 * @throws NullPointerException if {@code element} is {@code null}
	 */
	public BSTreeNode(String element, BSTreeNode left, BSTreeNode right) throws NullPointerException {
		if (element == null) {
			throw new NullPointerException("Element cannot be null");
		}
		this.element = element;
		this.left = left;
		this.right = right;
		this.errorOccurrences = new ArrayList<>();
	}

}
