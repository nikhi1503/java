import java.util.ArrayList;
import java.util.Scanner;

public class p2_storing_undirected_graph_using_array_list {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();
        
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        ArrayList<Integer>[] adjList = new ArrayList[V+1];
        
        for (int i = 0; i < V+1; i++) {
            adjList[i] = new ArrayList<>();
        }

        System.out.println("Enter " + E + " edges (vertex1 vertex2): ");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            adjList[u].add(v);
            adjList[v].add(u);//for directed graph this not neccssary
        }

        System.out.println("\nAdjacency List:");
        for (int i = 0; i < V+1; i++) {
            System.out.print(i + " -> " + adjList[i]);
            System.out.println();
        }

        sc.close();
    }
}

//space complexity:2*E

    

