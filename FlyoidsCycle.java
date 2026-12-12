package com.basic.DSA.Collections;

public class FlyoidsCycle {
	public static boolean detectCycle(ListNode head)
	{
		ListNode slow=head;
		ListNode fast=head;
		while(fast!=null && fast.next!=null)
		{
			slow=slow.next;
			fast=fast.next.next;
			if(slow==fast)
			{
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		ListNode l1=new ListNode(2);
		ListNode l2=new ListNode(4);
		ListNode l3=new ListNode(5);
		ListNode l4=new ListNode(10);
		ListNode l5=new ListNode(12);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next=l5;
		l5.next=l3;
		ListNode head=l1;
		boolean result=detectCycle(head);
		System.out.println(result);
	}
}
