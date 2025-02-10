package graph;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TopologicalOrdering {

    public Stack<Vertex> stack = new Stack<>();

    public void dfs(Vertex vertex){
        vertex.setVisited(true);

        for(Vertex v : vertex.getNeighbourList()){
            if (!v.isVisited()){
                dfs(v);
            }
        }

        stack.push(vertex);

    }



    public static void main(String[] args) {

        List<Vertex> vertexList = new ArrayList<>();

        vertexList.add(new Vertex("0"));
        vertexList.add(new Vertex("1"));
        vertexList.add(new Vertex("2"));
        vertexList.add(new Vertex("3"));
        vertexList.add(new Vertex("4"));
        vertexList.add(new Vertex("5"));

        vertexList.get(2).addNeighbours(vertexList.get(3));
        vertexList.get(3).addNeighbours(vertexList.get(1));
        vertexList.get(4).addNeighbours(vertexList.get(0));
        vertexList.get(4).addNeighbours(vertexList.get(1));
        vertexList.get(5).addNeighbours(vertexList.get(0));
        vertexList.get(5).addNeighbours(vertexList.get(2));

        TopologicalOrdering topologicalOrdering = new TopologicalOrdering();
        
        for(Vertex vertex : vertexList){
           if(!vertex.isVisited()){
               topologicalOrdering.dfs(vertex);
           }
        }

        for(int i =0; i < vertexList.size(); i++){
            System.out.println(topologicalOrdering.stack.pop().getName());
        }
       



        
    }
    
}
