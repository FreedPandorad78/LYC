public class SingleLinkedList<T>{
    private Node<T> head;
    private Node<T> tail;
    private int size;
    public Node createSingleLinkedList(T data) {
        head=new Node<T>();
        head.data=data;
        tail=head;
        size=1;
        return head;
    }
    public void insert(T data, int index){
        Node<T> node= new Node<>();
        node.data=data;
        if(head==null){
            createSingleLinkedList(data);
            return;
        }
        if(index==0){
            node.next=head;
            head=node;
        }
        else if(index>=size){
            node.next=null;
            tail.next=node;
            tail=node;
        }
        else{
            Node<T> temp=head;
            for(int i=0;i<index-1;i++){
                temp=temp.next;
            }
            Node<T> nextNode=temp.next;
            temp.next=node;
            node.next=nextNode;
        }
        size++;
    }
    public void clear(){
        head=null;
        tail=null;
        size=0;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public void delete(int index){
        if(isEmpty()){
            IO.println("Lista vacia");
            return;
        }
        if(index==0){
            head=head.next;
            size--;
        }
        else if(index>=size-1){
            Node<T> tempNode=head;
            for(int i=0;i<size-1;i++){
                tempNode=tempNode.next;
            }
            if(tempNode==head){
                tail=head=null;
                size--;
                return;
            }
            tempNode.next=null;
            tail=tempNode.next;
            size--;
        }
        else{
            Node<T> tempNode=head;
            for(int i=0;i<index-1;i++){
                tempNode=tempNode.next;
            }
            tempNode.next=tempNode.next.next;
            size--;
        }
    }
    public void show(){
        Node<T> tempNode=head;
        while(tempNode!=null){
            IO.print(tempNode.data+"-->");
            tempNode=tempNode.next;
        }
    }
}
