package Assignment7;
import java.util.Random;
import java.util.ArrayList;

public class sort {
	

	// For initial call
	public static void quicksort(ArrayList<Integer> array) {
        quicksort(array, 0, array.size() - 1);
    }

	// Overrides when given all argumanets
    private static void quicksort(ArrayList<Integer> array, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(array, low, high);

            quicksort(array, low, pivotIndex - 1);
            quicksort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(ArrayList<Integer> array, int low, int high) {

    	// Initializing random object
    	Random random = new Random();
    	
        // Gets random pivot
        int randomIndex = low + random.nextInt(high - low + 1);

        // Swaps tnhe pivot with last item
        int temp = array.get(randomIndex);
        array.set(randomIndex, array.get(high));
        array.set(high, temp);
        
        
        // Finds pivot
        int pivot = array.get(high);

        
        // Everything lower to the left, higher to the right
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (array.get(j) <= pivot) {

                i++;

                // Swap elements
                temp = array.get(i);
                array.set(i, array.get(j));
                array.set(j, temp);
            }
        }

        // Moves pivot into correct position
        temp = array.get(i + 1);
        array.set(i + 1, array.get(high));
        array.set(high, temp);

        return i + 1;
    }
    
    public static ArrayList<Integer> mergesort(ArrayList<Integer> array) {

        // Base case (When the lists are of size 1)
        if (array.size() <= 1) {
            return array;
        }

        int middle = array.size() / 2;

        // Left and Rigt sub arrays
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();

        // Filling left array
        for (int i = 0; i < middle; i++) {
            left.add(array.get(i));
        }

        // Filling right array
        for (int i = middle; i < array.size(); i++) {
            right.add(array.get(i));
        }

        // Calling mergesort on both halves
        left = mergesort(left);
        right = mergesort(right);

        // Merge left and right
        return merge(left, right);
    }
    
    
    private static ArrayList<Integer> merge(ArrayList<Integer> left, ArrayList<Integer> right) {

        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        // Compares the  elements from both lists
        while (i < left.size() && j < right.size()) {

            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i));
                i++;
            } 
            
            else {
                result.add(right.get(j));
                j++;
            }
        }

        // Adds remaining elements from left
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        // Adds remaining elements from right
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }


    public static void compareSortingAlgorithms() {

    	// Initializing random object
    	Random generator = new Random();
        int size = 0;
    	
        // Size 10
        
    	size = 10;
    	// New array
    	ArrayList<Integer> array = new ArrayList<>();
    	
    	// Fills array in a loop
    	for (int i = 0; i < size; i++) {
            array.add(generator.nextInt(100));
        }
    	
    	// Copy array for mergeSort
    	ArrayList<Integer> arrayMerge = new ArrayList<>(array);
    	
    	// Measure QuickSort time
    	// Start time
    	long start = System.nanoTime();

    	// Sort array
        quicksort(array);

        // End time
        long end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        long quickTime = end - start;
        
        // Measure mergeSort time
        // Start time
    	start = System.nanoTime();

    	// Sort array
        mergesort(arrayMerge);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        long mergeTime = end - start;
        
        // Results from size 10
        System.out.println("QuickSort size 10 sort time " + quickTime + " nanoseconds");
        System.out.println("MergeSort size 10 sort time " + mergeTime + " nanoseconds");
        
    	
    	
        // Size 100
        
        size = 100;
    	// New array
    	ArrayList<Integer> array2 = new ArrayList<>();
    	
    	// Fills array in a loop
    	for (int i = 0; i < size; i++) {
            array2.add(generator.nextInt(100));
        }
    	
    	// Copy array for mergeSort
    	ArrayList<Integer> arrayMerge2 = new ArrayList<>(array2);
    	
    	// Measure QuickSort time
    	// Start time
    	start = System.nanoTime();

    	// Sort array
        quicksort(array2);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        quickTime = end - start;
        
        // Measure mergeSort time
        // Start time
    	start = System.nanoTime();

    	// Sort array
    	mergesort(arrayMerge2);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        mergeTime = end - start;
        
        // Results from size 100
        System.out.println("QuickSort size 100 sort time " + quickTime + " nanoseconds");
        System.out.println("MergeSort size 100 sort time " + mergeTime + " nanoseconds");
        
        
        
        // Size 1000
        size = 1000;
    	// New array
    	ArrayList<Integer> array3 = new ArrayList<>();
    	
    	// Fills array in a loop
    	for (int i = 0; i < size; i++) {
            array3.add(generator.nextInt(100));
        }
    	
    	// Copy array for mergeSort
    	ArrayList<Integer> arrayMerge3 = new ArrayList<>(array3);
    	
    	// Measure QuickSort time
    	// Start time
    	start = System.nanoTime();

    	// Sort array
        quicksort(array3);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        quickTime = end - start;
        
        // Measure mergeSort time
        // Start time
    	start = System.nanoTime();

    	// Sort array
    	mergesort(arrayMerge3);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        mergeTime = end - start;
        
        // Results from size 1000
        System.out.println("QuickSort size 1000 sort time " + quickTime + " nanoseconds");
        System.out.println("MergeSort size 1000 sort time " + mergeTime + " nanoseconds");
        

        
        // Size 10000
        size = 10000;
    	// New array
    	ArrayList<Integer> array4 = new ArrayList<>();
    	
    	// Fills array in a loop
    	for (int i = 0; i < size; i++) {
            array4.add(generator.nextInt(100));
        }
    	
    	// Copy array for mergeSort
    	ArrayList<Integer> arrayMerge4 = new ArrayList<>(array4);
    	
    	// Measure QuickSort time
    	// Start time
    	start = System.nanoTime();

    	// Sort array
        quicksort(array4);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        quickTime = end - start;
        
        // Measure mergeSort time
        // Start time
    	start = System.nanoTime();

    	// Sort array
    	mergesort(arrayMerge4);

        // End time
        end = System.nanoTime();

        // End = Start to find total time the sorting algorithm took
        mergeTime = end - start;
        
        // Results from size 10000
        System.out.println("QuickSort size 10000 sort time " + quickTime + " nanoseconds");
        System.out.println("MergeSort size 10000 sort time " + mergeTime + " nanoseconds");
           
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		compareSortingAlgorithms();
	}
}
