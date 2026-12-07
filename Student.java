public class Student {

    private String name;
    private DateOfBirth dateOfBirth;
    private String email;
    private String phoneNumber;
    private String stage;
    private String[] courses;

    private final int Max_Cources= 6;


    // keep track of the number of students
    private static int studentCount = 0;

    // cxonstruct to intialized student information
    public Student(String name, DateOfBirth dateOfBirth, 
                   String email, String phoneNumber, 
                   String stage, String[] courses) {
       
       
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;


        if (courses.length > Max_Cources) {
            throw new IllegalArgumentException("Too many courses");
        }
           this.courses = courses;
            studentCount++;
        }


        public static int getStudentCount() {
            return studentCount;
        }

        public void printMe() {
            System.out.println("Name: " + name);
            System.out.println("Date of Birth: " + dateOfBirth);
            System.out.println("Email: " + email);
            System.out.println("Phone Number: " + phoneNumber);
            System.out.println("Stage: " + stage);
            System.out.print("Number of Courses: " + courses.length);

          System.out.print("Courses: ");
            for (String course : courses) {
                System.out.print(course );
            }
            System.out.println();
        
            System.out.println();

        }
     }
