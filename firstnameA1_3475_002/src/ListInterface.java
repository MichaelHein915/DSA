/**
 * A simple List ADT interface using 1-based indexing for positions.
 *
 * @param <T> the type of elements held in this list
 */
public interface ListInterface<T> {
    /**
     * Adds a new entry to the end of the list.
     * @param newEntry the element to add
     */
    void add(T newEntry);

    /**
     * Adds a new entry at a given 1-based position.
     * Valid positions are in the range [1, getLength() + 1].
     * @param newPosition the 1-based position to insert at
     * @param newEntry the element to insert
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    void add(int newPosition, T newEntry);

    /**
     * Removes the entry at a given 1-based position and returns it.
     * @param givenPosition the 1-based position to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    T remove(int givenPosition);

    /**
     * Removes all entries from the list.
     */
    void clear();

    /**
     * Replaces the entry at a given 1-based position with a new entry and
     * returns the original entry.
     * @param givenPosition the 1-based position to replace
     * @param newEntry the new value to store
     * @return the old value previously at the position
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    T replace(int givenPosition, T newEntry);

    /**
     * Retrieves the entry at a given 1-based position.
     * @param givenPosition the 1-based position to get
     * @return the element at the position
     * @throws IndexOutOfBoundsException if the position is invalid
     */
    T getEntry(int givenPosition);

    /**
     * Returns a new array containing all entries in their current order.
     * @return an array of the list's contents
     */
    T[] toArray();

    /**
     * Tests whether the list contains a given entry using equals().
     * @param anEntry the element to search for
     * @return true if found; false otherwise
     */
    boolean contains(T anEntry);

    /**
     * Returns the number of entries in the list.
     * @return the number of elements
     */
    int getLength();

    /**
     * Returns whether the list has no entries.
     * @return true if empty; false otherwise
     */
    boolean isEmpty();
}
