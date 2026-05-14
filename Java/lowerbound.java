public class lowerbound{
    public static void main(String[]args)
    {
        int[] arr={1,4,5,6,8,34,22};
        int key=37;
        Solution sol=new Solution();
        int result =sol.lb(arr,key);
         System.out.println(result+" ");
    }
 }
// class Solution{
//     public int lb(int[]arr,int key)
//     {
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>=key)
//                 return i;
            
//         }

//     return arr.length;
//     }
//}
//optimal approach


class Solution{
    public  int lb(int[]arr,int key)
    {
        int n =arr.length;
        int low=0;
        int high = n-1;
        
        while(low<high)
            {
                int mid =(low+high)/2;
                if(key<=arr[mid]){
                    n= mid;
                    high =mid-1;

                }
                else 
                    low= mid+1;
            }  
           return  n;
    }
}

        