package arrays;

import java.util.ArrayList;
import java.util.Arrays;import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DegreeOfArray {
    
     static Map<Integer, Integer> mp = new HashMap<>();
     static int key;

     public static int findDegree (List<Integer> lt){
         for(int i : lt){
            if(mp.containsKey(i)){
                int value = mp.get(i);
                value++;
                mp.put(i, value);
            }
            else{
                mp.put(i, 1);
            }
         }
         int max =0;
         for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
                if (entry.getValue() > max){
                    max = entry.getValue();
                    key = entry.getKey();
                }
            }


            
         //mp.clear();
         return max;
     }
    public static void main(String[] args) {
        
        Integer a[] = {1,2,2,2,3,2,2,1};
        List<Integer> temp = Arrays.asList(a);
        List<Integer> temp1 = new ArrayList<>();
        int degree = findDegree(temp);
 
        List<Integer> resetkey = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            if(entry.getValue()==degree){
                resetkey.add(entry.getKey());
            }
        }
        
        
        if(resetkey.size()>0){
            //calculate first and last index and then reset key
            for(int i : resetkey){
                int tmp = temp.lastIndexOf(i) - temp.indexOf(i);
                if((temp.lastIndexOf(i) - temp.indexOf(i))<=tmp){
                    tmp = temp.lastIndexOf(i) - temp.indexOf(i);
                    key =i;
                }
            }
        }
        int count = 1;
        int size =0;
        for (int i=0 ; i <a.length;i++){
            if((i< (a.length-1))&&a[i]==key && a[i]==a[i+1]){
                count++;
                if(count == degree){
                    size = degree;
                    break;
                }
            }
        }
        if(size>0){
            System.out.println("the samllest subarry size is" + size);
        }
        else{
            System.out.println("Find the first and last occurance in the array list");
            int first = temp.indexOf(key);
            int last = temp.lastIndexOf(key);
            int size1 = last-first+1;
            System.out.println("the samllest subarry size is" + size1);
        }
    }

}
