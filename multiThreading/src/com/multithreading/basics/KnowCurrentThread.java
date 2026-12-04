package com.multithreading.basics;

public class KnowCurrentThread {

	public static void main(String[] args) {
		
		System.out.println("This code is executed by [" + Thread.currentThread().getName() + "] thread");
		System.out.println("This is my HELLO-WORLD program");

	}

}
