package duplicate_array;


public class Vparactise1 
{
	public static int countEven(int [] arr)
	{
		int count =0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	
	public static int[] copyEven(int a[] ,int []b, int count)
	{
		int index =0;
		int [] e = new int[count];
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
			{
				e[index++]=a[i];
			}
		}
		for(int i=0;i<=b.length-1;i++)
		{
			if(b[i]%2==0)
			{
				e[index++]=b[i];
			}
		}
		
		return e;
	}
	
	public static void printReverse(int[] arr)
	{
		System.out.print("[");
		for(int i=arr.length-1;i>=0;i--)
		{
			if(i!=0)
				System.out.print(arr[i]+",");
			else
				System.out.print(arr[i]+"]");
				
		}
		System.out.println();
	}
	
	public static void main(String[] args) 
	{
		int [] a = {1,2,3,4,5};
		int [] b = {6,7,8,9,0};
		
		int count1 = countEven(a);
		int count2 = countEven(b);
		
		int total = count1 + count2;
		
		if(total>0)
		{
			int [] c = copyEven(a, b, total);;
			printReverse(c);
			
		}
		
		
	}

}
