package com.optimization.matrix.m1_linear;
import java.util.*;
import com.optimization.matrix.utils.*;
public class Q005_TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqC = new HashMap<>();//num, freq

        for(int num: nums){
            int f = freqC.getOrDefault(num, 0);
            freqC.put(num, f+1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        for (Map.Entry<Integer, Integer> entry : freqC.entrySet()) {
            minHeap.offer(entry);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        int[] ans = new int[k];
        for(int i=0;i<k;i++){
            ans[i]= Objects.requireNonNull(minHeap.poll()).getKey();
        }
        return ans;
    }
}
