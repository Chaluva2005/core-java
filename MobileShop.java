class MobileShop
{
    // properties
    String shopName;
    String location;
    int numberOfMobiles;
    int numberOfStaff;
    String ownerName;
    double totalRevenue;
    String shopType;
    boolean hasAccessories;
    boolean hasRepairService;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Electronics";
    
    // behaviour
    public String sellMobile(String mobileName) 
    {
        System.out.println("Mobile Sold: " + mobileName);
        return mobileName;
    }

    public int addMobiles(int mobiles) 
    {
        System.out.println("Mobiles Added: " + mobiles);
        return mobiles;
    }

    public String assignStaff(String staffName)
    {
        System.out.println("Assigned Staff: " + staffName);
        return staffName;
    }

    public double collectPayment(double amount) 
    {
        System.out.println("Payment Collected: " + amount);
        return amount;
    }

    public boolean openShop(boolean isOpen)
    {
        System.out.println("Shop Open: " + isOpen);
        return isOpen;
    }

    public boolean repairMobile(boolean status) 
    {
        System.out.println("Repair Service Done: " + status);
        return status;
    }

    public String announceOffer(String offerName) 
    {
        System.out.println("Offer Announcement: " + offerName);
        return offerName;
    }

    public int totalMobiles(int mobiles) 
    {
        System.out.println("Total Mobiles: " + mobiles);
        return mobiles;
    }

    public String organizeSale(String saleName)
    {
        System.out.println("Sale Organized: " + saleName);
        return saleName;
    }

    public boolean maintainCleanliness(boolean cleanStatus) 
    {
        System.out.println("Cleanliness Maintained: " + cleanStatus);
        return cleanStatus;
    }
}