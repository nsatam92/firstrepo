
public class whtaisstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		//String is an object which represents a sequence of characters
		//There are two ways of creating strings i.e String and Stringliteral
		
		//Stringliteral
		String s1 = "Myname";
		String s2 = "is";
		System.out.println(s1);
		System.out.println(s2);
		
		//Strings
		String s3 = new String("Nilesh");
		String s4 = new String("Dhanashri nilesh satam");
		
		String[] splistring = s4.split(" ");
		System.out.println(splistring[1]);
		
		//print the characters in sequence
		for (int i=0; i<s3.length(); i++)
		{
			System.out.println(s3.charAt(i));
		}
		
		//Print the characters in reverse sequence
		for (int i=s4.length()-1; i>=0; i--)
		{
			System.out.println(s4.charAt(i));
		}

	}

}
