package com.collection;

import java.util.ArrayList;
import java.util.ListIterator;

class Emp{
	String name,cmpname;
	int age;
	
	Emp(String name,String cmpname,int age){
		this.name= name;
		this.cmpname= cmpname;
		this.age = age;
		
	}
//	public String toString(){
//		return name+" "+cmpname+" "+age;
//		
//	}
	 void show() {
		System.out.println(name+" "+cmpname+" "+age);
	}
}

public class UserDefineClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Emp> arrlst =new ArrayList<Emp>();
		 Emp e1 = new Emp("AJay","google",101);
		 Emp e2 = new Emp("Bijay","microsoft",102);
		 arrlst.add(e1);
		 arrlst.add(e2);
//		 System.out.println(arrlst); // its provies reference id
		 
		 // BY USING ITERATOR ////
//		 Iterator itra= arrlst.iterator(); // generic bola jata hai <Emp>  karne ko this is defining which type of colletion data are storing in out array list
//	     while(itra.hasNext()){
//	    	 Emp em=(Emp) itra.next();
//	    	 System.out.println(em);
//		  }
		 //BY USING LAMBDA EXPRESSION
//		 arrlst.forEach(
//		    (b)->System.out.println(b)
//		  );
		 
		 ListIterator<Emp> listItera = arrlst.listIterator();
		 
//		 // BY USING LISTITERATOR FORWARD DIRECTION//////
		  while(listItera.hasNext()) {
			  Emp emforwr = (Emp) listItera.next();
			  emforwr.show();
		  }
//		// BY USING LISTITERATOR  BACKWARD DIRECTION//////
			  while(listItera.hasPrevious()) {
				  Emp empback= (Emp) listItera.previous();
				  empback.show();
			  }

		 //
	}

}
