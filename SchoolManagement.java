class SchoolManagement
{
    // properties
    String schoolName;
    String location;
    int numberOfStudents;
    int numberOfTeachers;
    String principalName;
    double totalFees;
    String schoolType;
    boolean hasLibrary;
    boolean hasTransport;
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

    public String assignTeacher(String teacherName)
    {
        System.out.println("Assigned Teacher: " + teacherName);
        return teacherName;
    }

    public double collectFee(double amount) 
    {
        System.out.println("Fee Collected: " + amount);
        return amount;
    }

    public boolean openSchool(boolean isOpen)
    {
        System.out.println("School Open: " + isOpen);
        return isOpen;
    }

    public boolean conductExam(boolean status) 
    {
        System.out.println("Exam Conducted: " + status);
        return status;
    }

    public String announceHoliday(String holidayName) 
    {
        System.out.println("Holiday Announcement: " + holidayName);
        return holidayName;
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