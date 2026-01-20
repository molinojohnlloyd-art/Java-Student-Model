class Student {
    // Attributes
    String name;
    int age;
    String course;

    // Method to display student information
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Student Information");
        System.out.println("-------------------");

        // First Student object
        Student student1 = new Student();
        student1.name = "rv";
        student1.age = 20;
        student1.course = "BSIT";

        // Second Student object
        Student student2 = new Student();
        student2.name = "rocky";
        student2.age = 20;
        student2.course = "BSIT";

        // Display information
        student1.displayInfo();
        student2.displayInfo();
    }
}
