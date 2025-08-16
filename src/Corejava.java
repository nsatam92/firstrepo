import java.util.ArrayList;

public class Corejava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//data types and variables:
		int x = 5;
		String name = "nilesh";
		double n = 7.22;
		boolean why = true;
		
		System.out.println(x + " is an integer stored");
		System.out.println(name + " is my name");
		System.out.println(n +" is the decimal I have given");
		System.out.println(why + " Yes, i wrote this code");
		
		
		//Arrays:
		//below is thesyntax
		int[] xyz = {1,2,3,4,5,6,7,8,9,10};
		//inbelow code i made a mistake of round brackets instead of the curly brackets
		String[] myname = {"Nilesh", "Sadanand", "Satam"};
		//to access any items in the array you need to give the index and name
		//Note: Index starts with 0
		//suppose i want to print 4
		System.out.println(xyz[3]);
		
		//Using for loop on the above array
		//what mistakes i made in this code: 1. in for statement i forgot the ; 2. in if condition i forgot the brackets
		for (int i=0; i<xyz.length; i++)
		{
			if (xyz[i]%2 == 0)
					{
				System.out.println(xyz[i] +" is divisble by 2");
					}
			
		}
		
		//Enhanced forloop
		//it picks up value from string everytime and assigns it to a
		for (String a: myname)
		{
			System.out.println(a);
		}
		
		
		//Arraylist
		//Also for arraylist you can use the .length method, you need to use the size method.. refer the for loop given below
		ArrayList<String> alist = new ArrayList<String>();
		alist.add("Dhanashri");
		alist.add("Nilesh");
		alist.add("Satam");
		System.out.println(alist);
		System.out.println(alist.get(0));
		//normal for loop
		for (int i = 0; i<alist.size(); i++)
		{
			System.out.println(alist.get(i));
		}
		//Enhanced For loop
		for (String j : alist) 
		{
			System.out.println(j);
		}
	}

}
