// Student class represents single student object
// Demonstrates Encapsulation (private fields + getters/setters)

class Student {

    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    // Constructor to initialize student data
    public Student(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.studentId = studentId;
        this.contact = contact;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    public String getStudentId() { return studentId; }
    public String getContact() { return contact; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGrade(double grade) { this.grade = grade; }
    public void setContact(String contact) { this.contact = contact; }

    // Display student information
    public void displayInfo() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Contact: " + contact);
        System.out.println("--------------------------");
    }
}
