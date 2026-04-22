package com.pluralsight;

import java.io.*;
import java.util.Scanner;
import java.io.PrintStream;
import java.util.regex.*;

public class Main {

    static void main(String[] args) {

        // calls the variables to assign null in order to close the file at the end
        BufferedReader bufferedReader = null;
        PrintStream printer = null;

        // scanner for user input
        Scanner userInput = new Scanner(System.in);

        System.out.print("Enter the name of the employee file to process: ");
        String fileName = userInput.nextLine().trim().toLowerCase();

        System.out.println("What would you like to name this file?: ");
        String fileNameChosen = userInput.nextLine().trim().toLowerCase();

        try {
            // variables to read the file, NOTE: fileName string in FileReader()
            // instead of hardcoding an actual file name to let user input
            FileReader fileReader = new FileReader(fileName);
            bufferedReader = new BufferedReader(fileReader);

            // variables to write the file, NOTE: fileNameChosen string in FileOutputStream()
            // instead of hardcoding the file name you chose beforehand, lets you input one
            FileOutputStream fileOutputStream = new FileOutputStream(fileNameChosen);
            printer = new PrintStream(fileOutputStream);

            // header for file/ list, need to find out how to do it properly
            printer.println("| ID     | Name                 | Gross Pay");

            String lines = bufferedReader.readLine();

            // skip the first line and read again
            lines = bufferedReader.readLine();

            //
            while (lines != null)
            {

                // create an array to read using | as the delimiter for the .csv file
                String[] columns = lines.split(Pattern.quote("|"));

                int id = Integer.parseInt(columns[0].trim());
                String name = columns[1].trim();
                double hours = Double.parseDouble(columns[2].trim());
                double payRate = Double.parseDouble(columns[3].trim());

                // creates new employee object
                Employee employee = new Employee(id, name, hours, payRate);

                // prints to file
                printer.printf("| %-6d | %-20s | $%-11.2f \n",
                        employee.getId(),
                        employee.getName(),
                        employee.getGrossPay());

                // this is just to help visualize what it could look like
                // in the created file, but in the terminal instead
//              System.out.printf("| %-6d | %-20s | $%-11.2f \n",
//                      employee.getId(),
//                      employee.getName(),
//                      employee.getGrossPay());

                // breaks endless loop problem
                lines = bufferedReader.readLine();
            }

        }
        catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }

        finally
        {
            // closes file
            try
            {
                if (bufferedReader != null) {bufferedReader.close();}
                if (printer != null) {printer.close();}
            }
            catch (IOException e)
            {
                System.out.println("Error: " + e.getMessage());
            }
        }

        userInput.close();
    }
}