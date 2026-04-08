class Library
{
    // properties
    String libraryName;
    String location;
    int numberOfBooks;
    int numberOfStaff;
    String headLibrarian;
    double membershipFee;
    String libraryType;
    boolean hasReadingRoom;
    boolean hasDigitalSection;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Education";
    
    // behaviour
    public String issueBook(String bookName) 
    {
        System.out.println("Issuing Book: " + bookName);
        return bookName;
    }

    public int addBooks(int newBooks) 
    {
        System.out.println("Adding Books: " + newBooks);
        return newBooks;
    }

    public String assignStaff(String staffName)
    {
        System.out.println("Assigned Staff: " + staffName);
        return staffName;
    }

    public double collectFee(double feeAmount) 
    {
        System.out.println("Collected Fee: " + feeAmount);
        return feeAmount;
    }

    public boolean openReadingRoom(boolean isOpen)
    {
        System.out.println("Reading Room Open: " + isOpen);
        return isOpen;
    }

    public boolean conductMaintenance(boolean status) 
    {
        System.out.println("Maintenance Done: " + status);
        return status;
    }

    public String announceEvent(String eventName) 
    {
        System.out.println("Event Announcement: " + eventName);
        return eventName;
    }

    public int totalBooks(int books) 
    {
        System.out.println("Total Books: " + books);
        return books;
    }

    public String organizeProgram(String programName)
    {
        System.out.println("Program Organized: " + programName);
        return programName;
    }

    public boolean maintainSilence(boolean silenceStatus) 
    {
        System.out.println("Silence Maintained: " + silenceStatus);
        return silenceStatus;
    }
}	