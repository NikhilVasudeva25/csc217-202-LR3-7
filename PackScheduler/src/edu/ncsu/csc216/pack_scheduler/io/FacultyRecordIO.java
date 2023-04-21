package edu.ncsu.csc216.pack_scheduler.io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import edu.ncsu.csc216.pack_scheduler.user.Faculty;
import edu.ncsu.csc216.pack_scheduler.util.LinkedList;
/**
 * This class is a Reader and Writer of Faculty Directory text files that consist of Faculties
 * @author nikhil, Wesley, Matthew
 *
 */
public class FacultyRecordIO {
	/**
	 * Reads Faculty Records from a text file 
	 * @param fileName The name of the file being read
	 * @return LinekdList of the Faculty Directory after being read
	 * @throws FileNotFoundException if File cannot be read
	 */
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
	/**
	 * Writes Faculty Records to a text file
	 * @param fileName The name of the file being read
	 * @param list The list of Faculty Records being written
	 * @throws IOException if cannot write file
	 */
	public static void writeFacultyRecords(String fileName, LinkedList<Faculty> list) throws IOException {
		try (PrintWriter out = new PrintWriter(new FileOutputStream(fileName))) {
			for (int a = 0; a < list.size(); a++) out.println(list.get(a).toString());
		} catch (FileNotFoundException e) {
			throw new IOException();	
		}
		
		
	}
}
