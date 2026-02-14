package org.vishal.practice.linkedlist;

public class LinkedList {

    Node head;
    Node tail;
    int length;

    class Node {
        public int value;
        public Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if(length == 0) {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        length++;
    }

    public Node removeLast() {
        if(length == 0) {
            return null;
        }
        Node temp = head;
        Node pre = head;
        while(temp.next != null) {
            pre = temp;
            temp = temp.next;
        }
        tail = pre;
        tail.next = null;
        length--;
        if(length == 0) {
            head = null;
            tail = null;
        }
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if(length == 0) {
            head = newNode;
            tail = newNode;
            length = 1;
            return;
        }
        newNode.next = head;
        head = newNode;
        length++;
    }

    public Node removeFirst() {
        if(length == 0) {
            return null;
        }
        Node temp = head;
        head = head.next;
        temp.next = null;
        length--;
        return temp;
    }

    public void insert(int index, int value) {
        if(index < 0 || index > length) {
            return;
        }

        if(index == 0) {
            prepend(value);
            return;
        }

        if(index == length - 1) {
            append(value);
            return;
        }

        Node temp = head;
        int i = 0;
        Node newNode = new Node(value);
        while(i < index) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        length++;
    }

    public Node remove(int index) {
        if(index < 0 || index > length) {
            return null;
        }

        if(index == 0) {
            return removeFirst();
        }

        if(index == length - 1) {
            return removeLast();
        }

        Node temp = head;
        Node pre = head;
        int i = 0;
        while(i < index) {
            pre = temp;
            temp = temp.next;
            i++;
        }

        pre.next = temp.next;
        temp.next = null;
        length--;

        if(length == 0) {
            head = null;
            tail = null;
        }
        return temp;
    }

    public void reverse() {
        Node prev = null;
        Node curr = head;
        Node next = null;

        while(curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void printList() {
        Node temp = head;
        int i = 0;
        System.out.println("Index\tValue\tNextValue");
        while(temp != null) {
            if(temp.next != null) {
                System.out.println(i + "\t\t" + temp.value + "\t\t" + temp.next.value);
            }
            else {
                System.out.println(i + "\t\t" + temp.value + "\t\tnull");
            }
            temp = temp.next;
            i++;
        }
        System.out.println("Length = " + length);
        assert head != null;
        System.out.println("Head = " + head.value);
        System.out.println("Tail = " + tail.value);
        System.out.println();
    }
}
