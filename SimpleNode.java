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

//this is a simple node that just points to its next neighbor for a simply linked list.
public class SimpleNode {

    private int data;
    private SimpleNode nextNode;

    //constructors
    public SimpleNode(int data) {
        this.data = data;
    }
    public SimpleNode(){
        this.data = 0;
        this.nextNode = null;
    }

    //Setters and Getters
    public void setNextNode(SimpleNode nextNode) {
        this.nextNode = nextNode;
    }
    public SimpleNode getNextNode() {
        return nextNode;
    }
    public int getData() {
        return data;
    }
    public void setData(int data) {
        this.data = data;
    }
}
