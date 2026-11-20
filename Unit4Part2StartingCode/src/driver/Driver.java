package driver;

import java.util.Date;

import implementation.MyDList;

/**
 * Demonstration driver for the {@link MyDList} doubly linked list implementation.
 * <p>
 * This program exercises the core operations of a doubly linked list storing
 * {@code String} elements. It is intended to visually demonstrate correct list
 * behavior through printed output rather than automated testing.
 * </p>
 * <p>
 * The following operations are demonstrated:
 * </p>
 * <ul>
 *   <li>Adding elements at the front, end, and a specific index</li>
 *   <li>Removing elements from the front, end, and a specific index</li>
 *   <li>Retrieving elements by index</li>
 *   <li>Inspecting head and tail elements</li>
 *   <li>Tracking list size changes</li>
 * </ul>
 */
public class Driver
{

    /**
     * Program entry point.
     * <p>
     * Creates a {@link MyDList} instance and performs a sequence of list
     * operations while printing results to standard output. The output allows
     * the developer to observe how the list structure changes over time and to
     * verify the correctness of each operation.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args)
    {
        // Doubly linked list used for demonstrating list operations
        MyDList dList = new MyDList();

        // Add elements to the list
        dList.addFirst("Bob");
        dList.addFirst("Alice");
        dList.addLast("David");
        dList.addLast("Eve");
        dList.addLast("Frank");
        dList.add(2, "Charlie");

        System.out.println("Jeremy Wlasitz " + new Date());
        
        // Display list contents after additions
        for (int i = 0; i < dList.size(); i++)
        {
            System.out.println("List after adds: " + dList.get(i));
        }

        // Remove and display the first element
        System.out.println("RemoveFirst: " + dList.removeFirst());

        // Remove and display the last element
        System.out.println("RemoveLast: " + dList.removeLast());

        // Remove and display the element at index 2
        System.out.println("Remove 1: " + dList.remove(1));

        // Display current size of the list
        System.out.println("Size: " + dList.size());
        
        // Update the element at index
        System.out.println("Set 0: " + dList.set(0, "Bub"));

        // Display the head element
        System.out.println("Head: " + dList.getHead().getElement());

        // Display the tail element
        System.out.println("Tail: " + dList.getTail().getElement());
        
    }
    
}