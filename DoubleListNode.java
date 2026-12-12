package com.basic.DSA.Collections;

public class DoubleListNode {
	int value;
	DoubleListNode next;
	DoubleListNode prev;
	public DoubleListNode(int value)
	{
		this.value=value;
		this.next=null;
		this.prev=null;
	}
	public DoubleListNode()
	{
	}
	
//	begining traversal
	public void traverseBeg(DoubleListNode node)
	{
		DoubleListNode temp=node;
		while(temp!=null)
		{
			System.out.print(temp.value+" ");
			temp=temp.next;
		}
	}
	public void traverseFromEnd(DoubleListNode node)
	{
		DoubleListNode temp=node;
		while(temp!=null)
		{
			System.out.print(temp.value+"->");
			temp=temp.prev;
		}
	}
	public static void main(String[] args) {
		DoubleListNode l1=new DoubleListNode(2);
		DoubleListNode l2=new DoubleListNode(5);
		DoubleListNode l3=new DoubleListNode(6);
		
		l1.next=l2;
		l2.prev=l1;
		
		l2.next=l3;
		l3.prev=l2;
		
		DoubleListNode dd=new DoubleListNode();
		DoubleListNode hh=l1;
		dd.traverseBeg(hh);
		
		System.out.println();
		DoubleListNode ee=l3;
		dd.traverseFromEnd(ee);
	}

}
