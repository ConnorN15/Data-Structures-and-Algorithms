package Assignment8;
import java.util.*;

public class graphs {
	
	public static int indexOf(ArrayList<Integer> ids, int id) {
        for (int i = 0; i < ids.size(); i++) {
            if (ids.get(i) == id) {
            	// Returns index of id if found
                return i;
            }
        }
        // Returns -1 if id not found
        return -1;
    }
	
	public static int addVertex(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, ArrayList<ArrayList<Integer>> lists, int[] counter) {
        int id = counter[0];
        counter[0] = counter[0] + 1;
        ids.add(id);

        // Adds new column by extending all the existing rows
        for (int i = 0; i < matrix.size(); i++) {
            matrix.get(i).add(0);
        }
        // Adds a new empty row
        ArrayList<Integer> newRow = new ArrayList<Integer>();
        for (int i = 0; i < ids.size(); i++) {
            newRow.add(0);
        }
        matrix.add(newRow);

        // Adds empty adjaceny list
        lists.add(new ArrayList<Integer>());
        // Returns id of the new vertex
        return id;
    }
	
	public static void addEdge(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, ArrayList<ArrayList<Integer>> lists, boolean directed, int start, int end) {
        // Finds index of both vertices of the new edge
    	int i = indexOf(ids, start);
        int j = indexOf(ids, end);
        
        // Gives error if either of the vertices is not found
        if (i == -1 || j == -1) {
            System.out.println("Vertex not found");
            return;
        }
        // Gives error if the edge already exists
        if (matrix.get(i).get(j) == 1) {
            System.out.println("Edge already exists");
            return;
        }
        // Adds entry to sadjacency matrix
        matrix.get(i).set(j, 1);
        // Adds entry to adjacency list
        lists.get(i).add(end);

        // Makes the same changes on the other end if the graph is undirected
        if (directed == false && i != j) {
            matrix.get(j).set(i, 1);
            lists.get(j).add(start);
        }
    }
	
	public static void removeEdge(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, ArrayList<ArrayList<Integer>> lists, boolean directed, int start, int end) {
        // Finds index of both of the vertices of the new edge
    	int i = indexOf(ids, start);
        int j = indexOf(ids, end);
        
        // Gives error if the edge does not exist
        if (i == -1 || j == -1 || matrix.get(i).get(j) == 0) {
            System.out.println("Edge does not exist");
            return;
        }
        // Removes entry from adjacency matrix
        matrix.get(i).set(j, 0);
        // Removes entry from adjacency list
        lists.get(i).remove(Integer.valueOf(end));

        // Makes the same changes on the other end if the graph is undirected
        if (directed == false && i != j) {
            matrix.get(j).set(i, 0);
            lists.get(j).remove(Integer.valueOf(start));
        }
    }
	
	public static void removeVertex(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, ArrayList<ArrayList<Integer>> lists, int id) {
        // Finds the index of the vertex
    	int idx = indexOf(ids, id);
    	
        if (idx == -1) {
            System.out.println("Vertex does not exist");
            return;
        }
        
        // Removes all entries that include the vertex
        for (int i = 0; i < lists.size(); i++) {
            lists.get(i).remove(Integer.valueOf(id));
        }
        // Remove the vertices row from the list
        lists.remove(idx);
        // Remove the vertices row from the matrix
        matrix.remove(idx);
        // Removes the vertices id from the list
        ids.remove(idx);

        // Remove the vertices column from the matrix row by row
        for (int i = 0; i < matrix.size(); i++) {
            matrix.get(i).remove(idx);
        }
    }
	
