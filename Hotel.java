class Hotel
{
    // properties
    String hotelName;
    String location;
    int numberOfRooms;
    int numberOfStaff;
    String managerName;
    double roomPrice;
    String hotelType;
    boolean hasAC;
    boolean hasWifi;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Hospitality";
    
    // behaviour
    public String bookRoom(String roomType) 
    {
        System.out.println("Room Booked: " + roomType);
        return roomType;
    }

    public int checkInGuests(int guests) 
    {
        System.out.println("Guests Checked-In: " + guests);
        return guests;
    }

    public String assignRoom(String roomNumber)
    {
        System.out.println("Assigned Room: " + roomNumber);
        return roomNumber;
    }

    public double collectPayment(double amount) 
    {
        System.out.println("Payment Collected: " + amount);
        return amount;
    }

    public boolean openRestaurant(boolean isOpen)
    {
        System.out.println("Restaurant Open: " + isOpen);
        return isOpen;
    }

    public boolean cleanRooms(boolean status) 
    {
        System.out.println("Rooms Cleaned: " + status);
        return status;
    }

    public String announceOffer(String offerName) 
    {
        System.out.println("Offer Announcement: " + offerName);
        return offerName;
    }

    public int totalRooms(int rooms) 
    {
        System.out.println("Total Rooms: " + rooms);
        return rooms;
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