public class Main {
    public static void main(String[] args) {

        // Creates three students
        Student student1 = new Student(
            "James Smith",
            new DateOfBirth(5, 12, 2002),
            "james@example.com",
            "512-555-0101",
            "Freshman",
            new String[]{"Math", "Java"}
        );

        Student student2 = new Student(
            "Sarah Johnson",
            new DateOfBirth(8, 20, 2001),
            "sarah@example.com",
            "512-555-0102",
            "Sophomore",
            new String[]{"Java", "English", "Networking"}
        );

        Student student3 = new Student(
            "Michael Brown",
            new DateOfBirth(3, 15, 2000),
            "michael@example.com",
            "512-555-0103",
            "Junior",
            new String[]{"Python", "Database", "Math", "Java"}
        );

        // Displays student information
        student1.printMe();
        student2.printMe();
        student3.printMe();

        // Displays total students
        System.out.println("Total Students: " 
                           + Student.getStudentCount());
    }
}
