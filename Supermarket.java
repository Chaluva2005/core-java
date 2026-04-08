class Supermarket
{
    // properties
    String marketName;
    String location;
    int numberOfProducts;
    int numberOfStaff;
    String managerName;
    double dailySales;
    String marketType;
    boolean hasBillingSystem;
    boolean hasParking;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Retail";
    
    // behaviour
    public String sellProduct(String productName) 
    {
        System.out.println("Product Sold: " + productName);
        return productName;
    }

    public int addProducts(int products) 
    {
        System.out.println("Products Added: " + products);
        return products;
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

    public boolean openMarket(boolean isOpen)
    {
        System.out.println("Market Open: " + isOpen);
        return isOpen;
    }

    public boolean checkInventory(boolean status) 
    {
        System.out.println("Inventory Checked: " + status);
        return status;
    }

    public String announceOffer(String offerName) 
    {
        System.out.println("Offer Announcement: " + offerName);
        return offerName;
    }

    public int totalProducts(int products) 
    {
        System.out.println("Total Products: " + products);
        return products;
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