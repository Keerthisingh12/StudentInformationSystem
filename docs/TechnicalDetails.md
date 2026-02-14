# Technical Details

# System Design

The application follows a simple layered approach:

User Input → Menu Controller → Manager Class → Data Storage → File Handling

# Algorithms Used

> Search Operation  
  A linear search is performed through the ArrayList to find a student using the student ID.

> Add Operation  
  Creates a Student object and adds it to the ArrayList.

> Update Operation  
  Finds the student using ID and updates the stored values.

> Delete Operation  
  Removes the student object from the ArrayList.

# Data Structures

ArrayList<Student>  
Used to dynamically store student records during runtime.

# File Handling

Student records are saved in a file named students.txt.  

Each student is stored as a comma-separated line:
ID,Name,Age,Grade,Contact

When the program starts, the file is read and data is loaded into memory.

# Input Validation

The system validates:

> Name → letters and spaces only
> Age → positive integer
> Grade → between 0 and 100
> Contact → exactly 10 digits

Invalid inputs are rejected and the program continues safely.
