class School
{
    // properties
    String schoolName;
    String location;
    int numberOfStudents;
    int numberOfTeachers;
    String principalName;
    double feeAmount;
    String schoolType;
    boolean hasPlayground;
    boolean hasLibrary;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Education";
    
    // behaviour
    public String conductClass(String subjectName) 
    {
        System.out.println("Conducting Class: " + subjectName);
        return subjectName;
    }

    public int admitStudent(int newStudents) 
    {
        System.out.println("Admitting Students: " + newStudents);
        return newStudents;
    }

    public String assignTeacher(String teacherName)
    {
        System.out.println("Assigned Teacher: " + teacherName);
        return teacherName;
    }

    public double collectFee(double fee) 
    {
        System.out.println("Collected Fee: " + fee);
        return fee;
    }

    public boolean openPlayground(boolean isOpen)
    {
        System.out.println("Playground Open: " + isOpen);
        return isOpen;
    }

    public boolean conductExam(boolean examStatus) 
    {
        System.out.println("Exam Conducted: " + examStatus);
        return examStatus;
    }

    public String announceEvent(String eventName) 
    {
        System.out.println("Event Announcement: " + eventName);
        return eventName;
    }

    public int totalStudents(int students) 
    {
        System.out.println("Total Students: " + students);
        return students;
    }

    public String organizeFunction(String functionName)
    {
        System.out.println("Function Organized: " + functionName);
        return functionName;
    }

    public boolean maintainDiscipline(boolean disciplineStatus) 
    {
        System.out.println("Discipline Maintained: " + disciplineStatus);
        return disciplineStatus;
    }
}