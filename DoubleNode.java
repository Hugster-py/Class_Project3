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

//this node can point to its next and previous neighbor
public class DoubleNode {
    int data;
    DoubleNode nextNode;
    DoubleNode prevNode;

    //constructors
    public DoubleNode(int data) {
        this.data = data;
    }
    public DoubleNode(){
        this.data = 0;
        this.nextNode = null;
        this.prevNode = null;
    }

    //Setters and Getters
    public void setNextNode(DoubleNode nextNode) {
        this.nextNode = nextNode;
    }
    public DoubleNode getNextNode() { return nextNode; }
    public void setPrevNode(DoubleNode prevNode) { this.prevNode = prevNode; }
    public DoubleNode getPrevNode() {
        return prevNode;
    }
    public int getData() {
        return data;
    }
    public void setData(int data) {
        this.data = data;
    }
}

