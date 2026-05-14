import java.util.Arrays;
import java.util.Scanner;
public class rlbyk {

      
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int []arr={1,4,3,6,5,2};
        int n= arr.length;
        Solution sol = new Solution();
        // sol.rotate(arr,n);
        // for(int num: arr){
        //     System.out.println(num+"");
        // }
        // System.out.println(Arrays.toString(arr));
    
        int k;
        System.out.println("Enter how many times you need to roate the array:");
        k=sc.nextInt();
        System.out.println("Enter the choice\n 1.rotateleft\n 2.rotateright ");
        int ch =sc.nextInt();
        switch(ch){
             case 1: sol.rotateleft(arr,n,k);
                     break;
             case 2: sol.rotateright(arr,n,k);       
        }
        for(int num: arr){
            System.out.println(num+"");
        }
        System.out.println(Arrays.toString(arr));
       
    }
}
class Solution{
    public void rotateleft(int []arr,int n,int k)
    {
        if(n<=1)
            return;
        for(int p=0;p<k;p++){
         int temp = arr[0];
        for(int i=0;i<n;i++){
            if(i==n-1)
                arr[n-1]=temp;
            else 
                arr[i]=arr[i+1];
        }
     
    }
}
public void rotateright(int []arr,int n,int k)
    {
        if(n<=1)
            return;
        for(int p=0;p<k;p++){
          int temp=arr[n-1];
          
        for(int i=n-1;i>0;i--){
            
             arr[i]=arr[i-1];
             
        }
      arr[0]=temp;
}
    }
}




