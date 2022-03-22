package mergesortedlist;


//{1, 4, 5, 7, 9}, {2, 3, 6, 8} -> {1, 2, 3, 4, 5, 6, 7, 8, 9}
//        List<Integer> merge(List<Integer> a, List<Integer> b) {
//
//        }


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeSortedList {

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(1, 4, 5, 7, 9,10);
        List<Integer> list2 = Arrays.asList(2, 3, 6, 8);
        List<Integer> result= merge(list1,list2);
        System.out.println(result);

    }

//    2,7,8,9,11,13   index=7
//    3,5

    private static List<Integer> merge(List<Integer> list1, List<Integer> list2) {

        int p1 = 0;
        int p2 = 0;
        List<Integer> result = new ArrayList<>();
        int index= Math.min(list1.size(), list2.size());
        int i=0;
        while (p2<list2.size()){
            if(p1<list1.size() && list1.get(p1)<list2.get(p2)){
                result.add(list1.get(p1));
                //result.set(index,list1.get(p1));
                p1++;

            }else {
                result.add(list2.get(p2));
                p2++;
            }
            i++;

        }
        while(p2<list1.size()){
            result.add(list1.get(p2));
            p2++;
        }
        return result;
    }
}
