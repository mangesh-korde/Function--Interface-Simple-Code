package com.mangesh;

import java.util.function.Function;

public class App {

	public static void main(String[] args) {
		
	//1..............................................
	Function<Integer,String> f=(a)->
	{
		return "Aadi Muthe";
	};
	
	String str=f.apply(12);
	System.out.println(str);
	
	
	//2.................................................
	
	Function<Double,Integer> f1=(i)->
	{
		return 2;
	};
	
	System.out.println(f1.apply(23.78));
	
	//3................................................
	Function<Integer,Integer> f3=(a)->
	{
		return a;
	};
	
	Integer data= f3.apply(35);
	System.out.println(data);
	
	//4.....................................................
	Function<String ,Boolean> f4=(strdata)->
	{
		if(strdata.equals("mangesh"))
		{
			return true;
		}
		return false;
	};
	
	System.out.println(f4.apply("mangesh"));
	
	//5..............................................................
	Function<Double,Double> f5=(a)->
	{
		return 90.0;
	};
	
	System.out.println(f5.apply(34.80));
	
	
	//6..................................................................
	
	}
}
