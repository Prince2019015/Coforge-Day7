package com.coforge.Day7;

import java.io.IOException;

public class Printer implements AutoCloseable {

	public Printer() {
		System.out.println("Printer resource opened.");
	}

	public void usePrinter() throws IOException {
		System.out.println("Printing document...");
		// throw new IOException("Printer jam"); // uncomment to test exception handling
	}

	@Override
	public void close() throws IOException {
		System.out.println("Printer resource closed.");
	}

}