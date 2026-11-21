package implementation;

/**
 * Represents a doubly linked list implementation that stores {@code String}
 * elements.
 * <p>
 * This list supports insertion, removal, and retrieval operations at both ends
 * of the list as well as at specific indexes. Each element is stored inside a
 * {@link MyNode} object, allowing bidirectional traversal.
 * </p>
 */
public class MyDList {
	/** Reference to the first node in the list. */
	private MyNode head;

	/** Reference to the last node in the list. */
	private MyNode tail;

	/** Number of elements currently stored in the list. */
	private int size;

	/**
	 * Constructs an empty doubly linked list.
	 */
	public MyDList() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	/**
	 * Inserts a string element at the end of the list.
	 *
	 * @param item the string to add
	 */
	public void addLast(String item) {
		MyNode newNode = new MyNode(item, this.tail, null);

		if (this.tail != null) {
			this.tail.setNext(newNode);
		} else {
			this.head = newNode;
		}

		this.tail = newNode;
		this.size++;
	}

	/**
	 * Removes and returns the first element in the list.
	 *
	 * @return the removed string, or {@code null} if the list is empty
	 */
	public String removeFirst() {
		if (this.head == null) {
			return null;
		}

		String item = this.head.getElement();
		this.head = this.head.getNext();

		if (this.head != null) {
			this.head.setPrev(null);
		} else {
			this.tail = null;
		}

		this.size--;
		return item;
	}

	/**
	 * Returns the number of elements currently stored in the list.
	 *
	 * @return the list size
	 */
	public int size() {
		return this.size;
	}

	public MyNode getHead() {
		return this.head;
	}

	public MyNode getTail() {
		return this.tail;
	}

	public void add(int index, String item) throws NullPointerException, IndexOutOfBoundsException {

		if (item == null) {
			throw new NullPointerException("Cannot add null element");
		} else if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (size == 0) {
			head = new MyNode(item, null, null);
			tail = head;
			size++;
		} else if (index == 0) {
			addFirst(item);
		} else if (index == size) {
			addLast(item);
		} else {
			MyNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getNext();
			}
			MyNode newNode = new MyNode(item, current.getPrev(), current);
			current.getPrev().setNext(newNode);
			current.setPrev(newNode);
		}
		size++;
	}

	public void addFirst(String item) {

		MyNode newNode = new MyNode(item, null, this.head);

		if (this.head != null) {
			this.head.setPrev(newNode);
		} else {
			this.tail = newNode;
		}

		this.head = newNode;
		size++;
	}

	public String remove(int index) throws IndexOutOfBoundsException {

		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			String removedElement = head.getElement();
			head = head.getNext();
			if (head != null) {
				head.setPrev(null);
			} else {
				tail = null;
			}
			size--;
			return removedElement;
		} else if (index == size - 1) {
			String removedElement = tail.getElement();
			tail = tail.getPrev();
			if (tail != null) {
				tail.setNext(null);
			} else {
				head = null;
			}
			size--;
			return removedElement;
		} else {
			MyNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getNext();
			}
			String removedElement = current.getElement();
			current.getPrev().setNext(current.getNext());
			current.getNext().setPrev(current.getPrev());
			size--;
			return removedElement;
		}
	}

	public String removeLast() {
		if (this.tail == null) {
			return null;
		}

		String item = this.tail.getElement();
		this.tail = this.tail.getPrev();

		if (this.tail != null) {
			this.tail.setNext(null);
		} else {
			this.head = null;
		}

		this.size--;
		return item;
	}

	public String get(int index) {

		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			return head.getElement();
		} else if (index == size) {
			return tail.getElement();
		} else {
			MyNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getNext();
			}
			return current.getElement();
		}
	}

	public String set(int index, String item) throws NullPointerException, IndexOutOfBoundsException {
		if (item == null) {
			throw new NullPointerException("Cannot set null element");
		} else if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			String oldElement = head.getElement();
			head.setElement(item);
			return oldElement;
		} else if (index == size) {
			String oldElement = tail.getElement();
			tail.setElement(item);
			return oldElement;
		} else {
			MyNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getNext();
			}
			String oldElement = current.getElement();
			current.setElement(item);
			return oldElement;
		}
	}
}