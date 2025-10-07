/**
 * ========================================
 * Linked List Implementation Project
 * ========================================
 * Author: Chase Hughes
 * Date: October 7, 2025
 *
 *
 * Description:
 * Implementation of singly and doubly linked list data structures
 * with basic operations including insertion, deletion, traversal,
 * and search functionality. Includes performance timing comparisons.
 *
 * Copyright (c) 2025 chughes. All rights reserved.
 * ========================================
 */
public class DoublyLinkedList {

    private DoubleNode head;
    private DoubleNode tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    //Insert node adds new node to end of list
    public void insertNode(DoubleNode node) {
        if (head == null) {
            head = node;
            tail = node;
            node.setPrevNode(null);
            node.setNextNode(null);
        }
        else {
            node.setPrevNode(tail);
            node.setNextNode(null);
            tail.setNextNode(node);
            tail = node;
        }
    }

    //deletes head, tail, or specific node
    public void deleteNode(int nodeData) {
        if(head == null) {
            System.out.println("List is empty");
            return;
        }
        if(head.getData() == nodeData) {
            head = head.getNextNode();
            if(head == null) {
                tail = null;
            } else {
                head.setPrevNode(null);
            }
            return;
        }
        if(tail.getData() == nodeData) {
            tail = tail.getPrevNode();
            if(tail == null) {
                head = null;
            } else {
                tail.setNextNode(null);
            }
            return;
        }
        DoubleNode temp = head;
        while(temp != null && temp.getData() != nodeData) {
            temp = temp.getNextNode();
        }
        if(temp == null) {
            System.out.println("Node with value " + nodeData + " not found");
            return;
        }
        DoubleNode prevNode = temp.getPrevNode();
        DoubleNode nextNode = temp.getNextNode();
        if(prevNode != null) {
            prevNode.setNextNode(nextNode);
        }
        if(nextNode != null) {
            nextNode.setPrevNode(prevNode);
        }
    }


    //searches for node by looking at the data of each node and then moving forward.
    public boolean searchNode(DoubleNode node, int targetData) {
        while(node != null) {
            if (node.getData() == targetData) {
                return true;
            } else {
                node = node.getNextNode();
            }
        }
        return false;
    }

    //simple printing of the list
    public void traverseList(DoubleNode node) {
        while(node.getNextNode() != null) {
            System.out.print("<"+node.getData()+"> <-> ");
            node = node.getNextNode();
        }
        System.out.print("<"+node.getData()+">");
    }

    public DoubleNode getHead(){ return head; }
    public DoubleNode getTail(){ return tail; }
}
