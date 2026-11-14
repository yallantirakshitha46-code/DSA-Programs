package com.basic.DSA.Arrays;

public class CommonElementArray {
	public static void main(String[] args)                 /*-----------common elements in three array------------*/
	{
		int a[]= {1,2,3,4,5,6};
		int b[]= {1,2,4,6,3,7};
		int c[]= {3,4,6,7,12,5};
		System.out.println("common elements");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<b.length;j++)
			{
				if(a[i]==b[j])
				{
					for(int k=0;k<c.length;k++)
					{
						if(a[i]==c[k])
						{
							System.out.println(a[i]);
							break;
						}
					}
				}
			}
		}
	}
}
