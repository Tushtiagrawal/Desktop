
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;




public class recursiveBS {
    public static void main(String[] args) {
        int[] arr = {2,1,6,3,7,9};
        int n= arr.length;
        Solution sol = new Solution();
        sol.recursion(arr,n);
        for(int num: arr){
            System.out.println(num+"");
        }
        System.out.println(Arrays.toString(arr));
    }

}
class Solution{
    public void recursion(int[]arr,int n) 
    {
        List<Integer> temp1 = new ArrayList<>();
        if(arr.length==1)
            return;
        for(int i=0;i<=n-2;i++){
            if(arr[i]>arr[i+1])
            {
                int temp =arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
                
            }
            
                recursion(arr,n-1);
        }
    }
}
