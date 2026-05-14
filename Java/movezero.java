import java.util.Arrays;

public class movezero {
    public static void main(String[] args) {
        int[] arr={1,2,0,6,0,5,8};
        int n=arr.length;
    for(int i=0;i<n;i++){
     if(arr[i]==0)
    {
       int temp= arr[i];
       for(int j=i;j<n-1;j++){
        arr[j]=arr[j+1];
       }
       arr[n-1]=temp;
        n-=1;
    }
}
System.out.println("the new array is");
for(int i =0;i<n;i++){
    System.out.println(arr[i]+"");
}
System.out.println(Arrays.toString(arr)+"");
    }
    
}
