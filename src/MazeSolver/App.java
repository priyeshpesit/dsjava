package MazeSolver;

public class App {

	public static void main(String[] args) {
		
		FileReader fileReader = new FileReader("C:\\Users\\Balazs_Holczer\\Desktop\\map.txt", 5, 5);
		fileReader.parseFile();
		MazeSoLver mazeSolver = new MazeSoLver(fileReader.getMap(),fileReader.getStartPositionRow(),fileReader.getStartPositionCol());
		mazeSolver.findWayOut();
		
	}
}
