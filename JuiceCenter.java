class JuiceCenter
{
	public double findPriceByJuice(String juiceName)
	{
		System.out.println("invoking findPriceByJuice: " + juiceName);
		double juicePrice = 0.0;

		if("Apple Juice".equals(juiceName))
		{
			juicePrice = 60;
		}
		else if("Orange Juice".equals(juiceName))
		{
			juicePrice = 50;
		}
		else if("Mango Juice".equals(juiceName))
		{
			juicePrice = 70.75;
		}
		else if("Grape Juice".equals(juiceName))
		{
			juicePrice = 65;
		}
		else if("Pineapple Juice".equals(juiceName))
		{
			juicePrice = 80;
		}
		else
		{
			juicePrice = 0.0;
		}

		System.out.println("end of findPriceByJuice");
		return juicePrice;
	}

	public double calculateTotalAmount(double juicePrice, int count)
	{
		System.out.println("invoking calculateTotalAmount");

		double totalAmount = juicePrice * count;

		System.out.println("end of calculateTotalAmount");
		return totalAmount;
	}

	public double giveSpecialDiscount(double totalAmount)
	{
		System.out.println("invoking giveSpecialDiscount");

		double finalAmount = totalAmount - (totalAmount * 0.07); // 7% discount

		System.out.println("end of giveSpecialDiscount");
		return finalAmount;
	}
}