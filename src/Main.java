import org.w3c.dom.Node;

import java .util.*;
public class Main {
    Node head;
    private int size;
    Main(){
        this.size=0;
    }
    class Node{
        String data;
        Node next;

        Node(String data){
            this.data=data;
            this.next=null;
            size++;
        }
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("the list is empty");
            return;
        }
        size--;
        head = head.next;
    }

    public void deleteLast(){
        if(head== null){
            System.out.println("the list is empty");
            return;
        }
        size--;
        if(head.next==null){
            head=null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next!=null){
            secondLast =secondLast.next;
            lastNode = lastNode.next;
        }
        secondLast.next = null;
    }

    public void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next!= null){
            curr = curr.next;
        }
        curr.next = newNode;
    }
    public void printscrn(){
        Node curr = head;
        while (curr!= null){
            System.out.print(curr.data+"-->");
            curr = curr.next;
        }
        System.out.println("null");

    }
    public int getSize(){
        return size;
    }
    public static void main(String[] args){
        Main list = new Main();
        list.addLast("a");
        list.addLast("b");
        list.addLast("c");
        list.addLast("d");
        list.printscrn();
        list.deleteLast();

        System.out.println(list.getSize());

    }

}