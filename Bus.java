class Bus
{
    // properties
    String busName;
    String route;
    int numberOfSeats;
    int numberOfDrivers;
    String driverName;
    double ticketPrice;
    String busType;
    boolean hasAC;
    boolean hasSleeper;
    int manufacturingYear;
    static String country = "India";
    static String serviceType = "Transport";
    
    // behaviour
    public String startJourney(String startPoint) 
    {
        System.out.println("Journey Started From: " + startPoint);
        return startPoint;
    }

    public int bookSeats(int seats) 
    {
        System.out.println("Seats Booked: " + seats);
        return seats;
    }

    public String assignDriver(String driver)
    {
        System.out.println("Driver Assigned: " + driver);
        return driver;
    }

    public double collectFare(double amount) 
    {
        System.out.println("Fare Collected: " + amount);
        return amount;
    }

    public boolean openDoor(boolean isOpen)
    {
        System.out.println("Door Open: " + isOpen);
        return isOpen;
    }

    public boolean checkEngine(boolean status) 
    {
        System.out.println("Engine Checked: " + status);
        return status;
    }

    public String announceStop(String stopName) 
    {
        System.out.println("Stop Announcement: " + stopName);
        return stopName;
    }

    public int totalPassengers(int passengers) 
    {
        System.out.println("Total Passengers: " + passengers);
        return passengers;
    }

    public String organizeTrip(String tripName)
    {
        System.out.println("Trip Organized: " + tripName);
        return tripName;
    }

    public boolean maintainCleanliness(boolean cleanStatus) 
    {
        System.out.println("Cleanliness Maintained: " + cleanStatus);
        return cleanStatus;
    }
}