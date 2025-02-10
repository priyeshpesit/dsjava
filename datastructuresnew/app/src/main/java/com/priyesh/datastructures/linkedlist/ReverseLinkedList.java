package com.priyesh.datastructures.linkedlist;

class LinkedListNode<T> {
    public T data;
    public LinkedListNode<T> next;
    // LinkedListNode() will be used to make a LinkedListNode type object.
    public LinkedListNode(T data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList<T> {
    public LinkedListNode<T> head;
    // constructor will be used to make a LinkedList type object
    public LinkedList() {
        this.head = null;
    }
    // The insertNodeAtHead method will insert a LinkedListNode at head
    // of a linked list.
    public void insertNodeAtHead(LinkedListNode<T> node) {
        if (this.head == null) {
            this.head = node;
        } else {
            node.next = this.head;
            this.head = node;
        }
    }
    // The createLinkedList method will create the linked list using the
    // given integer array with the help of InsertAthead method.
    public void createLinkedList(T[] lst) {
        for (int i = lst.length - 1; i >= 0; i--) {
            LinkedListNode<T> newNode = new LinkedListNode<T>(lst[i]);
            insertNodeAtHead(newNode);
        }
    }
}

class PrintList<T>
{
    public void printListWithForwardArrow(LinkedListNode<T> head)
    {
        LinkedListNode<T> temp = head;
        
        while (temp != null) {
            System.out.print(temp.data); // print node value
            temp = temp.next;
            if (temp != null) {
                System.out.print(" → ");
            }
        }
        // if this is the last node, print null at the end
        System.out.print(" → null ");
    }
}


public class ReverseLinkedList {

    public static LinkedListNode<Integer> reverse(LinkedListNode<Integer> head) {
        // To reverse a linked list, we need to keep track of three things
        LinkedListNode<Integer> previous = null; // Maintain track of the previous node
        LinkedListNode<Integer> current = head; // The current node
        LinkedListNode<Integer> nextNode = null; // The next node in the list
        // Reversal process

        // 10 → 20 → 30 → 40 → 50
        /*
             while(curr!=null){
               nectNode = curr.next
               current.next = previuos
               previous = current
               current = nextnode
             }
         */               
        while (current != null) {
            nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }
        // Set the last element as the new head node
        head = previous;

        return head;
    }

    public static void main(String[] args) {
        Integer[][] input = {
            {10, 20, 30, 40, 50},
            {-1, -2, -3, -4, -5, -6},
            {3, 2, 1},
            {12},
            {1, 2},

            
        };

        for (int i = 0; i < input.length; i++) {
			LinkedList<Integer> inputLinkedList = new LinkedList<Integer>();
            inputLinkedList.createLinkedList(input[i]);
            System.out.print((i + 1) + ".\tInput linked list: ");
            PrintList<Integer> printLinkedList = new PrintList<Integer>();
            printLinkedList.printListWithForwardArrow(inputLinkedList.head);
            System.out.print("\n\tReverse linked list: ");
            printLinkedList.printListWithForwardArrow(reverse(inputLinkedList.head));
            System.out.println();
            System.out.println(new String(new char[100]).replace('\0', '-'));
        }
    }
}