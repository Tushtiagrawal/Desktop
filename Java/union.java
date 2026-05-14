
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class union {
    public static void main(String[] args) {
    
    int []arr1={1,2,3,4,6,7};
    int[] arr2= {1,2,3,8,9,74,12,6,4};

    Solution sol=new Solution();
List<Integer> result = sol.fununion(arr1,arr2);
  for(int num:result){
     System.out.println(num+ " ");
  }
}
}
class Solution
{
    public List<Integer> fununion(int[]arr1,int[]arr2)
    {
       Set<Integer> st=new TreeSet<>();
       for(int num:arr1){
        st.add(num);
       }
for(int num:arr2){
        st.add(num);
       }
      return new ArrayList<>(st);

    }
}

