package com.optimization.matrix.m1_linear;
import java.util.*;
import com.optimization.matrix.utils.*;
public class Q001_ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> setOfNum = new HashSet<>();
        for(int i: nums){
            if(setOfNum.contains(i)){
                return true;
            }
            setOfNum.add(i);
        }
        return false;
    }
}
