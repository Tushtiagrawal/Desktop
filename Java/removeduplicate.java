import java.util.Arrays;
import java.util.Scanner;

public class removeduplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array:");
        int n = sc.nextInt();

        int []arr= new int[n]; 
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            
        }
        Solution sol=new Solution();
        sol.remove(arr,n);
    }
    }

class Solution{
    
public void remove(int[]arr,int n)
{
    if(n<=1)
        return;
    
    for (int i = 0;i<n;i++) {
        if (arr[i] == -1) continue;
        for(int j=i+1; j<n-1; j++ ){
            if(arr[j]==arr[i]){
                arr[j]=-1;
            }
        }
        
    }
    for (int i = 0; i < n; i++) {
       if(arr[i]!= -1){
            System.out.println(arr[i]+" ");
       }
        
    }
    System.out.println(Arrays.toString(arr)+"");
}
 }




