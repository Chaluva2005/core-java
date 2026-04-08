class OnlineShopping
{
    // properties
    String websiteName;
    String headquarters;
    int numberOfProducts;
    int numberOfSellers;
    String ceoName;
    double totalRevenue;
    String platformType;
    boolean hasCOD;
    boolean hasReturnPolicy;
    int establishedYear;
    static String country = "India";
    static String serviceType = "E-Commerce";
    
    // behaviour
    public String orderProduct(String productName) 
    {
        System.out.println("Product Ordered: " + productName);
        return productName;
    }

    public int addToCart(int items) 
    {
        System.out.println("Items Added to Cart: " + items);
        return items;
    }

    public String assignDelivery(String deliveryPerson)
    {
        System.out.println("Delivery Assigned: " + deliveryPerson);
        return deliveryPerson;
    }

    public double makePayment(double amount) 
    {
        System.out.println("Payment Done: " + amount);
        return amount;
    }

    public boolean openWebsite(boolean isOpen)
    {
        System.out.println("Website Active: " + isOpen);
        return isOpen;
    }

    public boolean trackOrder(boolean status) 
    {
        System.out.println("Order Tracking: " + status);
        return status;
    }

    public String announceSale(String saleName) 
    {
        System.out.println("Sale Announcement: " + saleName);
        return saleName;
    }

    public int totalOrders(int orders) 
    {
        System.out.println("Total Orders: " + orders);
        return orders;
    }

    public String organizeCampaign(String campaignName)
    {
        System.out.println("Campaign Organized: " + campaignName);
        return campaignName;
    }

    public boolean maintainService(boolean serviceStatus) 
    {
        System.out.println("Service Maintained: " + serviceStatus);
        return serviceStatus;
    }
}