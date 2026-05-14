public class countoccurence {
    public static void main(String[] args) {
        int[]arr={1,4,6,6,6,7,8};
        int target =6;
        Solution sol= new Solution();
         int result=sol.occurence(arr,target);
       System.out.println(" occurence is "+result+" times");
    }
}
class Solution{
    public int occurence(int[]arr,int target)
    {
        int n =arr.length;
        int low=0,high= n-1;
         int count=0;
         while(low<=high)
         {
            int mid =(low+high)/2;
            if(target==arr[mid]){
                ++count;
                low = mid+1;
            }
            else if(target<arr[mid]){
                high =mid-1;
            }
            else{
                low= mid+1;
            }
         }
         return count;
    }
}

