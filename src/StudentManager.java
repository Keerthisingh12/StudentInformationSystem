import java.util.ArrayList;

// Handles all business logic like add, search, update, delete,view

class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Returns student list (used for file persistence)
    public ArrayList<Student> getStudents() {
        return students;
    }

    // Add new student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student Added Successfully!");
    }

    // View all students
    public void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for(Student s : students) {
            s.displayInfo();
        }
    }

    // Search student using ID
    public Student searchById(String id) {

        for(Student s : students) {
            if(s.getStudentId().equalsIgnoreCase(id))
                return s;
        }
        return null;
    }

    // Delete student
    public void deleteStudent(String id) {

        Student s = searchById(id);

        if(s != null) {
            students.remove(s);
            System.out.println("Student Deleted!");
        }
        else {
            System.out.println("Student Not Found!");
        }
    }

    // Update student details
    public void updateStudent(String id, String name, int age, double grade, String contact) {

        Student s = searchById(id);

        if(s != null) {
            s.setName(name);
            s.setAge(age);
            s.setGrade(grade);
            s.setContact(contact);
            System.out.println("Student Updated Successfully!");
        }
        else {
            System.out.println("Student Not Found!");
        }
    }
}
