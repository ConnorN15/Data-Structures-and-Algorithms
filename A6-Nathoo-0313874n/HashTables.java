package Assignment6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//////////////////////////
//Course: COMP 2113 FA01, 2026 
//Assignment 6
//Author: Connor Nathoo 
//Student ID: 0313874n 
//email address: 0313874n@acadiau.ca
//Date: 2026/11/03
//I certify that this code is my own. 
//I have not broken any rules concerning Academic Dishonesty. 
//////////////////////////

public class HashTables {
	
	public static int hashFunction(String word, int capacity) {
		
	    int hashValue = 0;
	    
	    // Hash function
	    for (int i = 0; i < word.length(); i++) {
	    	// Hash function uses hash valuex42 + the character value to get a randomish number
	        hashValue = hashValue * 42 + word.charAt(i);
	    }
	    
	    // Last operation before returning the bucket number the string will be placed in
	    return Math.abs(hashValue % capacity);
	}
	
	public static void readFromFile(String filename, ArrayList<ArrayList<String>> table, ArrayList<ArrayList<Integer>> frequencies, int[] size) {		
		
		try {

            File file = new File(filename);
            Scanner input = new Scanner(file);

            // Loops until no entries are left in the txt file
            while (input.hasNext()) {

                String word = input.next();

                word = word.toLowerCase();

                // replaces anything that isn't between a-z in the word using replaceAll
                // Regex expression in replaceAll is used to specify what is removed, and that it is taken from the front and back of the word
                word = word.replaceAll("^[^a-z]+|[^a-z]+$", "");
                
                // Decides what bucket the word is put into
                int bucket = hashFunction(word, table.size());

                boolean found = false;
                // Search for the word in the bucket, and increment the frequency of the word if it is found, while not adding duplicates
                for (int i = 0; i < table.get(bucket).size(); i++) {

                    if (table.get(bucket).get(i).equals(word)) {

                        int currentFrequency = frequencies.get(bucket).get(i);

                        frequencies.get(bucket).set(i, currentFrequency + 1);

                        found = true;
                        break;
                    }
                }

                // If the word isn't found, add it 
                if (found == false) {
                	// Adds word
                    table.get(bucket).add(word);
                    // Adds to frequency
                    frequencies.get(bucket).add(1);
                    size[0]++;
                }
            }
            
            // Closes file
            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("File not found");
        }
	}	
	
	public static void lookup(String word, ArrayList<ArrayList<String>> table, ArrayList<ArrayList<Integer>> frequencies) {

		// Formats the word to work the same as the words entered from the text file are
        word = word.toLowerCase();
        word = word.replaceAll("^[^a-z]+|[^a-z]+$", "");
        
        // Uses the hash function on the new word, since it will end up exactly the same when run through the function
        int bucket = hashFunction(word, table.size());

        // Loops through the hash table while searching for 
        for (int i = 0; i < table.get(bucket).size(); i++) {

        	// If the table is found
            if (table.get(bucket).get(i).equals(word)) {
            	
            	System.out.println(frequencies.get(bucket).get(i));
                return;
            }
        }

        // If the word is not found in the table, print the message
        System.out.println("Word not found");
        return;
    }
	
	public static void printTable(ArrayList<ArrayList<String>> table, ArrayList<ArrayList<Integer>> frequencies) {

		// Loops through buckets
        for (int i = 0; i < table.size(); i++) {
        	
        	// Bucket number (no ln so it doesn't skip to a new line)
            System.out.print("Bucket " + i + ": ");

            // Loops through entries in the bucket
            for (int j = 0; j < table.get(i).size(); j++) {
            	
            	// Data, structured like the assignment, and no ln as mentioned above
                System.out.print("[" + table.get(i).get(j) + ", " + frequencies.get(i).get(j) + "] ");
            }
            
            // New line
            System.out.println();
        }
    }
	
	public static void loadFactor(ArrayList<ArrayList<String>> table, int[] size) {
		
		// Initializing the variables
        int emptyBuckets = 0;
        int largestChain = 0;

        // Loops through the table to find empty buckets and largest chain
        for (int i = 0; i < table.size(); i++) {

        	// Chainsize found by getting the size of the arraylist associated with the bucket
            int chainSize = table.get(i).size();

            // If the fucket is empty, increment empty buckets
            if (chainSize == 0) {
                emptyBuckets++;
            }

            // If the size of the chain is bigger than the largest chain, it becomes the new largest chain
            if (chainSize > largestChain) {
                largestChain = chainSize;
            }
        }

        System.out.println("Empty buckets: " + emptyBuckets);
        System.out.println("Largest chain: " + largestChain);
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub	\
		
		// Initializes the scsnner
	    Scanner input = new Scanner(System.in);

	    // Gets the filename from the user
	    System.out.println("Enter the filename:");
	    String filename = input.nextLine();

	    // Sets the number of buckets
	    int capacity = 10;

	    // Creates the hash table and frequency lists
	    ArrayList<ArrayList<String>> table = new ArrayList<ArrayList<String>>();
	    ArrayList<ArrayList<Integer>> frequencies = new ArrayList<ArrayList<Integer>>();

	    // Keeps track of the size of the Hash Table
	    int[] size = {0};

	    // Initializes the buckets
	    for (int i = 0; i < capacity; i++) {
	        table.add(new ArrayList<String>());
	        frequencies.add(new ArrayList<Integer>());
	    }

	    // Reads from the file and 
	    readFromFile(filename, table, frequencies, size);
	    System.out.println();

	    // Prints the hash table
	    System.out.println("Hash Table:");
	    printTable(table, frequencies);
	    System.out.println();

	    // Prints hash table statistics
	    System.out.println("Hash Table Statistics:");
	    loadFactor(table, size);
	    System.out.println();

	    // Allows the user to look up words
	    System.out.println("Enter a word to look up:");
	    String word = input.nextLine();
	    lookup(word, table, frequencies);

	    // Closes the Scanner
	    input.close();
	}

}
