public class longestsubarray {
    public static void main(String[] args) {
        int []arr={1,9,6,5,4,7,15,11};
        int n=arr.length;
        int key =15;
      Solution sol=new Solution();
      int result =sol.max(arr,n,key);
      System.out.println(result+"");
    }
}
// class Solution{
//     public int max(int[]arr,int n,int key)
//     {
        
//         int maxlength =0;
//        for(int i=0;i<n;i++){
//         for(int j=i;j<n;j++){
//             int sum=0;
//             for(int k=i;k<=j;k++)
//             {
//                  sum= sum+arr[k];
                 
//             }
//             if(sum==key){
//                      maxlength =Math.max(maxlength,j-i+1 );
//                  }
//         }
//        }
//        return maxlength;
//     }
// }

//OPTIMAL APPROACH

class Solution{
    public int max(int[]arr,int n,int key)
    {
      int left=0;
      int right =0;
      int sum=0;
      int maxlen=0;

   while (right<n){
    
    sum = sum + arr[right];
    
      while(left<=right && sum>key)
      {
        sum =sum-arr[left];
        left++;
      }
      if(sum==key){
        maxlen=Math.max(maxlen, right-left+1);
      }
      
        right++;
       
    }
    return maxlen;
}
}
