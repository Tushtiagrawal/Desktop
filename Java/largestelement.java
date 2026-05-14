public class largestelement
{
   public static void main(String[] args)
    {
      int[] arr= {1,9,6,52,47,15,11};
      int n=arr.length;
      Solution sol=new Solution();
      sol.max(arr,n);
      
    }
    }
    class Solution{
    public void max(int []arr,int n)
    {
      if(n==0)
        return;
      int mx=arr[0];
      for(int i=0;i<n-1;i++){
      
       if(arr[i+1]>mx){
        mx=arr[i+1];
       }
      }
      System.out.println("the maximum value"+mx);
    }
 }

