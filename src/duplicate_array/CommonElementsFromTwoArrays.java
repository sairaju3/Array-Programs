package duplicate_array;

public class CommonElementsFromTwoArrays 
{
	public static void commonElements(int[] a,int[] b)
	{
		int visited = Integer.MIN_VALUE;
		boolean found = true;
		
		for(int i=0;i<=a.length-1;i++)
		{
			for(int j = 0;j<=b.length-1;j++)
			{
				if(a[i]==b[j])
				{
					System.out.print(a[i]+" ");
					found = false;
				}
			}
		}
		if(found)
			System.out.println("No Common Elements");
		
	}
	public static void main(String[] args) 
	{
		int [] a = {1,2,3,4,5,1};
		int [] b = {6,7,6,4,2,1};
//		int [] b = {6,7,8,9,10};
		
		
		commonElements(a, b);
		
	}

}