	public static void display(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, ArrayList<ArrayList<Integer>> lists, boolean directed) {
        
    	// Directed/Undirected graph found by using directed boolean
    	if (directed == true) {
    		System.out.println("Directed Graph");
    	}
    	
    	else {
    		System.out.println("Undirected Graph");
    	}
    	
    	// Adjacency Matrix
        System.out.println("Adjacency Matrix:");
        // Spacer so the column labels line up with the matrix
        System.out.print("  ");
        
        // Column labels
        for (int j = 0; j < ids.size(); j++) {
            System.out.print(ids.get(j) + " ");
        }
        
        System.out.println();
        for (int i = 0; i < ids.size(); i++) {
        	// Row label
            System.out.print(ids.get(i) + " ");
            // Row data
            for (int j = 0; j < ids.size(); j++) {
                System.out.print(matrix.get(i).get(j) + " ");
            }
            // Newline
            System.out.println();
        }

        System.out.println("Adjacency Lists:");
        for (int i = 0; i < ids.size(); i++) {
        	// Row Label
            System.out.print(ids.get(i) + " -> ");
            ArrayList<Integer> neighbours = lists.get(i);
            // Row data
            for (int j = 0; j < neighbours.size(); j++) {
                System.out.print(neighbours.get(j));
                if (j < neighbours.size() - 1) {
                    System.out.print(", ");
                }
            }
            // Newline
            System.out.println();
        }
        System.out.println();
    }
	
	// Adjacency List dfs
    public static void dfs(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> lists, int start) {
    	// Finds index of start point
        int s = indexOf(ids, start);
        // Sends error message if start vertex does not exist
        if (s == -1) {
            System.out.println("Vertex does not exist");
            return;
        }
        // Boolean array to store state
        boolean[] visited = new boolean[ids.size()];
        
        System.out.print("DFS from " + start + ": ");
        dfsVisit(ids, lists, visited, s);
        System.out.println();
    }
    
    public static void dfsVisit(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> lists, boolean[] visited, int v) {
    	// Marks vertex as visited
        visited[v] = true;
        // Displays the id
        System.out.print(ids.get(v) + " ");
        ArrayList<Integer> neighbours = lists.get(v);
        // 
        for (int i = 0; i < neighbours.size(); i++) {
        	// Finds index
            int next = indexOf(ids, neighbours.get(i));
            if (visited[next] == false) {
                dfsVisit(ids, lists, visited, next);
            }
        }
    }
    
    // Adjacency List bfs
    public static void bfs(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> lists, int start) {
    	// Find index of start position
        int s = indexOf(ids, start);
        
        // Gives error message if starting vertex isn't found
        if (s == -1) {
            System.out.println("Vertex does not exist");
            return;
        }
        // Boolean array to store state
        boolean[] visited = new boolean[ids.size()];
        ArrayList<Integer> queue = new ArrayList<Integer>();

        // Sets start item as visited
        visited[s] = true;
        queue.add(s);

        System.out.print("BFS from " + start + ": ");
        while (queue.size() > 0) {
        	// Removes item from queue
            int v = queue.remove(0);       
            // Prints item out
            System.out.print(ids.get(v) + " ");
            ArrayList<Integer> neighbours = lists.get(v);
            for (int i = 0; i < neighbours.size(); i++) {
                int next = indexOf(ids, neighbours.get(i));
                if (visited[next] == false) {
                	// Sets next item as visited
                    visited[next] = true;
                    // Adds item to queue
                    queue.add(next);
                }
            }
        }
        System.out.println();
    }
    
    // Adjacency matrix dfs
    public static void dfsMatrix(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, int start) {
    	// Finds index of start item
        int s = indexOf(ids, start);
        // Gives error if the vertex doesn't exist
        if (s == -1) {
            System.out.println("Vertex does not exist");
            return;
        }
        // Boolean array to store states
        boolean[] visited = new boolean[ids.size()];
        System.out.print("DFS (matrix) from " + start + ": ");
        dfsMatrixVisit(ids, matrix, visited, s);
        System.out.println();
    }

    private static void dfsMatrixVisit(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, boolean[] visited, int v) {
    	// Sets item as visited
        visited[v] = true;
        // Prints items
        System.out.print(ids.get(v) + " ");
        // Loops through remaining items
        for (int j = 0; j < ids.size(); j++) {
            if (matrix.get(v).get(j) == 1 && visited[j] == false) {
                dfsMatrixVisit(ids, matrix, visited, j);
            }
        }
    }
    
