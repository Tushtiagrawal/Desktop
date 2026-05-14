import java.util.Arrays;
public class rotatebyone {
    
    public static void main(String[]args)
    {
        int []arr={1,4,3,6,5,2};
        int n= arr.length;
        Solution sol = new Solution();
        sol.rotate(arr,n);
        for(int num: arr){
            System.out.println(num+"");
        }
        System.out.println(Arrays.toString(arr));
    }
}
class Solution{
    public void rotate(int []arr,int n)
    {
        if(n<=1)
            return;
         int temp = arr[0];
        for(int i=0;i<n;i++){
            if(i==n-1)
                arr[n-1]=temp;
            else 
                arr[i]=arr[i+1];
        }
     
    }
}

