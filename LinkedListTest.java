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
import java.util.Scanner;


public class LinkedListTest {

    public static void main(String[] arg){

        //var declarations
        int N = 0;
        boolean exit = false;
        char answer;
        Scanner scnr = new Scanner(System.in);
        SimplyLinkedList simpleList = new SimplyLinkedList();
        DoublyLinkedList doublyList = new DoublyLinkedList();
        boolean searchBool = false;
        boolean doubleSearchBool = false;

        //initilizing list
        System.out.println("How many elements to initiate the list?");
        System.out.print("N Elements: ");
        N = scnr.nextInt();
        System.out.println("\n");

        for(int i = 0; i < N; i++){
            SimpleNode node = new SimpleNode(i+1);
            DoubleNode doubleNode = new DoubleNode(i+1);
            simpleList.insertNode(node);
            doublyList.insertNode(doubleNode);
        }

        //menu loop
        while(!exit){

            //menu options and choosing
            System.out.println("\n-----Linked List Test-----");
            System.out.println("Please choose an option: ");
            System.out.println("    a. Insert");
            System.out.println("    b. Delete");
            System.out.println("    c. Search");
            System.out.println("    d. Traversal and Print");
            System.out.println("    e. Exit");
            answer = scnr.next().charAt(0);

            //inserts, with an option how many elements to insert
            if(answer == 'a'){
                System.out.println("How many elements to insert?");
                N = scnr.nextInt();
                for(int i = 1; i < N+1; i++){
                    SimpleNode node = new SimpleNode(simpleList.getTail().getData()+i);
                    DoubleNode doubleNode = new DoubleNode(simpleList.getTail().getData()+i);
                    simpleList.insertNode(node);
                    doublyList.insertNode(doubleNode);
                }
            }
            //deletion, with options to delete first, delete last, or by a specific element
            else if(answer == 'b'){
                System.out.println("Deletion Options:");
                System.out.println("    a. Delete First");
                System.out.println("    b. Delete Last");
                System.out.println("    c. Delete Specific");

                answer = scnr.next().charAt(0);
                if(answer == 'a'){
                    simpleList.deleteNode(simpleList.getHead().getData());
                    doublyList.deleteNode(doublyList.getHead().getData());
                }
                else if(answer == 'b'){
                    simpleList.deleteNode(simpleList.getTail().getData());
                    doublyList.deleteNode(doublyList.getTail().getData());
                }
                else{
                    System.out.println("What node to delete?");
                    System.out.println("Delete Node: ");
                    N = scnr.nextInt();
                    simpleList.deleteNode(N);
                    doublyList.deleteNode(N);
                }

            }
            //search for a specific element
            else if(answer == 'c') {
                //setting up
                System.out.println("What element to find?");
                System.out.print("Element: ");
                N = scnr.nextInt();

                //simple search timer
                long simpleSearchTimeStart = System.nanoTime();
                searchBool = simpleList.searchNode(simpleList.getHead(), N);
                long simpleSearchTimeEnd = System.nanoTime();

                //double search timer
                long doubleSearchTimeStart = System.nanoTime();
                doubleSearchBool = doublyList.searchNode(doublyList.getHead(), N);
                long doubleSearchTimeEnd = System.nanoTime();

                //maths
                long doubleSearchTime = doubleSearchTimeEnd-doubleSearchTimeStart;
                long simpleSearchTime = (simpleSearchTimeEnd - simpleSearchTimeStart);

                //prints
                if (searchBool && doubleSearchBool) {
                    System.out.println("Element found in simple List!\nIt took " + simpleSearchTime +" nano_seconds.");
                    System.out.println("Element found in double List!\nIt took " + doubleSearchTime +" nano_seconds.");
                } else {
                    System.out.println("Element not found in simple List! :(\nIt took " + simpleSearchTime+ " nano_seconds.");
                    System.out.println("Element not found in double List! :(\nIt took " + doubleSearchTime+ " nano_seconds.");
                }
            }
            //traverse and print the list
            else if(answer == 'd'){
                simpleList.traverseList(simpleList.getHead());
                System.out.println(" ");
                doublyList.traverseList(doublyList.getHead());
            }
            //exit the menu loop
            else if(answer == 'e'){
                exit = true;
            }

        }

    }
}
