package com.basic.DSA.Collections;

import java.util.HashMap;

public class Example9_Sumof_SubArray {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3};
        int k = 3;
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        // Store elements and their indices
        for (int i = 0; i < arr.length; i++) 
        {
            map.put(i, arr[i]);
        }
        // Calculate subarray sum
        for (int i = 0; i < k; i++) 
        {
            sum += map.get(i);
        }
        System.out.println("Sum = " + sum);
    }
}
