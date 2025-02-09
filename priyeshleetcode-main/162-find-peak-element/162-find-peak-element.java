class Solution {
    public int findPeakElement(int[] array) {
        //calculating array length
  int len = array.length;
  if (len == 0) {
   return -1;
  }
  if (len == 1) {
   return 0;
  }
  if (array[0] >= array[1]) {
   return 0;
  } 
  //traversing array
  for (int i = 1; i < len - 1; i++) {
   //if current value is greater than previous and the next value return it
   if ((array[i] >= array[i - 1]) & (array[i] >= array[i + 1])) {
    return i;
   }
  }
  if (array[len - 1] >= array[len - 2]) {
   return len - 1;
  }

  return -1;
    }
}