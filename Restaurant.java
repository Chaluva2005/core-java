class Restaurant
{
    // properties
    String restaurantName;
    String location;
    int numberOfTables;
    int numberOfStaff;
    String headChef;
    double averageCost;
    String restaurantType;
    boolean hasAC;
    boolean hasOnlineDelivery;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Food Service";
    
    // behaviour
    public String prepareFood(String foodName) 
    {
        System.out.println("Preparing Food: " + foodName);
        return foodName;
    }

    public int serveCustomers(int customers) 
    {
        System.out.println("Customers Served: " + customers);
        return customers;
    }

    public String assignChef(String chefName)
    {
        System.out.println("Assigned Chef: " + chefName);
        return chefName;
    }

    public double collectBill(double amount) 
    {
        System.out.println("Bill Collected: " + amount);
        return amount;
    }

    public boolean openRestaurant(boolean isOpen)
    {
        System.out.println("Restaurant Open: " + isOpen);
        return isOpen;
    }

    public boolean cleanKitchen(boolean status) 
    {
        System.out.println("Kitchen Cleaned: " + status);
        return status;
    }

    public String announceOffer(String offerName) 
    {
        System.out.println("Offer Announcement: " + offerName);
        return offerName;
    }

    public int totalCustomers(int customers) 
    {
        System.out.println("Total Customers: " + customers);
        return customers;
    }

    public String organizeEvent(String eventName)
    {
        System.out.println("Event Organized: " + eventName);
        return eventName;
    }

    public boolean maintainHygiene(boolean hygieneStatus) 
    {
        System.out.println("Hygiene Maintained: " + hygieneStatus);
        return hygieneStatus;
    }
}