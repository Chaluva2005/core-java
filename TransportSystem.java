class  	
{
    // properties
    String systemName;
    String city;
    int numberOfVehicles;
    int numberOfDrivers;
    String supervisorName;
    double fareAmount;
    String transportType;
    boolean hasOnlineBooking;
    boolean hasGPS;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Transport";
    
    // behaviour
    public String startService(String routeName) 
    {
        System.out.println("Service Started On Route: " + routeName);
        return routeName;
    }

    public int bookTickets(int tickets) 
    {
        System.out.println("Tickets Booked: " + tickets);
        return tickets;
    }

    public String assignDriver(String driverName)
    {
        System.out.println("Assigned Driver: " + driverName);
        return driverName;
    }

    public double collectFare(double amount) 
    {
        System.out.println("Fare Collected: " + amount);
        return amount;
    }

    public boolean openService(boolean isOpen)
    {
        System.out.println("Service Active: " + isOpen);
        return isOpen;
    }

    public boolean checkVehicles(boolean status) 
    {
        System.out.println("Vehicles Checked: " + status);
        return status;
    }

    public String announceRoute(String routeName) 
    {
        System.out.println("Route Announcement: " + routeName);
        return routeName;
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

    public boolean maintainSafety(boolean safetyStatus) 
    {
        System.out.println("Safety Maintained: " + safetyStatus);
        return safetyStatus;
    }
}