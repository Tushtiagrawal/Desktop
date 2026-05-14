//search index to insert an element in a sorted array

public class serachinsert {
    public static void main(String[] args) {
        int[]arr={1,4,5,7,8};
        int key =6;
        Solution sol= new Solution();
        int result =sol.indexsearch(arr,key);
        System.out.println(result+"");
       
       
    }
}
class Solution{
    public int indexsearch(int []arr,int key)
    {
        int n=arr.length;
        int low=0;
        int high =n-1;
        int ans = 0;
        while(low<=high){
            int mid=(low+high)/2;
            if(key<=arr[mid]){
                
             ans=mid;
             high =mid-1;
            }
            else
                low =mid+1;
        }
        
        return ans ;
    }
}
