
// Problem: Concatenation of Array
// Platform: Neetcode
// Language: Java


import java.util.*;
class ConcatenationofArray {
    public int[] getConcatenation(int[] nums) {
        
        int[] arr = new int[nums.length*2];

        for(int i=0;i<nums.length;i++){
              // Copy elements twice
            arr[i] = nums[i];
            arr[i+nums.length]=nums[i];
        }
        return arr;
    }
}