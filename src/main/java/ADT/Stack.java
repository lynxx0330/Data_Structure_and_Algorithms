package ADT;

/**
 *
 * @author Justin Chan Lok Hang
 * @param <T>
 */
public class Stack<T> implements StackInterface<T> {
private class Node{
        private final T data;
        
        private Node previous;
        private Node next;
        
        private Node(T data){
            this.data=data;
        }
        
        private void setNextNode(Node node){
            this.next=node;
            this.next.previous=this;
        }
    }
    
    private Node topNode;
    private Node firstNode;
    
    public Stack(){
        this.topNode=null;
    }
    
    @Override
    public void push(T newEntry){
        if (this.topNode==null){
            this.topNode=new Node(newEntry);
            this.firstNode=topNode;
            return;
        }
        
        this.topNode.setNextNode(new Node(newEntry));
        this.topNode=this.topNode.next;
    }
    
    @Override
    public T peek(){
        return this.topNode.data;
    }
    
    @Override
    public T pop(){
        if (isEmpty()) return null;
        T data = this.topNode.data;
        this.topNode=this.topNode.previous;
        return data;
    }
    
    @Override
    public void clear(){
        this.topNode=null;
    }
    
    @Override
    public boolean isEmpty(){
        return this.topNode==null;
    };
    
    @Override
    public String getAllElement(String saperator){
        String str = "";
        Node currentNode=this.firstNode;
        while (currentNode!=null){
            str+=currentNode.data+saperator;
            currentNode=currentNode.next;
        }
        str+="\n";
        return str;
    }
    
    
    //The function below is for printing the elements of a stack in a top-down manner.
    @Override
    public String toString(){
        String str = "";
        Node currentNode=this.topNode;
        while (currentNode!=null){
            str+=currentNode.data;
            str+="\n";
            currentNode=currentNode.previous;
        }
       return str;
    }
}
