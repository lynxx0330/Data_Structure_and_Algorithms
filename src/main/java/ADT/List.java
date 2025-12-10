package ADT;

import Utility.MergeSortAlgorithm;
import java.io.Serializable;
import java.util.Iterator;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 *
 * @author Justin Chan Lok Hang
 * @param <T>
 */
public class List<T> implements ListInterface< T>, Iterable<T>, Serializable {

    //private String name;
    private T[] array = (T[]) (new Object[0]);

    @Override
    public Iterator<T> iterator() {
        return new ListIterator();
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        Iterable.super.forEach(action);
    }

    private class ListIterator implements Iterator<T> {

        private int nextIndex = 0;

        @Override
        public boolean hasNext() {
            return nextIndex < getLength();
        }

        @Override
        public T next() {
            if (!hasNext()) {
                return null;
            }
            return array[nextIndex++];
        }
    }

    /**
     * Creates a new list of type T that has the elements that are passed into
     * the list.
     *
     * @param elements
     *
     */
    public List(T... elements) {
        //Add all the elements that are passed in into the underlying array.
        this.array = elements;
    }

    /**
     * Insert i at position newEntry of the list.
     *
     * @param i
     * @param newEntry
     */
    @Override
    public void insert(int i, T newEntry) {
        if (i < 0 || i > this.getLength()) {
            throw new IndexOutOfBoundsException("i must be between 0 and the number of elements in the list inclusively.");
        }

        T[] newArray = (T[]) new Object[this.array.length + 1];

        //Copy all the elements that is before index i from this.array into newArray.
        int arrayIndex;
        for (arrayIndex = 0; arrayIndex <= i - 1; arrayIndex = arrayIndex + 1) {
            newArray[arrayIndex] = this.array[arrayIndex];
        }

        //Set the element at index i to be equal to newEntry.
        newArray[i] = newEntry;

        //Because index 0 to index i was already occupied in newArray, newArrayIndex has
        // to start at i+1.
        var newArrayIndex = i + 1;

        //Copy all the remaining elements.
        for (; arrayIndex < this.array.length; arrayIndex = arrayIndex + 1) {
            newArray[newArrayIndex] = this.array[arrayIndex];
            newArrayIndex += 1;
        }

        this.array = newArray;
    }

    @Override
    public void add(T newEntry) {
        this.insert(this.getLength(), newEntry);
    }

    @Override
    public T remove(int i) {
        if (i < 0 || i > this.getLength() - 1) {
            throw new IndexOutOfBoundsException("i must be between 0 and the (number of elements in the list - 1) inclusively.");
        }

        T[] newArray = (T[]) new Object[array.length - 1];

        //Copy all the elements that is before index i from this.array into newArray.
        int arrayIndex;
        for (arrayIndex = 0; arrayIndex <= i - 1; arrayIndex = arrayIndex + 1) {
            newArray[arrayIndex] = this.array[arrayIndex];
        }

        T elementThatWasRemoved = this.array[i];
        var newArrayIndex = i;

        //Copy the remaining elements.
        //arrayIndex=arrayIndex+1 in the initialization because we want to skip the index of the element that is to be deleted.
        for (arrayIndex = arrayIndex + 1; arrayIndex < this.array.length; arrayIndex = arrayIndex + 1) {
            newArray[newArrayIndex] = this.array[arrayIndex];
            newArrayIndex++;
        }

        this.array = newArray;
        return elementThatWasRemoved;
    }

    @Override
    public T remove(Function<T, Boolean> func) {
        T[] newArray = (T[]) new Object[array.length - 1];
        T elementToBeRemoved = null;
        int newArrayIndex = 0;
        try {
            for (int i = 0; i < this.getLength(); i++) {
                if (func.apply(this.array[i]) == true) {
                    elementToBeRemoved = this.array[i];
                    continue;
                }
                newArray[newArrayIndex] = this.array[i];
                newArrayIndex += 1;
            }
        } catch (IndexOutOfBoundsException e) {
            return null;
        }

        this.array = newArray;

        return elementToBeRemoved;
    }

    @Override
    public T removeLast() {
        return this.remove(this.getLength() - 1);
    }

    @Override
    public void clear() {
        array = (T[]) new Object[0];
    }

    @Override
    public void replace(int i, T newEntry) {
        if (i < 0 || i > this.getLength() - 1) {
            throw new IndexOutOfBoundsException("i must be between 0 and the (number of elements in the list - 1) inclusively.");
        }

        array[i] = newEntry;
    }

    @Override
    public T getElement(int i) {
        if (i < 0 || i > this.getLength() - 1) {
            throw new IndexOutOfBoundsException("i must be between 0 and the (number of elements in the list - 1) inclusively.");
        }
        return array[i];
    }

    @Override
    public boolean contains(T entry) {
        return this.getIndexOf(entry) > -1;
    }

    @Override
    public int getIndexOf(T entry) {
        for (int i = 0; i < this.getLength(); i++) {
            T element = this.array[i];
            if (element.equals((T) entry)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public T find(Function<T, Boolean> func) {
        for (T element : this.array) {
            Boolean result = func.apply(element);
            if (result == true) {
                return element;
            }
        }
        return null;
    }

    @Override
    public ListInterface<T> filter(Function<T, Boolean> func) {
        ListInterface<T> newList = new List();
        for (T element : this.array) {
            Boolean result = func.apply((T) element);
            if (result == true) {
                newList.add(element);
            }
        }
        return newList;
    }

    @Override
    public ListInterface<T> intersect(ListInterface<T> anotherList) {
        ListInterface<T> newList = new List();
        for (T element : this.array) {
            if (anotherList.contains(element) && !newList.contains(element)) {
                newList.add(element);
            }
        }
        return newList;
    }

    @Override
    public ListInterface<T> union(ListInterface<T> anotherList) {
        List<T> newList = new List();
        for (T element : this.array) {
            if (!newList.contains(element)) {
                newList.add(element);
            }
        }

        for (T element : (List<T>) anotherList) {
            if (!newList.contains(element)) {
                newList.add(element);
            }
        }
        return newList;
    }

    @Override
    public int getLength() {
        return this.array.length;
    }

    @Override
    public boolean isEmpty() {
        return this.getLength() == 0;
    }

    @Override
    public boolean isFull() {

        return false;
    }

    @Override
    public String toString() {
        String result = "";

        for (int i = 0; i < this.getLength(); i++) {
            result += array[i];
            if (i < this.getLength() - 1) {
                result = result + " ,";
            }
        }
        return result;
    }

    @Override
    public void sort(BiFunction<T, T, Boolean> comparisonFunction) {
        this.array = MergeSortAlgorithm.mergeSort(this.array, comparisonFunction);
    }

}
