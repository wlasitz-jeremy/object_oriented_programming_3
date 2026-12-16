package implementations;

import java.io.Serializable;
//import java.util.ArrayList;
//import java.util.EmptyStackException;
import java.util.LinkedList;
//import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Stack;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304 at
 * SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality for
 * all standard BST operations, including insertion, search, removal of minimum
 * and maximum nodes, and three styles of tree traversal via iterators. Elements
 * are ordered using the natural lexicographic ordering of {@link String} via
 * {@link String#compareTo(String)}.
 * </p>
 *
 * <p>
 * <strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only. A
 * fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 */
public class BSTree implements BSTreeADT, Serializable {

	/**
	 * Serialization version identifier for repository compatibility.
	 */
	private static final long serialVersionUID = 5021341667460022453L;

	/** The root node, or {@code null} when the tree is empty. */
	private BSTreeNode root;

	/** The number of distinct error codes stored in the tree. */
	private int size;

	/**
	 * Creates an empty binary search tree.
	 */
	public BSTree() {
		this.root = null;
		this.size = 0;
	}

	/**
	 * Creates a tree whose root contains the supplied error code.
	 *
	 * @param element the error code to store; must not be {@code null}
	 * @throws NullPointerException if {@code element} is {@code null}
	 */
	public BSTree(String element) {
		this.root = new BSTreeNode(element, null, null);
		this.size = 1;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode getRoot() throws NullPointerException {
		if (root == null) {
			throw new NullPointerException("The tree is empty. No root exists.");
		} else {
			return root;
		}
	}

	/** {@inheritDoc} */
	@Override
	public int getHeight() {
		Queue<BSTreeNode> queue = new LinkedList<>();
		if (root == null) {
			return 0;
		}

		queue.add(root);
		int height = 0;

		while (!queue.isEmpty()) {
			int levelSize = queue.size();
			height++;
			for (int i = 0; i < levelSize; i++) {
				BSTreeNode current = queue.poll();
				if (current.getLeft() != null) {
					queue.add(current.getLeft());
				}
				if (current.getRight() != null) {
					queue.add(current.getRight());
				}
			}
		}
		return height;
	}

	/** {@inheritDoc} */
	@Override
	public int size() {
		return size;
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
	public void clear() {
		root = null;
		size = 0;
	}

	/** {@inheritDoc} */
	@Override
	public boolean contains(String entry) throws NullPointerException {
		BSTreeNode current = root;

		if (entry == null) {
			throw new NullPointerException("Cannot find null entry in the tree.");
		}
		while (current != null) {
			if (entry.compareTo(current.getElement()) < 0) {
				current = current.getLeft();
			} else if (entry.compareTo(current.getElement()) > 0) {
				current = current.getRight();
			} else {
				return true;
			}
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode search(String entry) throws NullPointerException {
		BSTreeNode current = root;

		if (entry == null) {
			throw new NullPointerException("Cannot find null entry in the tree.");
		}

		while (current != null) {
			if (entry.compareTo(current.getElement()) < 0) {
				current = current.getLeft();
			} else if (entry.compareTo(current.getElement()) > 0) {
				current = current.getRight();
			} else {
				return current;
			}
		}
		return current;
	}

	/** {@inheritDoc} */
	@Override
	public boolean add(String newEntry) throws NullPointerException {
		BSTreeNode current = root;
		if (newEntry == null) {
			throw new NullPointerException("Cannot add a null entry to the tree.");
		}

		if (size == 0) {
			root = new BSTreeNode(newEntry, null, null);
			size++;
			return true;
		}

		while (current != null) {
			if (newEntry.compareTo(current.getElement()) < 0) {
				if (current.getLeft() == null) {
					current.setLeft(new BSTreeNode(newEntry, null, null));
					size++;
					return true;
				} else {
					current = current.getLeft();
				}
			} else if (newEntry.compareTo(current.getElement()) > 0) {
				if (current.getRight() == null) {
					current.setRight(new BSTreeNode(newEntry, null, null));
					size++;
					return true;
				} else {
					current = current.getRight();
				}
			} else {
				return false;
			}
		}
		return false;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode findMin() {
		BSTreeNode current = root;

		if (root == null && size == 0) {
			return null;
		}

		while (current.getLeft() != null) {
			current = current.getLeft();
		}
		return current;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode findMax() {
		BSTreeNode current = root;

		if (root == null && size == 0) {
			return null;
		}

		while (current.getRight() != null) {
			current = current.getRight();
		}
		return current;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode removeMin() {
		BSTreeNode parent = null;
		BSTreeNode current = root;

		if (root == null && size == 0) {
			return null;
		}

		while (current.getLeft() != null) {
			parent = current;
			current = current.getLeft();
		}

		if (parent == null) {
			root = current.getRight();
		} else {
			parent.setLeft(current.getRight());
		}
		size--;
		return current;
	}

	/** {@inheritDoc} */
	@Override
	public BSTreeNode removeMax() {
		BSTreeNode parent = null;
		BSTreeNode current = root;

		if (root == null && size == 0) {
			return null;
		}

		while (current.getRight() != null) {
			parent = current;
			current = current.getRight();
		}

		if (parent == null) {
			root = current.getLeft();
		} else {
			parent.setRight(current.getLeft());
		}
		size--;
		return current;
	}

	/** {@inheritDoc} */
	@Override
	public Iterator inorderIterator() {
		MyQueue inorderSnapshot = new MyQueue();
		if (root != null) {
			Stack<BSTreeNode> inorderStack = new Stack<>();
			BSTreeNode current = root;
			while (current != null || !inorderStack.isEmpty()) {
				while (current != null) {
					inorderStack.push(current);
					current = current.getLeft();
				}
				current = inorderStack.pop();
				inorderSnapshot.enqueue(current.getElement());
				current = current.getRight();
			}
		}
		return inorderSnapshot.iterator();
	}

	/** {@inheritDoc} */
	@Override
	public Iterator preorderIterator() {
		MyQueue preorderSnapshot = new MyQueue();
		if (root != null) {
			Stack<BSTreeNode> preorderStack = new Stack<>();
			preorderStack.push(root);
			while (!preorderStack.isEmpty()) {
				BSTreeNode current = preorderStack.pop();
				preorderSnapshot.enqueue(current.getElement());
				if (current.getRight() != null) {
					preorderStack.push(current.getRight());
				}
				if (current.getLeft() != null) {
					preorderStack.push(current.getLeft());
				}
			}
		}
		return preorderSnapshot.iterator();
	}

	/** {@inheritDoc} */
	@Override
	public Iterator postorderIterator() {
		MyQueue postorderSnapshot = new MyQueue();
		if (root != null) {
			Stack<BSTreeNode> postorderStack = new Stack<>();
			MyStack reverseStack = new MyStack();
			postorderStack.push(root);
			while (!postorderStack.isEmpty()) {
				BSTreeNode current = postorderStack.pop();
				reverseStack.push(current.getElement());
				if (current.getLeft() != null) {
					postorderStack.push(current.getLeft());
				}
				if (current.getRight() != null) {
					postorderStack.push(current.getRight());
				}

			}
			while (!reverseStack.isEmpty()) {
				postorderSnapshot.enqueue(reverseStack.pop());
			}
		}
		return postorderSnapshot.iterator();
	}

}
