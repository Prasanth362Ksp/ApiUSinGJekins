package com;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	
@GetMapping(value="/greeetings")
public String getwond(){
	return "Hellow";
}
		
	
	@GetMapping(value="Integervalue")
	public int getInt( ) {
		return 362000;
	}
	@GetMapping(value="BooleanValue")
	public boolean getBool() {
		return  true;
	}
	@GetMapping(value="charValue")
	public char getchar() {
		return  'c';
	}
	
	
@GetMapping(value="/findmax/{a}/{b}")

public int getmax(@PathVariable int a,@PathVariable int b)
	{
		if(a<b) {
		return b;
	}
	else {
		return a;
	}
}

	
	@GetMapping(value="/findMax/{name1}/{name2}")
	public String getMaxlenth(@PathVariable String name1,@PathVariable String name2) {
		
		if(name1.length() > name2.length()) {
			return  name1;
			
		}
		else
		{
			return name2;
		}
	}
	
	
	@GetMapping(value="/webpagelogin")
	public String getWebpagelogin(@RequestParam String name, @RequestParam String password)
	{
		
		if(name.contains("Prasanth") && password.contains("sample123"))
		{
			return "Login Successfullu";
		}
		else {
			return "Login Failed";
		}
		
	}
	
	@GetMapping("/Palindrome")
	public String findPalindrome(@RequestParam String name) {

	    String rev = "";

	    // reverse string properly
	    for (int i = name.length() - 1; i >= 0; i--) {
	        rev = rev + name.charAt(i);
	    }

	    if (name.equalsIgnoreCase(rev)) {
	        return "Palindrome";
	    } else {
	        return "Not Palindrome";
	    }
	}

//	
//	
//	@GetMapping(value="/Febonic") 
//	public int febonicseries(@RequestParam int n1,@RequestParam int n2,@RequestParam int n3) {
//		
//		for(int i=0;i<=7;i++)
//		{
//			n3=n1+n2;
//			System.out.println(n1);;
//
//			n1=n2;
//			n2=n3;
//			
//		
//		}
//		return n1;
//		
//	}
//	
//	@GetMapping(value="multiser/{num1}")
//	public String multipicationSeries(@PathVariable int num1) {
//		
//		//int num = 1;
//		for(int i=1;i<=num1;i++) {
//			
//			//num =num*i;
//		System.out.println(i +"x ="+(num1*i));
//		
//		}
//		return "multiseries";
//		
//	}
//	
//	@GetMapping(value="SequencePrime/{val}/{val2}")
//	public int sequencePrime(@PathVariable int val , @PathVariable int val2) {
//
//		int count = 0;
//		for (int i = 2; i <= 100; i++) { // start from 2
//		    boolean isPrime = true;
//		    for (int j = 2; j * j <= i; j++) { // fix loop condition
//		        if (i % j == 0) {
//		            isPrime = false;
//		            break; // no need to check further
//		        }
//		    }
//		    if (isPrime) {
//		        count++;
//		    }
//		}
//		return count;
//
//	
//	}
//
//	@GetMapping(value="/getdetails")
//	public  List<Employee> getDetails(@RequestBody  List<Employee> e)
//	{
//		
//		return e;
//	}
	
	
//	@GetMapping(value="/getMax")
//	public Employee getMax(@RequestBody List<Employee> le)
//	{
//		
//		return le.stream().max(Comparator.comparing(Employee::getSallary)).get();
//		
//	}
//	@GetMapping(value="/getSorted")
//
//	public List<String> getSorted(@RequestBody List<Employee> le) {
//		
//		
//		return le.stream().map(x->x.getName()).sorted().collect(Collectors.toList());
//	}
	
	
	// female character only print
	
//	@GetMapping( value= "/femalegod")
//	public List<String> femaleGod(@RequestBody List<Employee> le)
//	{
//		
//		
//		return le.stream().filter(x->x.isGender()==false).map(x->x.getName()).collect(Collectors.toList());
//		
//	}
//	
	
	// disending order
	@GetMapping(value="/discending")
	public List<Employee> getDisorder(@RequestBody List<Employee> les)
	{
		return les.stream().sorted(Comparator.comparing(Employee::getId).reversed()).collect(Collectors.toList());
		
	}
	
	//Second max
	
	@GetMapping(value="/secondmax")
	public Employee  getSecondMax(@RequestBody List<Employee>less)
	{
		return less.stream().sorted(Comparator.comparing(Employee::getSallary).reversed()).skip(1).findFirst().orElse(null);
		
	}
	// remove duplicate 
	
	@PostMapping(value="/rms") // post method 
	public List<String> removeDup(@RequestBody List<Employee> rm) {
	    return rm.stream()
	             .map(x -> x.getName())
	             .distinct()
	             .collect(Collectors.toList());
	}
	
	// anymatch 
	
	
	@GetMapping(value="/anymatch")
	public boolean anyMathc(@RequestBody List<Employee> rm) {
		
		return rm.stream().anyMatch(x->x.getName().contains("Shiva"));
	}
	
	// maxmum length of string
	
	@GetMapping(value="/maxleng")
	public Employee maxLength(@RequestBody List<Employee> rm) 
	{
		return rm.stream().max(Comparator.comparingInt(x->x.getName().length())).get();
		
	}
	
	// grouping 
	 @GetMapping(value="/groupingby")
	 public Map<String,Long> groupingBy(@RequestBody List<Employee>  gb)
	 {
		 return gb.stream().collect(Collectors.groupingBy(x->x.getName(),Collectors.counting()));		 
	 }

	 // arraylist to mapping 
	 @GetMapping(value="/mapping")
	 public Map<Integer,Employee> arrayListMapping(@RequestBody List<Employee> alm)
	 {
		 
		 return alm.stream().collect(Collectors.toMap(x->x.getId(), y->y));
	 }
	 // toSet
	 
	 @GetMapping(value="/toset")
	 public Set<String> setTheValues(@RequestBody List<Employee> ts)
	 {
		 return ts.stream().map(x->x.getName()).collect(Collectors.toSet());
	 }
	 
	 // summinging
	 
	 @GetMapping(value="/sum")
	 public int totlaSalry(@RequestBody List<Employee> ts)
	 {
		 return ts.stream().collect(Collectors.summingInt(x->x.getSallary()));
	 }
	 
	 
	 
	 // 

	 @GetMapping(value = "/Armstrong/{number}")
	 public String armsStrong(@PathVariable int number) {
	     int arms = number; // store original number
	     int count = 0;

	     // Step 1: count digits
	     for (int i = number; i > 0; i = i / 10) {
	         count++;
	     }

	     int sum = 0;

	     for (int i = arms; i > 0; i = i / 10) { 
	         int a = i % 10;
	         int muli = 1;

	         for (int j = 0; j < count; j++) { 
	             muli = muli * a;
	         }

	         sum = sum + muli;
	     }

	     if (arms == sum) {
	         return "Armstrong Number";
	     } else {
	         return "Not an Armstrong Number";
	     }
	 }

	 
	
	 
	 
	 
	 
	 
	 
	 
	 
//	 // Arraylist to  array
//	 
//	 @GetMapping(value="/arrayLtoArray")
//	 public Object[] arrayLtoArray(@RequestBody List<Employee> alTA)
//	 {
//		 
//		 Employee [] emps =al
//		 
//	 }
	 
	 
}