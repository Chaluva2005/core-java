class CollegeManagement
{
    // properties
    String collegeName;
    String location;
    int numberOfStudents;
    int numberOfProfessors;
    String principalName;
    double totalFees;
    String collegeType;
    boolean hasHostel;
    boolean hasLibrary;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Education";
    
    // behaviour
    public String enrollStudent(String studentName) 
    {
        System.out.println("Student Enrolled: " + studentName);
        return studentName;
    }

    public int addStudents(int students) 
    {
        System.out.println("Students Added: " + students);
        return students;
    }

    public String assignProfessor(String professorName)
    {
        System.out.println("Assigned Professor: " + professorName);
        return professorName;
    }

    public double collectFee(double amount) 
    {
        System.out.println("Fee Collected: " + amount);
        return amount;
    }

    public boolean openCollege(boolean isOpen)
    {
        System.out.println("College Open: " + isOpen);
        return isOpen;
    }

    public boolean conductExam(boolean status) 
    {
        System.out.println("Exam Conducted: " + status);
        return status;
    }

    public String announceProgram(String programName) 
    {
        System.out.println("Program Announcement: " + programName);
        return programName;
    }

    public int totalStudents(int students) 
    {
        System.out.println("Total Students: " + students);
        return students;
    }

    public String organizeEvent(String eventName)
    {
        System.out.println("Event Organized: " + eventName);
        return eventName;
    }

    public boolean maintainDiscipline(boolean disciplineStatus) 
    {
        System.out.println("Discipline Maintained: " + disciplineStatus);
        return disciplineStatus;
    }
}