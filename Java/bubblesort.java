import java.util.Arrays;

public class bubblesort{
    static void sort(int[] arr){
        int i,temp;
        for(int j=0;j<arr.length-1;j++){
      for (i=0;i<arr.length-1;i++) {
                if(arr[i]>arr[i+1]){
                temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
                // System.out.println(Arrays.toString(arr));
            }
            // System.out.println(Arrays.toString(arr));
        }}
        System.out.println(Arrays.toString(arr)); 

    }
    public static void main(String[] args) {
        int[] arr={1,3,65,41,13,11,8};
        System.out.println("Array before sorting");
        System.out.println(Arrays.toString(arr));
        System.out.println("Array after bubble sort:");
        sort(arr);
    //     System.out.println(Arrays.toString(arr));
     }
}