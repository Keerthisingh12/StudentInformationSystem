import java.util.Scanner;

// Main class that runs menu-driven application
public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Load existing students from file when program starts
        FileHandler.loadStudents(manager.getStudents());

        boolean running = true;

        // Main loop keeps program running until user exits
        while(running) {

            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            int choice;

            // Validate menu input (must be integer)
            if(sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();   
            }
            else {
                System.out.println("Invalid choice!");
                sc.nextLine();   
                continue;        
            }

            switch(choice) {

                // ADD STUDENT 
                case 1:
                    //Enter ID can be letters or numbers or combination 
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    
                    //Enter Name
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    // Validate name (letters + spaces only)
                    if(!ValidationUtils.isValidName(name)) {
                        System.out.println("Invalid Name!");
                        break;
                    }

                    //  AGE INPUT + VALIDATION 
                    System.out.print("Enter Age: ");

                    if(!sc.hasNextInt()) {
                        System.out.println("Invalid Age! Must be number.");
                        sc.nextLine();  
                        break;
                    }

                    int age = sc.nextInt();
                    sc.nextLine();   

                    if(!ValidationUtils.isValidAge(age)) {
                        System.out.println("Invalid Age! Must be positive.");
                        break;
                    }

                    //  GRADE INPUT + VALIDATION 
                    System.out.print("Enter Grade: ");

                    if(!sc.hasNextDouble()) {
                        System.out.println("Invalid Grade! Must be number.");
                        sc.nextLine();   
                        break;
                    }

                    double grade = sc.nextDouble();
                    sc.nextLine();   

                    if(!ValidationUtils.isValidGrade(grade)) {
                        System.out.println("Invalid Grade! Must be 0-100.");
                        break;
                    }

                    //  CONTACT INPUT + VALIDATION
                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    if(!ValidationUtils.isValidContact(contact)) {
                        System.out.println("Invalid Contact! Must be 10 digits.");
                        break;
                    }

                    // Create and store student
                    Student s = new Student(name, age, grade, id, contact);
                    manager.addStudent(s);

                    // Save to file after adding
                    FileHandler.saveStudents(manager.getStudents());
                    break;

                //  VIEW STUDENTS 
                case 2:
                    manager.viewStudents();
                    break;

                // SEARCH STUDENT 
                case 3:
                    System.out.print("Enter ID to Search: ");
                    String searchId = sc.nextLine();

                    Student found = manager.searchById(searchId);

                    if(found != null)
                        found.displayInfo();
                    else
                        System.out.println("Student Not Found!");
                    break;

                //  DELETE STUDENT
                case 4:
                    System.out.print("Enter ID to Delete: ");
                    String deleteId = sc.nextLine();

                    manager.deleteStudent(deleteId);
                    FileHandler.saveStudents(manager.getStudents());
                    break;

                // UPDATE STUDENT 
                case 5:

                    System.out.print("Enter ID to Update: ");
                    String updateId = sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    if(!ValidationUtils.isValidName(newName)) {
                        System.out.println("Invalid Name!");
                        break;
                    }

                    //NEW AGE 
                    System.out.print("Enter New Age: ");

                    if(!sc.hasNextInt()) {
                        System.out.println("Invalid Age!");
                        sc.nextLine();
                        break;
                    }

                    int newAge = sc.nextInt();
                    sc.nextLine();   

                    if(!ValidationUtils.isValidAge(newAge)) {
                        System.out.println("Invalid Age!");
                        break;
                    }

                    //  NEW GRADE 
                    System.out.print("Enter New Grade: ");

                    if(!sc.hasNextDouble()) {
                        System.out.println("Invalid Grade!");
                        sc.nextLine();
                        break;
                    }

                    double newGrade = sc.nextDouble();
                    sc.nextLine();   

                    if(!ValidationUtils.isValidGrade(newGrade)) {
                        System.out.println("Invalid Grade!");
                        break;
                    }

                    // NEW CONTACT 
                    System.out.print("Enter New Contact: ");
                    String newContact = sc.nextLine();

                    if(!ValidationUtils.isValidContact(newContact)) {
                        System.out.println("Invalid Contact!");
                        break;
                    }

                    // Update and save
                    manager.updateStudent(updateId, newName, newAge, newGrade, newContact);
                    FileHandler.saveStudents(manager.getStudents());
                    break;

                //  EXIT 
                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
