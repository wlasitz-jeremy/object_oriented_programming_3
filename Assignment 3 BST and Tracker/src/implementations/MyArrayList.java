package implementations;

import java.util.Arrays;
import java.util.NoSuchElementException;

import utilities.Iterator;
import utilities.ListADT;

/**
 * A dynamic array-based implementation of the {@link ListADT} interface, for
 * use in CPRG 304 at SAIT.
 * <p>
 * This class stores {@link String} elements in an internally managed array that
 * grows automatically when capacity is reached. The growth amount is determined
 * by a configurable growth rate expressed as a decimal percentage of the
 * current array length (e.g., {@code 0.25} means 25% growth). All index
 * parameters are zero-based unless otherwise noted.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyArrayList<E>}), allowing any object type to be stored in the list.
 * Generic programming is outside the scope of CPRG 304 and has therefore been
 * omitted. All element fields, parameters, and return types are fixed as
 * {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyArrayList implements ListADT {

	private int size;
	private String[] elements;
	private static final double GROWTH_RATE = 0.25;

	public MyArrayList() {
		this.size = 0;
		this.elements = new String[10];
	}

	/** {@inheritDoc} */
	@Override
	public int size() {
		return size;
	}

	/** {@inheritDoc} */
	@Override
	public void clear() {
		for (int i = 0; i < size; i++) {
			elements[i] = null;
		}
		size = 0;
	}

	/** {@inheritDoc} */
	@Override
	public boolean add(int index, String toAdd) throws NullPointerException, IndexOutOfBoundsException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add null element to the list.");
		} else if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for list of size " + size + ".");
		} else if (size == elements.length) {
			int newCapacity = (int) Math.ceil(elements.length * (1 + GROWTH_RATE));
			elements = Arrays.copyOf(elements, newCapacity);
		}
		for (int i = size; i > index; i--) {
			elements[i] = elements[i - 1];
		}
		elements[index] = toAdd;
		size++;
		return true;
	}

	/** {@inheritDoc} */
	@Override
	public boolean add(String toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add null element to the list.");
		}
		if (size == elements.length) {
			int newCapacity = (int) Math.ceil(elements.length * (1 + GROWTH_RATE));
			elements = Arrays.copyOf(elements, newCapacity);
		}
		elements[size] = toAdd;
		size++;
		return true;
	}

	/** {@inheritDoc} */
	@Override
	public boolean addAll(ListADT toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add elements from a null list.");
		} else if (toAdd.size() == 0) {
			return false;
		}
		Iterator iterator = toAdd.iterator();
		while (iterator.hasNext()) {
			String element = iterator.next();
			if (element == null) {
				throw new NullPointerException("Cannot add null element from the provided list.");
			}
			if (size == elements.length) {
				int newCapacity = (int) Math.ceil(elements.length * (1 + GROWTH_RATE));
				elements = Arrays.copyOf(elements, newCapacity);
			}
			elements[size] = element;
			size++;
		}
		return true;
	}

	/** {@inheritDoc} */
	@Override
	public String get(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for list of size " + size + ".");
		}
		return elements[index];
	}

	/** {@inheritDoc} */
	@Override
	public String remove(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for list of size " + size + ".");
		}
		String removedElement = elements[index];
		for (int i = index; i < size - 1; i++) {
			elements[i] = elements[i + 1];
		}
		elements[size - 1] = null;
		size--;
		return removedElement;
	}

	/** {@inheritDoc} */
	@Override
	public String remove(String toRemove) throws NullPointerException {
		if (toRemove == null) {
			throw new NullPointerException("Cannot remove null element from the list.");
		}
		for (int i = 0; i < size; i++) {
			if (elements[i].equals(toRemove)) {
				String removedElement = elements[i];
				size--;
				for (int j = i; j < size; j++) {
					elements[j] = elements[j + 1];
				}
				elements[size] = null;
				return removedElement;
			}
		}
		return null;
	}

	/** {@inheritDoc} */
	@Override
	public String set(int index, String toChange) throws NullPointerException, IndexOutOfBoundsException {
		if (toChange == null) {
			throw new NullPointerException("Cannot set null element in the list.");
		} else if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for list of size " + size + ".");
		}
		String oldElement = elements[index];
		elements[index] = toChange;
		return oldElement;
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
			throw new NullPointerException("Cannot search for null element in the list.");
		}
		if (size != 0) {
			for (int i = 0; i < size; i++) {
				if (elements[i].equals(toFind)) {
					return true;
				}
			}
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public int indexOf(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("Cannot search for null element in the list.");
		}
		if (size != 0) {
			for (int i = 0; i < size; i++) {
				if (elements[i].equals(toFind)) {
					return i;
				}
			}
		}
		return -1;
	}

	/** {@inheritDoc} */
	@Override
	public String[] toArray(String[] toHold) throws NullPointerException {
		if (toHold == null) {
			throw new NullPointerException("Cannot convert to array using a null array.");
		}
		if (toHold.length < size) {
			return Arrays.copyOf(elements, size);
		} else {
			System.arraycopy(elements, 0, toHold, 0, size);
			if (toHold.length > size) {
				toHold[size] = null;
			}
			return toHold;
		}
	}

	/** {@inheritDoc} */
	@Override
	public Iterator iterator() {
		return new MyArrayListIterator();
	}

	private class MyArrayListIterator implements Iterator {
		private String[] snapshot;
		private int currentIndex;

		public MyArrayListIterator() {
			this.snapshot = Arrays.copyOf(elements, size);
			this.currentIndex = 0;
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
				throw new NoSuchElementException("No more elements in the iterator.");
			}
			return snapshot[currentIndex++];
		}
	}
}