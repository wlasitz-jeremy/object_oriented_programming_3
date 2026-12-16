package implementations;

import java.util.Arrays;
import java.util.NoSuchElementException;

import utilities.Iterator;
import utilities.ListADT;

/**
 * A doubly linked list (DLL) implementation of the {@link ListADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class stores {@link String} elements in a chain of {@link MyDLLNode}
 * objects, each of which holds a reference to both its predecessor ({@code pred})
 * and its successor ({@code succ}). The list maintains explicit {@code head}
 * and {@code tail} references for O(1) access to both ends of the chain.
 * Insertions and removals at arbitrary positions require O(n) traversal.
 * All index parameters are zero-based unless otherwise noted.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyDLL<E>}), allowing any object type to be stored in the list.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyDLL implements ListADT
{
	
	/** The first node in the list, or {@code null} when the list is empty. */
	private MyDLLNode head;

	/** The last node in the list, or {@code null} when the list is empty. */
	private MyDLLNode tail;

	/** The number of strings currently stored in the list. */
	private int size;

	/**
	 * Creates an empty doubly linked list.
	 */
	public MyDLL() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	/** {@inheritDoc} */
	@Override
	public int size() {
		return size;
	}

	/** {@inheritDoc} */
	@Override
	public void clear() {
		head = null;
		tail = null;
		size = 0;
		
	}

	/** {@inheritDoc} */
	@Override
	public boolean add(int index, String toAdd) throws NullPointerException, IndexOutOfBoundsException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add null element");
		} else if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (size == 0) {
			head = new MyDLLNode(toAdd, null, null);
			tail = head;
		} else if (index == 0) {
			MyDLLNode newNode = new MyDLLNode(toAdd, null, head);
			head.setPred(newNode);
			head = newNode;
		} else if (index == size) {
			MyDLLNode newNode = new MyDLLNode(toAdd, tail, null);
			tail.setSucc(newNode);
			tail = newNode;
		} else {
			MyDLLNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getSucc();
			}
			MyDLLNode newNode = new MyDLLNode(toAdd, current.getPred(), current);
			current.getPred().setSucc(newNode);
			current.setPred(newNode);
		}
		size++;
		return true;
	}

	/** {@inheritDoc} */
	@Override
	public boolean add(String toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add null element");
		} else if (size == 0) {
			head = new MyDLLNode(toAdd, null, null);
			tail = head;
		} else {
			MyDLLNode newNode = new MyDLLNode(toAdd, tail, null);
			tail.setSucc(newNode);
			tail = newNode;
		}
		size++;
		return true; 
	}

	/** {@inheritDoc} */
	@Override
	public boolean addAll(ListADT toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add elements from a null list");
		} else if (toAdd.size() == 0) {
			return false;
		} else {
			Iterator iterator = toAdd.iterator();
			while (iterator.hasNext()) {
				String element = iterator.next();
				if (element == null) {
					throw new NullPointerException("Cannot add null element from the provided list");
				}
				add(element);
			}
			return true;
		}
	}

	/** {@inheritDoc} */
	@Override
	public String get(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			return head.getElement();
		} else if (index == size - 1) {
			return tail.getElement();
		} else {
			MyDLLNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getSucc();
			}
			return current.getElement();
		}
	}

	/** {@inheritDoc} */
	@Override
	public String remove(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			String removedElement = head.getElement();
			head = head.getSucc();
			if (head != null) {
				head.setPred(null);
			} else {
				tail = null;
			}
			size--;
			return removedElement;
		} else if (index == size - 1) {
			String removedElement = tail.getElement();
			tail = tail.getPred();
			if (tail != null) {
				tail.setSucc(null);
			} else {
				head = null;
			}
			size--;
			return removedElement;
		} else {
			MyDLLNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getSucc();
			}
			String removedElement = current.getElement();
			current.getPred().setSucc(current.getSucc());
			current.getSucc().setPred(current.getPred());
			size--;
			return removedElement;
		} 
	}

	/** {@inheritDoc} */
	@Override
	public String remove(String toRemove) throws NullPointerException {
		if (toRemove == null) {
			throw new NullPointerException("Cannot remove null element");
		} else if (size == 0) {
			return null;
		} else {
			MyDLLNode current = head;
			while (current != null) {
				if (current.getElement().equals(toRemove)) {
					String removedElement = current.getElement();
					if (current == head) {
						head = head.getSucc();
						if (head != null) {
							head.setPred(null);
						} else {
							tail = null;
						}
					} else if (current == tail) {
						tail = tail.getPred();
						if (tail != null) {
							tail.setSucc(null);
						} else {
							head = null;
						}
					} else {
						current.getPred().setSucc(current.getSucc());
						current.getSucc().setPred(current.getPred());
					}
					size--;
					return removedElement;
				}
				current = current.getSucc();
			}
		}
		return null;
	}

	/** {@inheritDoc} */
	@Override
	public String set(int index, String toChange) throws NullPointerException, IndexOutOfBoundsException {
		if (toChange == null) {
			throw new NullPointerException("Cannot set null element");
		} else if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index out of bounds");
		} else if (index == 0) {
			String oldElement = head.getElement();
			head.setElement(toChange);
			return oldElement;
		} else if (index == size - 1) {
			String oldElement = tail.getElement();
			tail.setElement(toChange);
			return oldElement;
		} else {
			MyDLLNode current = head;
			for (int i = 0; i < index; i++) {
				current = current.getSucc();
			}
			String oldElement = current.getElement();
			current.setElement(toChange);
			return oldElement;
		}
	}

	/** {@inheritDoc} */
	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("Cannot search for null element");
		} else if (size == 0) {
			return false;
		} else {
			MyDLLNode current = head;
			while (current != null) {
				if (current.getElement().equals(toFind)) {
					return true;
				}
				current = current.getSucc();
			}
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public int indexOf(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("Cannot search for null element");
		} else if (size == 0) {
			return -1;
		} else {
			MyDLLNode current = head;
			int index = 0;
			while (current != null) {
				if (current.getElement().equals(toFind)) {
					return index;
				}
				current = current.getSucc();
				index++;
			}
		}
		return -1;
	}

	/** {@inheritDoc} */
	@Override
	public String[] toArray(String[] toHold) throws NullPointerException {
		if (toHold == null) {
			throw new NullPointerException("Cannot convert to null array");
		} else if (toHold.length < size) {
			toHold = Arrays.copyOf(toHold, size);
		} else if (toHold.length > size) {
			toHold[size] = null;
		}
		MyDLLNode current = head;
        int index = 0;	
		while (current != null) {
			toHold[index++] = current.getElement();
			current = current.getSucc();
		}
		return toHold;
	}

	/** {@inheritDoc} */
	@Override
	public Iterator iterator() {
		return new MyDLLIterator();
	}
	
	public class MyDLLIterator implements Iterator {
		private String[] snapshot;
		private int currentIndex;

		public MyDLLIterator() {
			MyDLLNode current = head;
			snapshot = new String[size];
			int index = 0;
			while (current != null) {
                snapshot[index++] = current.getElement();
                current = current.getSucc();
            }
		}

		/** {@inheritDoc} */
		@Override
		public boolean hasNext() {
			return currentIndex < snapshot.length;
		}

		/** {@inheritDoc} */
		@Override
		public String next() throws NoSuchElementException {
			if (!hasNext()) {
				throw new NoSuchElementException("No more elements in the list");
			}
			String element = snapshot[currentIndex];
			currentIndex++;
			return element;
		}
	}
	
}
