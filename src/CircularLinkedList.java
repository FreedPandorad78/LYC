public class CircularLinkedList<T>{
    Node<T> head;
    Node<T> tail;
    int size;
    public void createCircularLinkedList(T value){
        Node<T> w=new Node<>();
        w.data=value;
        w.next=w;
        head=tail=w;
        size=1;
    }
    public void insert(T data, int index){
        Node<T> node= new Node<>();
        node.data=data;
        if(head==null){
            createCircularLinkedList(data);
            return;
        }
        if(index==0){
            node.next=head;
            head=node;
            tail=node;
        }
        else if(index>=size){
            node.next=null;
            tail.next=node;
            tail=node;
            node.next=head;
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
            tail.next=head;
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
}
