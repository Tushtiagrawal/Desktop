//first and last occurence of targeted element
public class occurence {
    public static void main(String[] args) {
         int[]arr={1,4,6,6,6,7,8};
        int target =6;
        Solution sol= new Solution();
         int result=sol.Lastoccurence(arr,target);
       System.out.println("last occurence is at index: "+result);
       int result1=sol.Firstoccurence(arr,target);
       System.out.println("first occurence is at index: "+result1);
       
    }
    
}
class Solution{
    public int Lastoccurence(int[] arr,int target){
        int n=arr.length;
        int low=0, high=n-1;
        int ans=0;
        
         while(low<=high){
            int mid=(low+high)/2;
            if(target==arr[mid]){
                
               ans=mid;
                low = mid+1;
            }
            else if(target<arr[mid]){
               high =mid-1;
            }
            
            else{
                low=mid+1;
            }
         }
         return ans;
    }
    public int Firstoccurence(int[] arr,int target){
        int n=arr.length;
        int low=0, high=n-1;
        int ans=0;
        
         while(low<=high){
            int mid=(low+high)/2;
            if(target==arr[mid]){
                
               ans=mid;
                high = mid-1;
            }
            else if(target<arr[mid]){
               high =mid-1;
            }
            
            else{
                low=mid+1;
            }
         }
         return ans;
    }
}
