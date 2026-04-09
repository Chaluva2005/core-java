class SuperMarkett
{
	public double getPriceByProduct(String productName)
	{
		System.out.println("invoking getPriceByProduct: " + productName);
		double productPrice = 0.0;

		if("Rice".equals(productName))
		{
			productPrice = 60;
		}
		else if("Wheat".equals(productName))
		{
			productPrice = 50;
		}
		else if("Oil".equals(productName))
		{
			productPrice = 120.75;
		}
		else if("Sugar".equals(productName))
		{
			productPrice = 45;
		}
		else if("Milk".equals(productName))
		{
			productPrice = 30;
		}
		else
		{
			productPrice = 0.0;
		}

		System.out.println("end of getPriceByProduct");
		return productPrice;
	}

	public double calculateTotalBill(double productPrice, int quantity)
	{
		System.out.println("invoking calculateTotalBill");

		double totalBill = productPrice * quantity;

		System.out.println("end of calculateTotalBill");
		return totalBill;
	}

	public double applyFestivalDiscount(double totalBill)
	{
		System.out.println("invoking applyFestivalDiscount");

		double finalBill = totalBill - (totalBill * 0.10); // 10% discount

		System.out.println("end of applyFestivalDiscount");
		return finalBill;
	}
}