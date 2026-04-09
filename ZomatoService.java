class ZomatoService
{
	public double findCostByItem(String itemName)
	{
		System.out.println("invoking findCostByItem: " + itemName);
		double cost = 0.0;

		if("Egg Rice".equals(itemName))
		{
			cost = 65;
		}
		else if("Fried Rice".equals(itemName))
		{
			cost = 90.99;
		}
		else if("Aloo Paratha".equals(itemName))
		{
			cost = 80.21;
		}
		else if("Biriyani".equals(itemName))
		{
			cost = 120;
		}
		else if("Boti Gojju".equals(itemName))
		{
			cost = 100;
		}
		else
		{
			cost = 0.0;
		}

		System.out.println("end of findCostByItem");
		return cost;
	}

	public double calculateTotal(double cost, int count)
	{
		System.out.println("invoking calculateTotal");

		double finalAmount = cost * count;

		System.out.println("end of calculateTotal");
		return finalAmount;
	}

	public double applyDiscount(double finalAmount)
	{
		System.out.println("invoking applyDiscount");

		double discountedAmount = finalAmount - (finalAmount * 0.10); 

		System.out.println("end of applyDiscount");
		return discountedAmount;
	}
}