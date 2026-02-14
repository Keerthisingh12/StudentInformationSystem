# Testing Evidence

===== STUDENT SYSTEM =====
1. Add Student
2. View Students
3. Search Student
4. Delete Student
5. Update Student
6. Exit

# Test Case 1 – Add Student (Valid Input)

Enter choice: 1
Enter ID: 12
Enter Name: Keerthi 
Enter Age: 45
Enter Grade: 56
Enter Contact: 6789012345

Student Added Successfully!

Expected Result:
Student is added and visible in the list.

# Test Case 2 – Invalid Name
Enter Name: Keerthi1234

Expected Result:
System shows "Invalid Name".

# Test Case 3 – Invalid Age
Enter Age: -45

Expected Result:
System shows "Invalid Age".

# Test Case 4 – Invalid Grade Type

Enter Grade:abc

Expected Result:
System shows "Invalid Grade".

# Test Case 5 – Invalid Contact

Enter Contact:12345

Expected Result:
System shows "Invalid Contact".

# Test Case 6 – Search Student
Input:
Existing ID

Expected Result:
Correct student details displayed.

# Test Case 7 – Update Student
Input:
Existing ID with new details

Expected Result:
Student information updated successfully.

# Test Case 8 – Delete Student
Input:
Existing ID

Expected Result:
Student removed from system.

# Test Case 9 - View Student
Enter choice: 2

Expected Result:
List of stored student details displyed one by one.

