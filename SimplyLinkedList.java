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
public class SimplyLinkedList {

    private SimpleNode head;
    private SimpleNode tail;

    //constructor
    public SimplyLinkedList() {
        head = null;
        tail = null;
    }

    //Insert node adds new node to end of list
    public void insertNode(SimpleNode node) {
        //set as head if none
        if (head == null) {
            head = node;
            tail = node;
            head.setNextNode(tail);

        }
        //adds to end and moves tail
        else {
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
            }
            return;
        }
        if(tail.getData() == nodeData) {
            SimpleNode temp = head;
            while(temp.getNextNode() != tail) {
                temp = temp.getNextNode();
            }
            tail = temp;
            temp.setNextNode(null);
            return;
        }
        SimpleNode temp = head;
        while(temp.getNextNode() != null && temp.getNextNode().getData() != nodeData) {
            temp = temp.getNextNode();
        }
        if(temp.getNextNode() == null) {
            System.out.println("Node with value " + nodeData + " not found");
            return;
        }
        temp.setNextNode(temp.getNextNode().getNextNode());
    }


   //searches for node by looking at the data of each node and then moving forward.
    public boolean searchNode(SimpleNode node, int targetData) {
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
    public void traverseList(SimpleNode node) {
        while(node.getNextNode() != null) {
            System.out.print("<"+node.getData()+"> -> ");
            node = node.getNextNode();
        }
        System.out.print("<"+node.getData()+">");
    }

    //returns the head or tail node for manipulation
    public SimpleNode getHead() {
        return head;
    }
    public SimpleNode getTail(){
        return tail;
    }
}
