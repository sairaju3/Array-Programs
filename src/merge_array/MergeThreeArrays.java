package merge_array;

public class MergeThreeArrays 
{
	public static void printElements(int[] arr) 
	{
		System.out.print("[");
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if(i==arr.length-1)
				System.out.print(arr[i]);
			else
				System.out.print(arr[i] + ",");
		}
		System.out.println("]");
	}
	
	public static int[] mergeArray(int[]a ,int []b,int[] c)
	{
		int [] d = new int[a.length+b.length+c.length];
		int index = 0;
		for(int i = 0;i<=a.length-1;i++)
		{
			d[index++]=a[i];
		}
		
	//	int index1 = a.length;
		for(int i = 0;i<=b.length-1;i++)
		{
			d[index++] = b[i];
		}
		
	//	int index2 = a.length+b.length;
		for(int i = 0;i<=c.length-1;i++)
		{
			d[index++] = c[i];
		}
		
		return d;	
	}
	
	public static void main(String[] args) 
	{
		int [] a = {1,2,3,4,5};
		int [] b = {6,7,8};
		int [] c = {9,10};
		
		System.out.println("First Array");
		printElements(a);
		System.out.println("Second Array");
		printElements(b);
		System.out.println("Third Array");
		printElements(c);
		
		System.out.println("Merged Array");
		printElements(mergeArray(a, b, c));
		
	}

}
