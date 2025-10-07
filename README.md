# Linked List Data Structures

A Java implementation of singly and doubly linked list data structures built from scratch, demonstrating fundamental concepts in data structure design and algorithm complexity.

## Overview

This project implements two types of linked lists with custom node classes and comprehensive operations:
- **Singly Linked List**: Each node points to the next node
- **Doubly Linked List**: Each node points to both next and previous nodes

## Features

### Singly Linked List
- Insert nodes at the end (O(1) with tail pointer)
- Delete nodes by value (head, tail, or middle)
- Traverse and print the entire list
- Search functionality
- Performance timing for operations

### Doubly Linked List
- Insert nodes at the end (O(1))
- Delete nodes with improved efficiency (O(1) tail deletion)
- Bidirectional traversal capability
- Previous and next node references

### Interactive Testing Interface
- Menu-driven console application
- Initialize lists with custom size
- Perform operations interactively
- Measure execution time for each operation

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Compilation and Execution

```bash
# Compile all Java files
javac *.java

# Run the test program
java LinkedListTest
```

## 📖 Usage Example

```
How many elements to initiate the list?
N Elements: 5

-----Linked List Test-----
Please choose an option: 
    a. Insert
    b. Delete
    c. Search
    d. Traversal and Print
    e. Exit
> d

<1> -> <2> -> <3> -> <4> -> <5> -> null

Traversal took: 125000 ns
```

## 🏗️ Project Structure

```
.
├── SimplyLinkedList.java    # Singly linked list implementation
├── DoublyLinkedList.java    # Doubly linked list implementation
├── SimpleNode.java          # Node class for singly linked list
├── DoubleNode.java          # Node class for doubly linked list
├── LinkedListTest.java      # Interactive testing interface
└── README.md
```

## 🔍 Key Concepts Demonstrated

### Time Complexity Analysis
| Operation | Singly Linked List | Doubly Linked List |
|-----------|-------------------|-------------------|
| Insert at tail | O(1) | O(1) |
| Delete head | O(1) | O(1) |
| Delete tail | O(n) | O(1) |
| Delete middle | O(n) | O(n) |
| Search | O(n) | O(n) |
| Traverse | O(n) | O(n) |

### Design Decisions
- **Head and Tail Pointers**: Maintained for O(1) insertion at the end
- **Deletion by Value**: Implemented rather than by node reference for practical usability
- **Null Safety**: Comprehensive null checks to prevent crashes
- **Performance Measurement**: Integrated timing using `System.nanoTime()`

💡 What I Learned

Pointer Manipulation: Understanding and implementing node references in Java
Memory Management: How linked lists differ from arrays in memory allocation
Trade-offs: Time vs space complexity considerations between singly and doubly linked lists
Edge Cases: Handling empty lists, single-element lists, and boundary conditions
Algorithm Analysis: Practical experience with Big O notation and performance measurement

🛠️ Future Enhancements

 Implement circular linked list variant
 Add sorting algorithms (merge sort, insertion sort)
 Implement iterator pattern
 Add visualization of list operations
 Create comprehensive JUnit test suite
 Implement generic types for any data type support

📝 License
This project is open source and available for educational purposes.
👤 Author
Chase Hughes

Created: October 2025
Purpose: Educational project demonstrating data structure implementation
