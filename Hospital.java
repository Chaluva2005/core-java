class Hospital
{
	// properties
	String hospitalName;
	String city;
	int numberOfPatients;
	int numberOfDoctors;
	String chiefDoctor;
	double treatmentCost;
	String hospitalType;
	boolean hasEmergencyWard;
	boolean hasICU;
	int establishedYear;
	static String country = "India";
	static String serviceType = "Healthcare";
	
	// behaviour
    public String provideTreatment(String treatmentName) 
	{
        System.out.println("Providing Treatment: " + treatmentName);
		return treatmentName;
    }

    public int admitPatient(int newPatients) 
	{
        System.out.println("Admitting Patients: " + newPatients);
        return newPatients;
    }

    public String assignDoctor(String doctorName)
	{
        System.out.println("Assigned Doctor: " + doctorName);
        return doctorName;
    }

    public double collectBill(double billAmount) 
	{
        System.out.println("Collected Bill: " + billAmount);
        return billAmount;
    }

    public boolean openEmergency(boolean isOpen)
	{
        System.out.println("Emergency Open: " + isOpen);
        return isOpen;
    }

    public boolean conductCheckup(boolean checkupStatus) 
	{
        System.out.println("Checkup Done: " + checkupStatus);
        return checkupStatus;
    }

    public String announceService(String serviceName) 
	{
        System.out.println("Service Announcement: " + serviceName);
        return serviceName;
    }

    public int totalPatients(int patients) 
	{
        System.out.println("Total Patients: " + patients);
        return patients;
    }

    public String organizeCamp(String campName)
	{
        System.out.println("Camp Organized: " + campName);
        return campName;
    }

    public boolean maintainCleanliness(boolean cleanStatus) 
	{
        System.out.println("Cleanliness Maintained: " + cleanStatus);
        return cleanStatus;
    }
}