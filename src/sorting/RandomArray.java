package sorting;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RandomArray {
	

	
	static List<Integer> arList;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]=new int[1000000];
		
		for(int z=0;z<1000000;z++){
			
			arr[z]=(int)(Math.random()*1000000);
		}
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int i : arr){
			list.add(i);
			
			
		}
		
		try {
            FileOutputStream fileOut = new FileOutputStream("array.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(list);
            out.close();
            fileOut.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
		
		System.out.println(" Done");
	

	}

}
