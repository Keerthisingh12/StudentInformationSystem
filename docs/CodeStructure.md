# Code Structure

The project follows a modular design where each class has a specific role.

> StudentInformationSystem.java  
  This is the main class. It displays the menu, accepts user input, and connects all other classes.

> Student.java  
  Represents a student object and stores student details such as name, age, grade, ID, and contact. It uses encapsulation with private fields and getters/setters.

> StudentManager.java  
  Handles the main operations including adding, viewing, searching, updating, and deleting students. It uses an ArrayList to store student records dynamically.

> ValidationUtils.java  
  Contains helper methods to validate user inputs like checking name format, valid age range, grade limits, and contact number format.

> FileHandler.java  
  Handles saving student data into a file and loading it when the program starts.

# Folder layout:

src/ → Java source code  
docs/ → documentation  
test_data/ → sample inputs and testing files  
students.txt → stored student records
