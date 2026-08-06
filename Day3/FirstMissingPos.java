package Day3;

import java.util.HashSet;
import java.util.Set;

public class FirstMissingPos {
    public static int FirstMissingPos(int[] nums) {
        Set<Integer> set = new HashSet<>();
      for(int num : nums){
        set.add(num);

      }
      int target =1 ;
      while(set.contains(target)){
            target++;

      }
      return target;
       
    }
    public static void main(String[] args) {
        int [] nums = {1,3,4};
        System.out.println("Smallest positive missing : " +   FirstMissingPos(nums));
    }

}
