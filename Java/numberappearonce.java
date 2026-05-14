



public class numberappearonce{
    public static void main(String[] args) {
        int[]arr ={1,1,2,3,3,4,4};
        int maxi=arr[0];
       int n=arr.length;
        
        
        for(int i=0;i<n;i++){
            maxi=Math.max(maxi, arr[i]);
        }
           int[] HashMap = new int[maxi+1];
        for(int  i=0;i<n;i++){
            HashMap[arr[i]]++;

        }
        for(int i=0;i<n;i++)
            {
               if(HashMap[arr[i]]==1)
                 System.out.println(arr[i]);
                   
            }
        
    
    }
}