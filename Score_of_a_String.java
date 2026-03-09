
// Problem: Score of a String
// Platform: Neetcode
// Language: Java

import java.util.*;
class Score_of_a_String {

    // Sum of absolute differences of adjacent characters
    public int scoreOfString(String s) {
        
        int sum =0;
        for(int i=0;i<s.length()-1;i++){
            sum+=Math.abs((int)s.charAt(i)-(int)s.charAt(i+1));
        }
        return sum;
    }
}