class Solution {

ArrayList<ArrayList<Integer>> make_graph(int numTasks,
	int[][] prerequisites)
	{
		var graph = new ArrayList<ArrayList<Integer>>(numTasks);

		for(int i=0; i<numTasks; i++){
			graph.add(new ArrayList<Integer>());
		}

	   for(int[] relation : prerequisites){
         graph.get(relation[1]).add(relation[0]);
	   }

		// for (pair pre : prerequisites)
		// 	graph.get(pre.second).add(pre.first);

		return graph;
	}
    
boolean dfs_cycle(ArrayList<ArrayList<Integer>> graph, int node,
				boolean onpath[], boolean visited[])
	{
		if (visited[node])
			return false;
		onpath[node] = visited[node] = true;

		for (int neigh : graph.get(node))
			if (onpath[neigh] || dfs_cycle(graph, neigh, onpath, visited))
				return true;

		return onpath[node] = false;
	}
    
 boolean canFinish(int numTasks, int[][] prerequisites)
	{
		var graph = make_graph(numTasks, prerequisites);
		
		boolean onpath[] = new boolean[numTasks];
		boolean visited[] = new boolean[numTasks];

		for (int i = 0; i < numTasks; i++)
			if (!visited[i] && dfs_cycle(graph, i, onpath, visited))
				return false;

		return true;
	}
}