package graph;

import java.util.ArrayList;
import java.util.List;

public class Vertex {

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisited() {
        return this.visited;
    }

    public boolean getVisited() {
        return this.visited;
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public List<Vertex> getNeighbourList() {
        return this.neighbourList;
    }

    public void setNeighbourList(List<Vertex> neighbourList) {
        this.neighbourList = neighbourList;
    }

    private String name;
    private boolean visited;
    private List<Vertex> neighbourList;

    public Vertex(String name) {
        this.name = name;
        this.neighbourList = new ArrayList<>();
   
    }




    public Vertex(String name, boolean visited, List<Vertex> vertexlist) {
        this.name = name;
        this.visited = visited;
        this.neighbourList = vertexlist;
    }

    public void addNeighbours(Vertex vertex){
        this.neighbourList.add(vertex);
    }

    

}