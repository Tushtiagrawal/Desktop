import java.util.Arrays;

public class searchsort{
    public static void main(String args[]){
     int[] arr={13,46,24,52,20,9};
     System.out.println("Before sorting the array is:");

     for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
     }
     System.out.println();
     System.out.println(Arrays.toString(arr));

     System.out.println("after sorting the array is:");
     search(arr);
     System.out.println(Arrays.toString(arr));
     
     }
     static void search(int[] arr){
        int j,i;
    
      for (i = 0;i < arr.length-1;i++) {
        int minindex = i;
         for( j=i+1;j<arr.length;j++){
            if (arr[j] < arr[minindex]) {
              minindex = j;
                
            }

      }
     int temp=arr[i];
     arr[i]= arr[minindex];
     arr[minindex]=temp;
     }
     
    }
}
