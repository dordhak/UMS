package university.management.system;

import java.io.*; // This covers the file class and methods 
import java.util.*; // This allows a Scanner class to actuall read the files

public class Conn {
    // Define paths for your "tables"
    
    public static final String STUDENT_FILE = "students.txt"; // Student Data and Table is in students.txt and yadda for the other two
    public static final String TEACHER_FILE = "teachers.txt"; // You can check the txt files in the test folder, but by default, they're stored with unique data in columns. So Name, Number etc are sitting next too each other in the txt file, each row being a single account
    public static final String LOGIN_FILE = "login.txt"; //
    public static final String ACADEMICLEADERS_FILE = "academic_leaders.txt"; //

    public Conn() { //Constructor
        // Ensure files exist on startup
        try {
            new File(STUDENT_FILE).createNewFile(); // So technically, as this a constructor method, we are constructing a new file object.  
            new File(TEACHER_FILE).createNewFile(); // Constructing a new object is the default, but if the object already exists like it has been declared in the main public class, it gets left alone
            new File(LOGIN_FILE).createNewFile(); // Basically, we check if the txt fiel exist, if not, we don't do anything, program returns flase 
            new File (ACADEMICLEADERS_FILE).createNewFile();
        } catch (IOException e) { // This an Emergency Protocl of Input/Output Errors
            e.printStackTrace(); //In this case, when file creation fails we can get detailed error message too figure out 
        }
    }
}


