//https://www.geeksforgeeks.org/problems/lru-cache/1
//we implement LRU Cache using a HashMap<Key,Node> and the Node is doubly linked list
//you will understand once you see the below structure
import java.util.*;
class Node{
    int key;
    int value;
    Node next;
    Node prev;
    Node(int key,int value){
        this.key=key;
        this.value=value;
    }
}
class LRUCache {
    static int cap;
    static HashMap<Integer,Node> hm;
    static Node head,tail;
    LRUCache(int cap) {
        this.cap=cap;
        hm=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    //helper function to insert a node
    public static void insert(Node node){
        node.prev=tail.prev;
        tail.prev.next=node; //or node.prev.next=node
        node.next=tail;
        tail.prev=node;
        //add it to the hashmap
        hm.put(node.key,node); //it references the curr node so we can get it (access it in O(1))
    }
    //helper function to remove a node
    public static void remove(Node node){
        hm.remove(node.key);
        node.prev.next=node.next;
        node.next.prev=node.prev;
        node.next=null;
        node.prev=null;
    }
    public static int get(int key) {
        if(!hm.containsKey(key)) {
            return -1;
        }
        Node node=hm.get(key);
        //remove and add it to the front
        remove(node); 
        insert(node);
        return node.value;
    }
    public static void put(int key, int value) {
        //Case 1: Key already exists
        if(hm.containsKey(key)){
            Node node=hm.get(key);
            remove(node);
            node.value=value;
            insert(node);
            return;
        }
        //Case 2: Cache is full
        if(hm.size()==cap){
            Node least=head.next; //remove the last accessed node and add the new node
            remove(least);
        }
        Node node=new Node(key,value);
        insert(node);
    }
}