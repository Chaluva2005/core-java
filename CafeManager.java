class CafeManager
{
	public double checkPriceByItem(String product)
	{
		System.out.println("invoking checkPriceByItem: " + product);
		double priceValue = 0.0;

		if("Coffee".equals(product))
		{
			priceValue = 25;
		}
		else if("Tea".equals(product))
		{
			priceValue = 15;
		}
		else if("Sandwich".equals(product))
		{
			priceValue = 70.50;
		}
		else if("Burger".equals(product))
		{
			priceValue = 90;
		}
		else if("Pizza".equals(product))
		{
			priceValue = 150;
		}
		else
		{
			priceValue = 0.0;
		}

		System.out.println("end of checkPriceByItem");
		return priceValue;
	}

	public double computeTotal(double priceValue, int units)
	{
		System.out.println("invoking computeTotal");

		double totalValue = priceValue * units;

		System.out.println("end of computeTotal");
		return totalValue;
	}

	public double applyOffer(double totalValue)
	{
		System.out.println("invoking applyOffer");

		double finalValue = totalValue - (totalValue * 0.20); // 20% discount

		System.out.println("end of applyOffer");
		return finalValue;
	}
}