package backTracking;

import java.util.Arrays;

/*Create an empty path array and add vertex 0 to it. Add other vertices, starting from the vertex 1. Before adding a vertex, check for whether it is adjacent to the 
previously added vertex and not already added.
If we find such a vertex, we add the vertex as part of the solution. If we do not find a vertex then we return false.*/
		
public class HamiltonianCycle {
	
	private int noOfVertices;
	private int[] hamiltonianPath;
	private int[][] graph;
	
	
	
	
	

	public HamiltonianCycle(int[][] graph) {
		super();
		this.graph = graph;
		this.hamiltonianPath = new int[graph.length];
		this.noOfVertices = graph.length;
		
		hamiltonianPath[0] = 0;
		
	
	}
	
	public void solve() {
		
		if(findfeasibleSolution(1)) {
			Arrays.stream(hamiltonianPath).forEach(i -> System.out.print(i + " "));
			System.out.print(hamiltonianPath[0]);
		} else {
			System.out.println("No solution exist");
		}
	}


	private boolean findfeasibleSolution(int position) {
		
		if(position==noOfVertices) {
			
			if(graph[hamiltonianPath[position-1]][hamiltonianPath[0]]==1) {
				return true;
			} else {
				
				return false;
			}
			
		}
		
		for(int vIndex=1; vIndex<noOfVertices ; vIndex++) {
			
			if(ifFeasible(vIndex , position)) {
				
				hamiltonianPath[position] = vIndex;
				
				if(findfeasibleSolution(position+1))
				return true;
			}
			//BACKTRACK
			
			
			
		}
		
		return false;
	}




	private boolean ifFeasible(int vIndex, int position) {
		// TODO Auto-generated method stub
		if(graph[hamiltonianPath[position-1]][vIndex] ==0) {
			return false;
		}
		
		for(int i=0;i <position ; i++)
			if(hamiltonianPath[i] == vIndex)
				return false;
		
		return true;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [][] matrix = {
		        
				{0,1,1,1,0,0},
				{1,0,1,0,1,0},
				{1,1,1,1,0,1},
				{1,0,1,0,0,1},
				{0,1,0,0,0,1},
				{0,1,1,1,1,1}
		};
		
		
		HamiltonianCycle cycle = new HamiltonianCycle(matrix);
		cycle.solve();

	}

}
