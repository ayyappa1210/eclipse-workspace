package com.java.strings;

public class CompareTOMethodExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "apple";
		String str2 = "banana";
		String str3 = "apple";
		String str4 = "Apple"; // Note the uppercase 'A'

		int result1 = str1.compareTo(str2); // str1 < str2 (apple < banana)
		System.out.println(result1); // Output: A negative value (e.g., -1)

		int result2 = str1.compareTo(str3); // str1 == str3 (apple == apple)
		System.out.println(result2); // Output: 0

		int result3 = str2.compareTo(str1); // str2 > str1 (banana > apple)
		System.out.println(result3); // Output: A positive value (e.g., 1)

		int result4 = str1.compareTo(str4); // str1 > str4 (apple > Apple because 'a' > 'A')
		System.out.println(result4); // Output: A positive value (e.g., 32 - the difference in ASCII values)

		String str5 = "applepie";
		int result5 = str1.compareTo(str5); // str1 < str5 (apple < applepie)
		System.out.println(result5); // Output: A negative value

		String str6 = "app";
		int result6 = str1.compareTo(str6); // str1 > str6 (apple > app)
		System.out.println(result6); // Output: A positive value

	}

}
