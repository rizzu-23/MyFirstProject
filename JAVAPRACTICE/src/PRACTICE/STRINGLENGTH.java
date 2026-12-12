package PRACTICE;

public class STRINGLENGTH {

	public static void main(String[] args) 
	{
		String str="java programming";
		//length()
		System.out.println(str.length());
		//charAt()
		System.out.println(str.charAt(2));
		//substring()
		System.out.println(str.substring(3,7));
		//contains()
		System.out.println(str.contains("program"));
		//equals()
		String str1="rizzu";
	    String str2="rizzu";
		System.out.println(str1.equals(str2));
		//equalsIgnoreCase()
		String str3="RIZZU";
		String str4="rizzu";
		System.out.println(str1.equalsIgnoreCase(str2));
		//StartsWith && endsWith()
		String str5="Programming";
		System.out.println(str5.startsWith("Pro"));
		System.out.println(str5.endsWith("ing"));
		//toUpperCase()
		String s="java";
		System.out.println(s.toUpperCase());
		//toLowerCase()
		String s1="JAVA";
		System.out.println(s1.toLowerCase());
		//trim()
		String s2=" java ";
		System.out.println(s2.trim());
		//isEmpty()
		String p="";
		System.out.println(p.isEmpty());
		//concat()
		String r="java";
		String S="Program";
		System.out.println(r.concat(S));
		//String buffer && String Builder
	
		
		
	}

}
