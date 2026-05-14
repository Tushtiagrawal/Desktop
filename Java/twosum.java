
import java.util.HashMap;

public class twosum {
    public static void main(String[] args) {
        int[]arr={1,2,5,3,6,7,4};
        int target =10;

         //BRUTE FORCE APPROACH

        // for(int i=0;i<arr.length;i++){
        //     for(int j=i+1;j<arr.length;j++){
        //          if(arr[i]+arr[j]==target) {
        //             System.out.println("the value for which two sum is correct is: "+i+" "+j);
        //          }
        //     }
        // }

        //BETTER APPROACH

        Solution sol=new Solution();
       System.out.println(sol.sumexist(arr,target)); 
        int[] res= sol.sumindeces(arr,target);
        System.out.println("the index [" + res[0] + ", " + res[1] + "] is where Two sum exists");
        
    }
}
class Solution{
    public String sumexist(int[]arr,int target){
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<=arr.length;i++){
            int complement =target -arr[i];
            if(map.containsKey(complement)){
                return "YES";
            }
            map.put(arr[i], i);
        }
        return "NO";
    }
    public int[] sumindeces(int[]arr, int target)
    {
         HashMap<Integer,Integer> map = new HashMap<>();
         for(int i=0;i<arr.length;i++){
            int complement =target-arr[i];
            if(map.containsKey(complement)){
                return new int[] {map.get(complement),i};
            }
                map.put(arr[i],i);
         }
         return new int[] {-1,-1};
    }
}
