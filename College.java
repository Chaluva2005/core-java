class College
{
	// properties
	String collegeName;
	String location;
	int numberOfStudents;
	int numberOfLecturers;
	String principalName;
	double courseFee;
	String universityAffiliation;
	boolean hasHostel;
	boolean hasLibrary;
	int establishedYear;
	static String country = "India";
	static String educationType = "Higher Education";
	
	// behaviour
    public String conductLecture(String subject) 
	{
        System.out.println("Conducting Lecture: " + subject);
		return subject;
    }

    public int enrollStudent(int newStudents) 
	{
        System.out.println("Enrolling Students: " + newStudents);
        return newStudents;
    }

    public String assignLecturer(String lecturerName)
	{
        System.out.println("Assigned Lecturer: " + lecturerName);
        return lecturerName;
    }

    public double collectFee(double feeAmount) 
	{
        System.out.println("Collected Fee: " + feeAmount);
        return feeAmount;
    }

    public boolean openLibrary(boolean isOpen)
	{
        System.out.println("Library Open: " + isOpen);
        return isOpen;
    }

    public boolean conductExam(boolean examStatus) 
	{
        System.out.println("Exam Conducted: " + examStatus);
        return examStatus;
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

    public String organizeFest(String festName)
	{
        System.out.println("Fest Organized: " + festName);
        return festName;
    }

  }