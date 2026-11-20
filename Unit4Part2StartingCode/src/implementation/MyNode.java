package implementation;

/**
 * Represents a node in a doubly linked list that stores {@code String} data.
 * <p>
 * Each node maintains a reference to a single {@code String} element along with
 * links to both the previous and next nodes in the list. This structure enables
 * bidirectional traversal of a doubly linked list.
 * </p>
 */
public class MyNode {
	/** The string element stored in the node. */
	private String element;

	/** Reference to the next node in the list. */
	private MyNode next;

	/** Reference to the previous node in the list. */
	private MyNode prev;

	/**
	 * Constructs a node containing the specified element.
	 * <p>
	 * The {@code prev} and {@code next} references are initialized to {@code null},
	 * making this node unlinked.
	 * </p>
	 *
	 * @param item the string value to store in the node
	 */
	public MyNode(String item) {
		this.element = item;
		this.next = null;
		this.prev = null;
	}

	/**
	 * Constructs a node containing the specified element and node references.
	 *
	 * @param item the string value to store in the node
	 * @param prev the previous node in the list
	 * @param next the next node in the list
	 */
	public MyNode(String item, MyNode prev, MyNode next) {
		this.element = item;
		this.prev = prev;
		this.next = next;
	}

	/**
	 * Returns the element stored in this node.
	 *
	 * @return the stored string element
	 */
	public String getElement() {
		return this.element;
	}

	/**
	 * Returns the previous node reference.
	 *
	 * @return the previous node, or {@code null} if none
	 */
	public MyNode getPrev() {
		return this.prev;
	}

	/**
	 * Returns the next node reference.
	 *
	 * @return the next node, or {@code null} if none
	 */
	public MyNode getNext() {
		return this.next;
	}

	/**
	 * Sets the element stored in this node.
	 *
	 * @param prev the node to set as previous
	 */
	public String setElement(String item) {
		String temp = this.element;
		this.element = item;
		return temp;
	}

	/**
	 * Sets the previous node reference.
	 *
	 * @param prev the node to set as previous
	 */
	public void setPrev(MyNode prev) {
		this.prev = prev;
	}

	/**
	 * Sets the next node reference.
	 *
	 * @param next the node to set as next
	 */
	public void setNext(MyNode next) {
		this.next = next;
	}

}