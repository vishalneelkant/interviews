package org.vishal.practice.linkedlist;

public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList(1);
        list.append(2);
        list.append(3);

        list.printList();

//        list.removeLast();

//        list.printList();

        list.prepend(4);
        list.printList();

//        list.removeFirst();
//        list.printList();

        list.insert(2,5);
        list.printList();

        list.insert(0,6);
        list.printList();

        list.remove(2);
        list.printList();

        list.reverse();
        list.printList();
    }
}