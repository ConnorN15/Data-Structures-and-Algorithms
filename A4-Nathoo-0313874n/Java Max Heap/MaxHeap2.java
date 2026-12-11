package Assignment4;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

//////////////////////////
//Course: COMP 2113 FA01, 2026 
//Assignment 4
//Author: Connor Nathoo 
//Student ID: 0313874n 
//email address: 0313874n@acadiau.ca
//Date: 2026/10/20
//I certify that this code is my own. 
//I have not broken any rules concerning Academic Dishonesty. 
//////////////////////////

public class MaxHeap2 {
	
	public static void readFromFile(String filename, ArrayList<Integer> heap) {		
		
		try {
			// Scanner Initialization
			Scanner input = new Scanner(new File(filename));
			
			// Adds items from text file to the Arraylist
			while (input.hasNextInt()) {
				int fileInput = input.nextInt();
				heap.add(fileInput);
			}
		}
		
		catch(FileNotFoundException e){
			System.out.println("File not found");
		}
	}	
	public static void heapify(ArrayList<Integer> heap) {
		for (int i = (heap.size()/2 -1); i>=0; i--) {
			pushDown(i, heap);
		}
	}
	public static int getRoot(ArrayList<Integer> heap) {	
		// Returns heap[0], which is the root
		return heap.get(0);
	}
	public static int removeRoot(ArrayList<Integer> heap) {
		
		// Finds root and last entry
		int root = heap.get(0);
		int last = heap.remove(heap.size() - 1);
		
		if (heap.size() > 0) {
			heap.set(0, last);
			pushDown(0, heap);
		}
		
		return root;	
	}
	public static void pushDown(int index, ArrayList<Integer> heap) {
		
		int size = heap.size();
		
		while(true) {
			int max = index;
			int left = 2*index + 1;
			int right = 2*index + 2;
			
			if (left < size && heap.get(left) > heap.get(max)) {
				max = left;
			}
			
			if (right < size && heap.get(right) > heap.get(max)) {
				max = right;
			}
			
			if (max == index) {
				break;
			}
			
			int temp = heap.get(index);
			heap.set(index, heap.get(max));
			heap.set(max, temp);
			
			index = max;
		}
	}
	public static void bubbleUp(ArrayList<Integer> heap, int index) {
		
		while (index > 0) {
			int parent = (index - 1) / 2;
			
			if (heap.get(index) <= heap.get(parent)) {
				break;
			}
			
			int temp = heap.get(index);
			heap.set(index, heap.get(parent));
			heap.set(parent, temp);
			
			index = parent;
		}
	}
	public static void newValue(ArrayList<Integer> heap, int value) {
		heap.add(value);
		bubbleUp(heap, heap.size() - 1);

	}
	public static void printHeap(ArrayList<Integer> heap) {
		System.out.println(heap);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> heap = new ArrayList<>();
		
		// Reads and stores the numbers fro the file
		readFromFile("numbers.txt", heap);
		
		// Makes the heap
		heapify(heap);
		
		System.out.println("Heap printing test");
		printHeap(heap);
		
		System.out.println("Finding root test");
		System.out.println(getRoot(heap));
		
		System.out.println("Adding number test");
		newValue(heap, 42);
		printHeap(heap);
		
		System.out.println("Remove root test");
		removeRoot(heap);
		printHeap(heap);
		
		

	}

}
