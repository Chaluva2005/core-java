class HotelService
{
	public double fetchPriceByItem(String item)
	{
		System.out.println("invoking fetchPriceByItem: " + item);
		double itemPrice = 0.0;

		if("Chapati".equals(item))
		{
			itemPrice = 20;
		}
		else if("Curd Rice".equals(item))
		{
			itemPrice = 40;
		}
		else if("Tomato Soup".equals(item))
		{
			itemPrice = 60.75;
		}
		else if("Chicken Curry".equals(item))
		{
			itemPrice = 150;
		}
		else if("Fish Fry".equals(item))
		{
			itemPrice = 180;
		}
		else
		{
			itemPrice = 0.0;
		}

		System.out.println("end of fetchPriceByItem");
		return itemPrice;
	}

	public double generateBill(double itemPrice, int quantity)
	{
		System.out.println("invoking generateBill");

		double totalCost = itemPrice * quantity;

		System.out.println("end of generateBill");
		return totalCost;
	}

	public double calculateFinalAmount(double totalCost)
	{
		System.out.println("invoking calculateFinalAmount");

		double finalCost = totalCost - (totalCost * 0.05); // 5% discount

		System.out.println("end of calculateFinalAmount");
		return finalCost;
	}
}