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
	// 
	Node next;
		
	Node(int value, String label) {
		this.value = value;
		this.label = label;
		this.next = null;
	}
}

public class SinglyLinkedList {
	
	Node head;
	
	public SinglyLinkedList() {
		head = null;
	}

	// Add node
	public void add(int value, String label, int index) {
		
		
		Node node = new Node(value, label);
		
		// If index is 0, add to front
		if (index == 0) {
			node.next = head;
			head = node;
			return;
		}
		
		Node place = head;
		
		for (int i = 0; i < index-1; i++) {
			
			// If at the end of the array, stops
			if(place == null) {
				return;
			}

			// Moves place in array to the next item in the linked list
			place = place.next;		
		}
		
		// If the loops ends at the last index of the list, stop
		if(place == null) {
			return;
		}
		
		// Inserts the new node
		node.next = place.next;
		place.next = node;
	}
	
	// Add node if no location is given
	public void add(int value, String label) {
		
		Node node = new Node(value, label);
			
		// If the list is empty, mae the new node the head
		if (head == null) {
			head = node;
			return;
		}
		

		Node place = head;
		
		// Finds the last node in the list
		while (place.next != null) {
			place = place.next;
		}
		
		place.next = node;
	}
	// Remove node from index
	public void removeIndex(int index) {
		
		// If the list is already empty, return without doing anything
	    if (head == null) {
	        return;
	    }
	    
	    // If removing index 0, remove the current head
	    if (index == 0) {
	        head = head.next;
	        return;
	    }

	    Node place = head;
	    
	    for (int i = 0; i < index - 1; i++) {

	        if (place.next == null) {
	            return;
	        }

	        place = place.next;
	    }

	    // If the loops ends at the last index of the list, stop
	    if (place.next == null) {
	        return;
	    }

	    place.next = place.next.next;
	}
	
	// Remove node from int value
	public void removeValue(int value) {
		
		// If the list is already empty, return without doing anything
	    if (head == null) {
	        return;
	    }
	    
	    // If removing index 0, remove the current head
	    if (head.value == 0) {
	        head = head.next;
	        return;
	    }

	    Node place = head;
	    
	    while (place.next != null) {

	        if (place.next.value == value) {
	            place.next = place.next.next;
	            return;
	        }

	        place = place.next;
	    }	    
		
	}
	
	// Traverse list
	public void traverse(int index) {
		
		Node place = head;

        // Move to starting location
        for (int i = 0; i < index; i++) {

            if (place == null) {
                return;
            }

            place = place.next;
        }

        // Traverse to end
        while (place != null) {

            System.out.println(place.value + ", " + place.label);

            place = place.next;
        }				
	}
	
	public static void main(String[] args) {

		SinglyLinkedList list = new SinglyLinkedList();
		// Adding node with no index test
		list.add(1, "item1");
		list.add(2, "item2");
		list.add(3, "item3");
		list.add(4, "item4");
		list.add(5, "item5");
		
		// Checking list + traverse test
		list.traverse(0);
		System.out.println();
		
		// Adding node with index test
		list.add(6, "item6", 1);
		list.add(7, "item7", 3);
		list.add(8, "item8", 5);
		list.add(9, "item9", 7);
		list.add(10, "item10", 9);
		
		// Checking list after adding + second traverse list test
		list.traverse(0);
		System.out.println();		
		
		// Removing node from index test
		list.removeIndex(0);
		
		// Checking list after removal + third traverse list test
		list.traverse(0);
		System.out.println();
		
		// Removing node from index test
		list.removeValue(10);
				
		// Checking list after removal + third traverse list test
		list.traverse(0);
		
		
		
	}

}
