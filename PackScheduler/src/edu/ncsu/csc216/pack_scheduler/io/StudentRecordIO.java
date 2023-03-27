package edu.ncsu.csc216.pack_scheduler.io;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;
import java.io.FileInputStream;

import edu.ncsu.csc216.pack_scheduler.user.Student;
import edu.ncsu.csc217.collections.list.SortedList;

/**
 * This class represents a student record at a University
 *
 * @author Nikhil Vasudeva, Matthew West, Wesley Yu
 */
public class StudentRecordIO {
    /**
     * Reads student records from input file
     *
     * @param fileName                  name of file given by user
     * @throws FileNotFoundException    if input file is not found in file system
     * @return                          SortedList of Student Records
     */
    public static SortedList<Student> readStudentRecords(String fileName) throws FileNotFoundException {
        Scanner in = new Scanner(new FileInputStream(fileName));
        SortedList<Student> temp = new SortedList<>();
        while (in.hasNextLine()) {
            try {
                String line = in.nextLine();
                Scanner lineScanner = new Scanner(line);
                lineScanner.useDelimiter(",");
                temp.add(new Student(lineScanner.next(), lineScanner.next(), lineScanner.next(), lineScanner.next(), lineScanner.next(), lineScanner.nextInt()));
                lineScanner.close();
            } catch (Exception e) {
                System.out.print("Exception!");
            }
        }
        return temp;


    }

    /**
     * Writes Student in SortedList of Students represented in the file given by the user.
     *
     * @param fileName          name of file given by user
     * @param studentDirectory  SortedList directory that stores the record of Students
     * @throws IOException      if unable to the write the file
     */
    public static void writeStudentRecords(String fileName, SortedList<Student> studentDirectory) throws IOException {
        PrintStream fileWriter = new PrintStream(fileName);

        for (int i = 0; i < studentDirectory.size(); i++) {
            fileWriter.println(studentDirectory.get(i).toString());
        }

        fileWriter.close();

    }

}
