import java.util.Arrays;
public class recursionIS
{
    public static void main(String[]args)
    {
        int []arr={1,4,3,6,5,2};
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
    public void recursion(int []arr,int n)
    {
        if(n<=1)
            return;
        recursion(arr,n-1);

        int i=n-2;
        int temp=arr[n-1];
         
        
         while(i>=0 && arr[i]>temp){
                  arr[i+1]=arr[i];
                  i--;
          }
        arr[i+1]=temp;
       
    }
}