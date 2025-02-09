import java.util.Arrays;

class Productofarrayexceptself {
    public int[] productExceptSelf(int[] nums) {
        
        int output[] = new int[nums.length];
        output[0]=1;
        
        //prefix
        for(int i =1; i< nums.length ; i ++ ){
            
            output[i] = nums[i-1]*output[i-1];
            
        }
        
        int temp=1;
        
        for(int i = nums.length-1;i>=0;i-- ){
            
            output[i] = temp*output[i];
            temp*=nums[i];
        }
        
        return output;
    }

    public static void main(String[] args) {
        var s = new Productofarrayexceptself();
        int[] result = s.productExceptSelf(new int[]{1,2,3,4});
        System.out.println(Arrays.toString(result));
    }
}