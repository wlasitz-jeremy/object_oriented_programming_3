package implementations;

import exceptions.EmptyQueueException;

import utilities.Iterator;
import utilities.QueueADT;

/**
 * A doubly linked list-backed implementation of the {@link QueueADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class delegates all storage to an internal {@link MyDLL}, treating
 * index {@code 0} as the front of the queue and the last index as the back.
 * {@link #enqueue(String)} appends to the back; {@link #dequeue()} and
 * {@link #peek()} access the front. A queue follows a
 * <strong>First-In, First-Out (FIFO)</strong> ordering policy: the first
 * element enqueued is the first one returned.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyQueue<E>}), allowing any object type to be stored in the queue.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyQueue implements QueueADT
{

	private MyDLL queue = new MyDLL();
	
	/** {@inheritDoc} */
	@Override
	public void enqueue(String toAdd) throws NullPointerException {
		if (toAdd == null) {
			throw new NullPointerException("Cannot add null to the queue.");
		} else {
			queue.add(toAdd);
		}
	}

	/** {@inheritDoc} */
	@Override
	public String dequeue() throws EmptyQueueException {
		if (queue.isEmpty()) {
			throw new EmptyQueueException("Cannot dequeue from an empty queue.");
		} else {
			String removedElement = queue.remove(0);
			return removedElement;
		}
	}

	/** {@inheritDoc} */
	@Override
	public String peek() throws EmptyQueueException {
		if (queue.isEmpty()) {
			throw new EmptyQueueException("Cannot peek at an empty queue.");
		} else {
			return queue.get(0);
		}
	}

	/** {@inheritDoc} */
	@Override
	public void dequeueAll() {
		queue.clear();
	}

	/** {@inheritDoc} */
	@Override
	public boolean isEmpty() {
		return queue.isEmpty();
	}

	/** {@inheritDoc} */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		if (toFind == null) {
			throw new NullPointerException("Cannot search for null in the queue.");
		} else if (queue.contains(toFind)) {
			return true;
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public int search(String toFind) {
		if (toFind == null) {
			return -1;
		} else {
			int found = queue.indexOf(toFind);
			if (found == -1) {
				return -1;
			} else {
				return found + 1;
			}
		}
	}

	/** {@inheritDoc} */
	@Override
	public Iterator iterator() {
		return queue.iterator();
	}

	/** {@inheritDoc} */
	@Override
	public boolean equals(QueueADT that) {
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
	public String[] toArray(String[] holder) throws NullPointerException {
		if (holder == null) {
			throw new NullPointerException("Cannot convert to array with null holder.");
		}
		return queue.toArray(holder);
	}

	/** {@inheritDoc} */
	@Override
	public int size() {
		return queue.size();
	}
    
}