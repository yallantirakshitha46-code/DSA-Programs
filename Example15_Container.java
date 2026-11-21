package com.basic.DSA.Collections;

public class Example15_Container 
{
	public static int maxArr(int heights[])
	{
		int left=0;
		int right=heights.length-1;
		int maxArea=0;
		while(left<right)
		{
			int area=Math.min(heights[left], heights[right])*(right-left);
			maxArea=Math.max(area, maxArea);
			if(heights[left]<heights[right])
			{
				left++;
			}
			else
			{
				right--;
			}
		}
		return maxArea;
	}
	public static void main(String[] args) 
	{
		int heights[]= {12,20,7,15};
		System.out.println("Maximum Area: " + maxArr(heights));
	}

}
