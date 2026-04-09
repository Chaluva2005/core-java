class 

{
	public double getPriceByMobile(String mobileName)
	{
		System.out.println("invoking getPriceByMobile: " + mobileName);
		double mobilePrice = 0.0;

		if("Samsung".equals(mobileName))
		{
			mobilePrice = 15000;
		}
		else if("Realme".equals(mobileName))
		{
			mobilePrice = 12000;
		}
		else if("Redmi".equals(mobileName))
		{
			mobilePrice = 13000.50;
		}
		else if("Vivo".equals(mobileName))
		{
			mobilePrice = 14000;
		}
		else if("Oppo".equals(mobileName))
		{
			mobilePrice = 13500;
		}
		else
		{
			mobilePrice = 0.0;
		}

		System.out.println("end of getPriceByMobile");
		return mobilePrice;
	}

	public double calculateTotalCost(double mobilePrice, int quantity)
	{
		System.out.println("invoking calculateTotalCost");

		double totalCost = mobilePrice * quantity;

		System.out.println("end of calculateTotalCost");
		return totalCost;
	}

	public double applyStoreDiscount(double totalCost)
	{
		System.out.println("invoking applyStoreDiscount");

		double finalCost = totalCost - (totalCost * 0.15); // 15% discount

		System.out.println("end of applyStoreDiscount");
		return finalCost;
	}
}