    public static void bfsMatrix(ArrayList<Integer> ids, ArrayList<ArrayList<Integer>> matrix, int start) {
    	// Gets index of start value
        int s = indexOf(ids, start);
        // Gives error message if item does not exist
        if (s == -1) {
            System.out.println("Vertex does not exist");
            return;
        }
        
        // New boolean array to store states
        boolean[] visited = new boolean[ids.size()];
        ArrayList<Integer> queue = new ArrayList<Integer>();

        // Sets initial item as visited
        visited[s] = true;
        // Adds item to queue
        queue.add(s);

        System.out.print("BFS (matrix) from " + start + ": ");
        // Loops until queue is empty which means graph is traversed
        while (queue.size() > 0) {
        	// removes first index from queue
            int v = queue.remove(0);
            System.out.print(ids.get(v) + " ");
            for (int j = 0; j < ids.size(); j++) {
                if (matrix.get(v).get(j) == 1 && visited[j] == false) {
                	// Sets state to visited
                    visited[j] = true;
                    // Adds item to queue
                    queue.add(j);
                }
            }
        }
        System.out.println();
    }
    
    public static void main(String[] args) {

    	
        boolean directed = false;
        ArrayList<Integer> ids = new ArrayList<Integer>();
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<ArrayList<Integer>>();
        ArrayList<ArrayList<Integer>> lists = new ArrayList<ArrayList<Integer>>();
        // Counter for item ids to avoid repetition
        int[] counter = new int[1];   

        // Initializing new graph 
        for (int i = 0; i < 5; i++) {
            addVertex(ids, matrix, lists, counter);
        }
        
        // Adding edges to graph
        addEdge(ids, matrix, lists, directed, 0, 1);
        addEdge(ids, matrix, lists, directed, 0, 2);
        addEdge(ids, matrix, lists, directed, 1, 3);
        addEdge(ids, matrix, lists, directed, 2, 3);
        addEdge(ids, matrix, lists, directed, 3, 4);
        display(ids, matrix, lists, directed);

        // DFS and BFS for Adjacency list and matrix
        dfs(ids, lists, 0);
        bfs(ids, lists, 0);
        dfsMatrix(ids, matrix, 0);
        bfsMatrix(ids, matrix, 0);
        System.out.println();

        
        // Testing removal
        removeEdge(ids, matrix, lists, directed, 1, 3);
        removeVertex(ids, matrix, lists, 2);
        display(ids, matrix, lists, directed);
        dfs(ids, lists, 0);
        bfs(ids, lists, 0);
        System.out.println();

        // New vertex
        int newId = addVertex(ids, matrix, lists, counter);
        addEdge(ids, matrix, lists, directed, 4, newId);
        display(ids, matrix, lists, directed);
        
        // Same thing as above but for new directed graph
        boolean directed2 = true;
        ArrayList<Integer> ids2 = new ArrayList<Integer>();
        ArrayList<ArrayList<Integer>> matrix2 = new ArrayList<ArrayList<Integer>>();
        ArrayList<ArrayList<Integer>> lists2 = new ArrayList<ArrayList<Integer>>();
        int[] counter2 = new int[1];
        
        // Initializing new graph 
        for (int i = 0; i < 4; i++) {
            addVertex(ids2, matrix2, lists2, counter2);
        }

        // Adding edges to graph
        addEdge(ids2, matrix2, lists2, directed2, 0, 1);
        addEdge(ids2, matrix2, lists2, directed2, 0, 2);
        addEdge(ids2, matrix2, lists2, directed2, 1, 3);
        addEdge(ids2, matrix2, lists2, directed2, 2, 3);
        addEdge(ids2, matrix2, lists2, directed2, 3, 0);
        display(ids2, matrix2, lists2, directed2);

        // Testing DFS and BFS on directe dgraph
        dfs(ids2, lists2, 0);
        bfs(ids2, lists2, 0);
        
        // Removal test
        removeVertex(ids2, matrix2, lists2, 1);
        display(ids2, matrix2, lists2, directed2);
    }
}
