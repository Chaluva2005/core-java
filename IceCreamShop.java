class IceCreamShop
{
	public double getRateByFlavor(String flavor)
	{
		System.out.println("invoking getRateByFlavor: " + flavor);
		double rate = 0.0;

		if("Vanilla".equals(flavor))
		{
			rate = 50;
		}
		else if("Chocolate".equals(flavor))
		{
			rate = 70;
		}
		else if("Strawberry".equals(flavor))
		{
			rate = 65.25;
		}
		else if("Butterscotch".equals(flavor))
		{
			rate = 80;
		}
		else if("Mango".equals(flavor))
		{
			rate = 75;
		}
		else
		{
			rate = 0.0;
		}

		System.out.println("end of getRateByFlavor");
		return rate;
	}

	public double computeBill(double rate, int quantity)
	{
		System.out.println("invoking computeBill");

		double total = rate * quantity;

		System.out.println("end of computeBill");
		return total;
	}

	public double applySeasonDiscount(double total)
	{
		System.out.println("invoking applySeasonDiscount");

		double finalBill = total - (total * 0.08); // 8% discount

		System.out.println("end of applySeasonDiscount");
		return finalBill;
	}
}