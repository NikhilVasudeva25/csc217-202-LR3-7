package edu.ncsu.csc216.pack_scheduler.io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.util.LinkedList;

public class FacultyRecordIO {
	public static LinkedList<Faculty> readFacultyRecords(String fileName) throws FileNotFoundException {
		
		
		Scanner fileScanner = new Scanner(new FileInputStream(fileName));
		
		LinkedList<Faculty> list = new LinkedList<Faculty>();
		
		while (fileScanner.hasNextLine()) {
			String line = fileScanner.nextLine();
			
			try (Scanner lineReader = new Scanner(line)) {
				lineReader.useDelimiter(",");
				
				list.add(new Faculty(lineReader.next(), lineReader.next(), lineReader.next(), 
						lineReader.next(), lineReader.next(), lineReader.nextInt()));
				
			} catch (Exception e) {
				System.out.println("Failed to create faculty.");
			}
		}
		
		fileScanner.close();
		return list;
		
	}
	
	public static void writeFacultyRecords(String fileName, LinkedList<Faculty> list) throws IOException {
		try (PrintWriter out = new PrintWriter(new FileOutputStream(fileName))) {
			for (int a = 0; a < list.size(); a++) out.println(list.get(a).toString());
		} catch (FileNotFoundException e) {
			throw new IOException();
		}
		
		
	}
}
