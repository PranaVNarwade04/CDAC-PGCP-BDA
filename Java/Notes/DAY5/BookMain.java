package com.cdac;

import java.util.Scanner;

public class BookMain
{

public static void main(String[] args) 
{
	   BookManagement bm = new BookManagement();
	   Book[] b= bm.createArrayofBook();
	   bm.displayBooks(b);
	   bm.findmaxBook(b);
	   
	
}
	
}


  
