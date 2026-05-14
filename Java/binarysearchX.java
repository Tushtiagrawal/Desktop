public class binarysearchX
 {
    public static void main(String[] args) {
        int[]arr={1,2,5,8,9,11,23,54};
        // int n= arr.length;
        // int low=0;
        // int high =arr.length -1;
        int target =5;
        Solution sol=new Solution();
       int result= sol.search(arr,target);
        if(result == -1){
        System.out.println("the target not found");
        }
        else{
        System.out.println("the target found at: "+result);
        }
        
    }
}
class Solution{
    public static int binarysearch(int[]arr,int low,int high,int target)
    {
        //  low=0;
        //  high=n-1;
        //
        if(low>high){
            return -1;
             }
        
            int mid=(low+high)/2;
            if(arr[mid]==target) return mid;
            else if(target<arr[mid]) return binarysearch(arr,low,mid-1,target);
            else return binarysearch(arr,mid+1,high,target);
        
        // while(low<=high){
        //     int mid=(low+high)/2;
        //     if(arr[mid]==target) return mid;
        //     else if(target<arr[mid]){
        //        high =mid-1;
        //     }
        //     else{
        //        low=mid+1;
        //     }
            
       // }
    //    return -1; 
    
    }
    public int search(int[] arr, int target) {
        return binarysearch(arr,0, arr.length-1, target);
}
}