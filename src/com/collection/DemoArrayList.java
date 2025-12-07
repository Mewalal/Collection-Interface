package com.collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class DemoArrayList {
	
//	public String toString() {
//		return getClass().getName() + "@" + Integer.toHexString(hashCode());
//	}
//	public String toString() {
//		return "overiding and i can print my own id as i want";
//	}


	public static void main(String[] args) {
//		DemoArrayList al = new DemoArrayList();
//		System.out.println(al);
		
		List arrlst= new ArrayList(); // blank array is created with size 10 but it will increase by 50% when more than 10 object will be insert
		// array list ka  Constructor  1 hai ArrayList()
//		System.out.println(arrlst);
		arrlst.add(10);
		arrlst.add("hello");
		
//	    System.out.println(arrlst);
		ArrayList arrlst1 = new ArrayList(2); // size will be 2 but it will also increae by 50% when more than 2 object will insert
		// ArrayList ka Constructor 2 hai ArrayList(2);
		
		ArrayList arrlst2 = new ArrayList(arrlst);
		arrlst.add("Hello");
		arrlst.add("bye");
//		System.out.println(arrlst2);
		arrlst.add(2, 44); // insert 44 in index 2
		arrlst.set(2, 60); // remove 44 and insert 60 at index 2
//		arrlst2.removeAll(arrlst);
		System.out.println(arrlst);
	

//		for(int i=0; i<arrlst.size(); i++) {
//			 System.out.println(arrlst.get(i));
//			
//		} // itrating data by using for loop		
		
//		for(Object i: arrlst) {
//			System.out.println(i);
//		} // by using for each loop
		
		//ITERATOR METYHOD
		 Iterator ut = arrlst.iterator();
		 while(ut.hasNext()) {
			Object obj = (Object) ut.next();
			System.out.println(obj);
		 }
		

	}

}
