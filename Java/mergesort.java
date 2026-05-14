import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class mergesort {
    public static void main(String[] args) {
    int [] arr={13,46,24,52,20,9};
    
    System.out.println("Before sorting the array is:"+Arrays.toString(arr));
      Solution sol= new Solution();
      int n =arr.length;
    sol.MS(arr,0,n-1);
    System.out.println("The array after sorting is:");
    for(int num: arr){
        System.out.println(num);
    }
    System.out.println(Arrays.toString(arr));
    }
}
class Solution{
    public void MS(int[]arr,int low,int high)
    {
       int mid= (low+high)/2;
      if(low>=high)
        return;
      MS(arr,low,mid);
      MS(arr,mid+1,high);
      merge(arr,low,mid,high);
    }
    public void merge(int[]arr,int low,int mid,int high)
    {
        List<Integer>temp = new ArrayList<>();
      int left =low;
      int right =mid+1;
      while(left<=mid && right<=high)
        {
          if(arr[left]<=arr[right])
            {
             temp.add(arr[left++]); 
            }
          else
            temp.add(arr[right++]);
      }
      while(left<=mid){
        temp.add(arr[left++]); 
      }
       while(right<=high)
       {
        temp.add(arr[right++]);
       }
       for(int i=low;i<=high;i++)
        {
          arr[i]=temp.get(i-low);
        }
    }
}
