package com.optimization.matrix.m1_linear;
import java.util.*;
import com.optimization.matrix.utils.*;
public class Q002_ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] ch = new int[26];
        for(char c: s.toCharArray()){
            ch[c-'a']++;
        }
        for(char c: t.toCharArray()){
            ch[c-'a']--;
            if(ch[c-'a']<0){
                return false;
            }
        }

        return true;

    }
}
