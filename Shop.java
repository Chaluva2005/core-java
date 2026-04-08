class Shop
{
    // properties
    String shopName;
    String location;
    int numberOfItems;
    int numberOfWorkers;
    String ownerName;
    double totalSales;
    String shopType;
    boolean hasOnlineService;
    boolean hasHomeDelivery;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Retail";
    
    // behaviour
    public String sellItem(String itemName) 
    {
        System.out.println("Item Sold: " + itemName);
        return itemName;
    }

    public int addStock(int items) 
    {
        System.out.println("Stock Added: " + items);
        return items;
    }

    public String assignWorker(String workerName)
    {
        System.out.println("Assigned Worker: " + workerName);
        return workerName;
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

    public boolean checkStock(boolean status) 
    {
        System.out.println("Stock Checked: " + status);
        return status;
    }

    public String announceOffer(String offerName) 
    {
        System.out.println("Offer Announcement: " + offerName);
        return offerName;
    }

    public int totalItems(int items) 
    {
        System.out.println("Total Items: " + items);
        return items;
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