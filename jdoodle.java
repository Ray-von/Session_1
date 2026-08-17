class Student {
    
    int studentId;
    String name;
    String branch;

    
    Student(int studentId, String name, String branch) {
        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
    }

    
    void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Branch     : " + branch);
        System.out.println();
    }

    
    public static void main(String[] args) {
        // Creating 3 student objects
        Student s1 = new Student(101, "Rahul", "Computer Science");
        Student s2 = new Student(102, "Priya", "Electronics");
        Student s3 = new Student(103, "Aman", "Mechanical");

        // Displaying student details
        s1.display();
        s2.display();
        s3.display();
    }
}