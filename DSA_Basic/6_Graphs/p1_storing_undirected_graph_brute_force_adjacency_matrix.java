
import java.util.Scanner;
public class p1_storing_undirected_graph_brute_force_adjacency_matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number of vertices");
        int V=sc.nextInt();

        System.out.print("Enter the number of edges");
        int E=sc.nextInt();

        int adjMatrix[][]=new int[V+1][V+1];
        System.out.println("Enter " + E + " edges (vertex1 vertex2): ");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            
            adjMatrix[u][v] = 1;
            adjMatrix[v][u] = 1; //for directed graph this is not necessary
        }

        
        System.out.println("\nAdjacency Matrix:");
        for (int i = 0; i < V+1; i++) {
            for (int j = 0; j < V+1; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

//space complexity:o(N*N)
//N=number of vertices
    
    

