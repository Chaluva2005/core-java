class BakerySystem
{
	public double getCostByProduct(String productName)
	{
		System.out.println("invoking getCostByProduct: " + productName);
		double productCost = 0.0;

		if("Cake".equals(productName))
		{
			productCost = 250;
		}
		else if("Pastry".equals(productName))
		{
			productCost = 80;
		}
		else if("Donut".equals(productName))
		{
			productCost = 60.50;
		}
		else if("Cookies".equals(productName))
		{
			productCost = 120;
		}
		else if("Brownie".equals(productName))
		{
			productCost = 150;
		}
		else
		{
			productCost = 0.0;
		}

		System.out.println("end of getCostByProduct");
		return productCost;
	}

	public double calculateAmount(double productCost, int qty)
	{
		System.out.println("invoking calculateAmount");

		double totalAmount = productCost * qty;

		System.out.println("end of calculateAmount");
		return totalAmount;
	}

	public double applyDiscountOffer(double totalAmount)
	{
		System.out.println("invoking applyDiscountOffer");

		double finalAmount = totalAmount - (totalAmount * 0.12); // 12% discount

		System.out.println("end of applyDiscountOffer");
		return finalAmount;
	}
}