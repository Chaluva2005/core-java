class BankManagement
{
    // properties
    String bankName;
    String branch;
    int numberOfAccounts;
    int numberOfEmployees;
    String managerName;
    double totalDeposits;
    String bankType;
    boolean hasATM;
    boolean hasOnlineBanking;
    int establishedYear;
    static String country = "India";
    static String serviceType = "Banking";
    
    // behaviour
    public String createAccount(String customerName) 
    {
        System.out.println("Account Created For: " + customerName);
        return customerName;
    }

    public int depositAmount(int amount) 
    {
        System.out.println("Amount Deposited: " + amount);
        return amount;
    }

    public String assignEmployee(String employeeName)
    {
        System.out.println("Assigned Employee: " + employeeName);
        return employeeName;
    }

    public double withdrawAmount(double amount) 
    {
        System.out.println("Amount Withdrawn: " + amount);
        return amount;
    }

    public boolean openBank(boolean isOpen)
    {
        System.out.println("Bank Open: " + isOpen);
        return isOpen;
    }

    public boolean verifyAccount(boolean status) 
    {
        System.out.println("Account Verified: " + status);
        return status;
    }

    public String announceScheme(String schemeName) 
    {
        System.out.println("Scheme Announcement: " + schemeName);
        return schemeName;
    }

    public int totalCustomers(int customers) 
    {
        System.out.println("Total Customers: " + customers);
        return customers;
    }

    public String organizeCamp(String campName)
    {
        System.out.println("Camp Organized: " + campName);
        return campName;
    }

    public boolean maintainSecurity(boolean securityStatus) 
    {
        System.out.println("Security Maintained: " + securityStatus);
        return securityStatus;
    }
}