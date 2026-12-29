import java.util.*;
class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums)
        set.add(num);
        int missing=1;
        while(set.contains(missing))
        {
            missing++;
        }
        return missing;
    }
}