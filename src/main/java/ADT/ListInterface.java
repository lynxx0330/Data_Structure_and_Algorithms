package ADT;

import java.util.function.BiFunction;
import java.util.function.Function;



/**
 *
 * @author Justin Chan Lok Hang
 * @version 1.0
 * @param <T>
 */
public interface ListInterface<T> {
    public void add(T newEntry);
    public void insert(int i, T newEntry);
    public T remove(int i);
    public T removeLast();
    public void clear();
    public void replace(int i, T newEntry);
    public T getElement(int i);
    public boolean contains(T entry);
    public int getLength();
    public boolean isEmpty();
    public boolean isFull();
    public int getIndexOf(T entry);
    public T find(Function<T,Boolean> func);
    public T remove(Function<T,Boolean> func);
   public void sort(BiFunction<T,T,Boolean> comparisonFunction);
   public ListInterface<T> filter(Function<T,Boolean> func);
   public ListInterface<T> intersect(ListInterface<T> anotherList);
   public ListInterface<T> union(ListInterface<T> anotherList);
}
