////////////////////////// 
// Course: COMP 2113 FA01, 2026 
// Assignment 3
// Author: Connor Nathoo 
// Student ID: 0313874n 
// email address: 0313874n@acadiau.ca
// Date: 2026/10/06
// I certify that this code is my own. 
// I have not broken any rules concerning Academic Dishonesty. 
//////////////////////////

package Assignment3;

class Node {

    // First piece of data
    int value;
    // Second piece of data
    String label;
    // Next node
    Node next;
    // Previous node
    Node previous;

    Node(int value, String label) {
        this.value = value;
        this.label = label;
        this.next = null;
        this.previous = null;
    }
}

public class DoublyLinkedCircularList {

    Node head;

    public DoublyLinkedCircularList() {
        head = null;
    }

    // Add node
    public void add(int value, String label, int index) {

        Node node = new Node(value, label);

        // If the list is empty, make the node the head
        if (head == null) {

            head = node;
            node.next = node;
            node.previous = node;

            return;
        }

        // If the index is 0, add to the front
        if (index == 0) {

            Node last = head.previous;
            node.next = head;
            node.previous = last;
            last.next = node;
            head.previous = node;
            head = node;

            return;
        }


        Node place = head;

        // Find node before insertion point
        for (int i = 0; i < index - 1; i++) {

            place = place.next;

            if (place == head) {
                return;
            }
        }

        node.next = place.next;
        node.previous = place;
        place.next.previous = node;
        place.next = node;
    }

    // Add if no location is given
    public void add(int value, String label) {

        Node node = new Node(value, label);

        // If the list is empty, make he node the head
        if (head == null) {

            head = node;
            node.next = node;
            node.previous = node;

            return;
        }

        Node last = head.previous;
        node.next = head;
        node.previous = last;
        last.next = node;
        head.previous = node;
    }

    // Remove with index
    public void removeIndex(int index) {

        if (head == null) {
            return;
        }

        Node place = head;

        for (int i = 0; i < index; i++) {

            place = place.next;

            if (place == head) {
                return;
            }
        }

        if (place.next == place) {

            head = null;
            return;
        }

        place.previous.next = place.next;
        place.next.previous = place.previous;

        if (place == head) {
            head = place.next;
        }
    }
    // Remove with value
    public void removeValue(int value) {

        if (head == null) {
            return;
        }

        Node place = head;
        
        while (true) {
        	
        	if (place.value == value) {

                if (place.next == place) {

                    head = null;
                    return;
                }

                place.previous.next = place.next;
                place.next.previous = place.previous;

                if (place == head) {
                    head = place.next;
                }

                return;
            }

            place = place.next;
            
            if (place == head) {
            	break;
            }
        }  
    }

    // Traverse, 0 for forwards and 1 for backwards
    public void traverse(int index, int direction) {

    	
    	if (direction == 0) {
    		
    		if (head == null) {
                return;
            }

            Node place = head;

            for (int i = 0; i < index; i++) {

                place = place.next;

                if (place == head) {
                    return;
                }
            }
            
            Node start = place;
            
            while (true) {
            	
            	System.out.println(place.value + ", " + place.label);
            	
            	place = place.next;
            	
            	if (place == start) {
            		break;
            	}
            }
    	}
    	
    	else {
    		
    		if (head == null) {
                return;
            }

            Node place = head;

            for (int i = 0; i < index; i++) {

                place = place.previous;

                if (place == head) {
                    return;
                }
            }
            
            Node start = place.next;
            
            while (true) {
            	
            	System.out.println(place.value + ", " + place.label);
            	
            	place = place.previous;
            	
            	if (place == start) {
            		System.out.println(place.value + ", " + place.label);
            		break;
            	}
            }
    	}
    }

    public static void main(String[] args) {

        DoublyLinkedCircularList list = new DoublyLinkedCircularList();

        // Adding node with no index test
     	list.add(1, "item1");
     	list.add(2, "item2");
    	list.add(3, "item3");
    	list.add(4, "item4");
    	list.add(5, "item5");
     		
    	// Checking list + traverse test
     	list.traverse(0, 0);
     	System.out.println();
     		
     	// Adding node with index test
     	list.add(6, "item6", 1);
     	list.add(7, "item7", 3);
     	list.add(8, "item8", 5);
     	list.add(9, "item9", 7);
     	list.add(10, "item10", 9);
     		
     	// Checking list after adding + second traverse list test
     	list.traverse(0, 0);
     	System.out.println();		
     		
     	// Removing node from index test
     	list.removeIndex(0);
     		
     	// Checking list after removal + third traverse list test
     	list.traverse(0, 0);
     	System.out.println();
     		
     	// Removing node from index test
     	list.removeValue(10);
     				
     	// Checking list after removal + third traverse list test
     	list.traverse(0, 0);
     	
     	// Reversed traverse list test
     	System.out.println();
     	list.traverse(1, 1);
     	// Starting at 1 so the list will be the opposite of the forwards list
     	// If I used 0, Item 6 would  still at the start because it's starting at index 0

        
        
    }
}