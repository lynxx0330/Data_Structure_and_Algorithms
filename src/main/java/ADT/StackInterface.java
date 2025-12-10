package ADT;

/**
 * 
 * * @author lynxs
 * * @param <T>
 */
public interface StackInterface<T> {

    public void push(T newEntry);

    public T pop();

    public T peek();

    public boolean isEmpty();

    public void clear();
    
    public String getAllElement(String saperator);
} // end StackInterface
