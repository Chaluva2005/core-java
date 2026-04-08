class Gym
{
    // properties
    String gymName;
    String location;
    int numberOfMembers;
    int numberOfTrainers;
    String headTrainer;
    double monthlyFee;
    String gymType;
    boolean hasCardioSection;
    boolean hasWeightSection;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Fitness";
    
    // behaviour
    public String startWorkout(String workoutName) 
    {
        System.out.println("Workout Started: " + workoutName);
        return workoutName;
    }

    public int addMembers(int members) 
    {
        System.out.println("Members Added: " + members);
        return members;
    }

    public String assignTrainer(String trainerName)
    {
        System.out.println("Assigned Trainer: " + trainerName);
        return trainerName;
    }

    public double collectFee(double amount) 
    {
        System.out.println("Fee Collected: " + amount);
        return amount;
    }

    public boolean openGym(boolean isOpen)
    {
        System.out.println("Gym Open: " + isOpen);
        return isOpen;
    }

    public boolean conductTraining(boolean status) 
    {
        System.out.println("Training Conducted: " + status);
        return status;
    }

    public String announceProgram(String programName) 
    {
        System.out.println("Program Announcement: " + programName);
        return programName;
    }

    public int totalMembers(int members) 
    {
        System.out.println("Total Members: " + members);
        return members;
    }

    public String organizeEvent(String eventName)
    {
        System.out.println("Event Organized: " + eventName);
        return eventName;
    }

    public boolean maintainCleanliness(boolean cleanStatus) 
    {
        System.out.println("Cleanliness Maintained: " + cleanStatus);
        return cleanStatus;
    }
}