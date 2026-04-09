class CollegeFeeSystem
{
	public double getFeeByCourse(String courseName)
	{
		System.out.println("invoking getFeeByCourse: " + courseName);
		double courseFee = 0.0;

		if("BCA".equals(courseName))
		{
			courseFee = 25000;
		}
		else if("BBA".equals(courseName))
		{
			courseFee = 30000;
		}
		else if("BCom".equals(courseName))
		{
			courseFee = 20000.50;
		}
		else if("BE".equals(courseName))
		{
			courseFee = 50000;
		}
		else if("MBA".equals(courseName))
		{
			courseFee = 60000;
		}
		else
		{
			courseFee = 0.0;
		}

		System.out.println("end of getFeeByCourse");
		return courseFee;
	}

	public double calculateTotalFee(double courseFee, int years)
	{
		System.out.println("invoking calculateTotalFee");

		double totalFee = courseFee * years;

		System.out.println("end of calculateTotalFee");
		return totalFee;
	}

	public double applyScholarship(double totalFee)
	{
		System.out.println("invoking applyScholarship");

		double finalFee = totalFee - (totalFee * 0.20); // 20% scholarship

		System.out.println("end of applyScholarship");
		return finalFee;
	}
}