
// Problem: Contains Duplicate
// Platform: Neetcode
// Language: Java

import java.util.*;
class Contains_Duplicate {
    public boolean hasDuplicate(int[] nums) {
        
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){

            // add() returns false if element already exists
            if(!set.add(num)) return true;
        }
        return false;
    }
}