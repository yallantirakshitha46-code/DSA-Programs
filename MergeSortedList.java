package com.basic.DSA.Collections;

public class MergeSortedList 
{
	public static ListNode merging(ListNode l1,ListNode l2)
	{
//		base conditions
		if(l1==null)
		{
			return l2;
		}
		if(l2==null)
		{
			return null;
		}
		if(l1.value<l2.value)
		{
			l1.next=merging(l1.next, l2);
			return l1;
		}
		else
		{
			l2.next=merging(l1,l2.next);
			return l2;
		}
	}
	public static void main(String[] args) {
		ListNode l1=new ListNode(1);
		l1.next=new ListNode(3);
		l1.next.next=new ListNode(5);
		ListNode l2=new ListNode(2);
		l2.next=new ListNode(6);
		l2.next.next=new ListNode(9);
		ListNode mer=merging(l1,l2);
		ListNode temp=mer;
		while(temp!=null)
		{
			System.out.print(temp.value+"->");
			temp=temp.next;
		}
	}
}
