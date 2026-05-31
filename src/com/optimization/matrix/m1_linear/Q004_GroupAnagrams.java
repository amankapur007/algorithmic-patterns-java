package com.optimization.matrix.m1_linear;
import java.util.*;
import com.optimization.matrix.utils.*;
public class Q004_GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for(String s:strs){
            int[] ch = new int[26];
            for(char c:s.toCharArray()){
                ch[c-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<26;i++){
                sb.append(ch[i]).append('#');
            }
            m.computeIfAbsent(sb.toString(), s1 -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(m.values());
    }
}
