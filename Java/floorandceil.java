public class floorandceil {
  public static void main(String[] args) {
      int[]arr={1,4,5,7,8};
        int key =6;
        Solution sol= new Solution();
       sol.FAC(arr,key);
       
  }  
}
class Solution{
    public void FAC(int[]arr,int key)
    {
        int n=arr.length;
        int low=0,high =n-1;
        
        while(low<=high){
            int mid=(low+high)/2;

            if(key<arr[mid] ){
                System.out.println("the ceil value of key is: "+arr[mid]);
                
                high =mid-1;
            }
            else{
                System.out.println("the floor value is: "+arr[mid]);
               low= mid+1;
            }
                
        }
        
    }
}
