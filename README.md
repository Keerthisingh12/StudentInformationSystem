# Student Information System - Java

# About the Project

This is a simple console-based Student Information System built using Java.  
The program allows users to manage student records from the terminal. 
It was created to practice Java basics, object-oriented programming, file handling, and input validation.
The system stores student details such as name, age, grade, student ID, and contact number.
It also saves the data in a file so the information is not lost when the program is closed.

# What the Program Can Do

> Add a new student with details
> View all saved students
> Search for a student using their ID
> Update student information
> Delete a student record
> Validate inputs (name, age, grade, contact)
> Save and load data automatically using a text file

# Technologies Used
> Java (JDK 8 or higher)
> ArrayList for storing records
> File handling using FileWriter and Scanner
> Regular expressions for basic validation
> Command line / VS Code for running the program

# How to Run the Project

1. Open the project folder in terminal or VS Code  

2. Change directory to src
   cd src

3. Compile the files:
   javac *.java

4. Run the program:
   java StudentInformationSystem

The menu will appear in the terminal and you can choose options by entering numbers. Shown as follows:
===== STUDENT INFORMATION SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Delete Student
5. Update Student
6. Exit
Enter choice:

# Validation Rules

> Name should contain only letters and spaces  
> Age must be a positive number  
> Grade must be between 0 and 100  
> Contact number must be exactly 10 digits  

If invalid input is entered, the program will show an error message and return to the menu.

# Project Structure

src/ → contains all Java source files  
docs/ → documentation files  
test_data/ → sample input and test cases  
students.txt → file where student records are stored  

Main Java files:

Student.java – defines student object and fields  
StudentManager.java – handles add, search, update, delete logic  
ValidationUtils.java – contains validation methods  
FileHandler.java – saves and loads student data from file  
StudentInformationSystem.java – main menu-driven program  

# Why I Built This

This project helped me understand:

> How to design a menu-based Java program  
> How classes interact in a real application  
> How to store data using ArrayList  
> How to persist data using files  
> How to safely handle user input without crashing  

Author
Keerthi G Singh


