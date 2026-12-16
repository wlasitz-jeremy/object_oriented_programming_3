package implementations;

import java.util.EmptyStackException;

import utilities.Iterator;
import utilities.StackADT;

/**
 * An array-backed implementation of the {@link StackADT} interface, for use in
 * CPRG 304 at SAIT.
 * <p>
 * This class delegates all storage to an internal {@link MyArrayList}, treating
 * the end of the list as the top of the stack. {@link #push(String)} appends to
 * the end; {@link #pop()} and {@link #peek()} access the last element. A stack
 * follows a <strong>Last-In, First-Out (LIFO)</strong> ordering policy: the
 * last element pushed is the first one returned.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyStack<E>}), allowing any object type to be stored in the stack.
 * Generic programming is outside the scope of CPRG 304 and has therefore been
 * omitted. All element fields, parameters, and return types are fixed as
 * {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyStack implements StackADT {

	private MyArrayList stack = new MyArrayList();

	/** {@inheritDoc} */
	@Override
	public void push(String toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot push null onto the stack.");
		} else {
			stack.add(toAdd);
		}

	}

	/** {@inheritDoc} */
	@Override
	public String pop() throws EmptyStackException {
		if (stack == null || stack.size() == 0) {
			throw new EmptyStackException();
		} else {
			String popped = stack.get(stack.size() - 1);
			stack.remove(stack.size() - 1);
			return popped;
		}
	}

	/** {@inheritDoc} */
	@Override
	public String peek() throws EmptyStackException {
		if (stack == null || stack.size() == 0) {
			throw new EmptyStackException();
		} else {
			return stack.get(stack.size() - 1);
		}
	}

	/** {@inheritDoc} */
	@Override
	public void clear() {
		stack.clear();
	}

	/** {@inheritDoc} */
	@Override
	public boolean isEmpty() {
		return stack.isEmpty();
	}

	/** {@inheritDoc} */
	@Override
	public String[] toArray(String[] holder) throws NullPointerException {
		if (holder == null) {
			throw new NullPointerException("Cannot convert to array with null holder.");
		} 
		return stack.toArray(holder);
	}

	/** {@inheritDoc} */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		return stack.contains(toFind);
	}

	/** {@inheritDoc} */
	@Override
	public int search(String toFind) {
		// TODO Auto-generated method stub
		if (toFind == null) {
			return -1;
		} 
		for (int i = stack.size() - 1; i >= 0; i--) {
			if (stack.get(i).equals(toFind)) {
				return stack.size() - i;
			}
		}
		return -1;
	}

	/** {@inheritDoc} */
	@Override
	public Iterator iterator() {
		return stack.iterator();
	}

	/** {@inheritDoc} */
	@Override
	public boolean equals(StackADT that) {
		if (that == null) {
			return false;
		} else if (this.size() != that.size()) {
			return false;
		} else {
			Iterator thisIterator = this.iterator();
			Iterator thatIterator = that.iterator();
			while (thisIterator.hasNext() && thatIterator.hasNext()) {
				String thisElement = thisIterator.next();
				String thatElement = thatIterator.next();
				if (!thisElement.equals(thatElement)) {
					return false;
				}
			}
			return true;
		}
	}

	/** {@inheritDoc} */
	@Override
	public int size() {
		return stack.size();
	}
}