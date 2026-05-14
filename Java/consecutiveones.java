public class consecutiveones
{
    public static void main(String[] args)
    {
      int[]arr = {1,1,0,1,1,1};
      int count = 0;
      int n = arr.length;
      int max=0;
      for(int i=0;i<n;i++)
        {
              if(arr[i]==1){
                count++;
            if(count>max)
                max=count;
        }
        else 
            count =0;
                
        }  
        System.out.println("the value of consecutive one's: "+max);
    }
}