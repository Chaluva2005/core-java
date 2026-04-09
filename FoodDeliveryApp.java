class FoodDeliveryApp
{
	public double getAmountByDish(String dishName)
	{
		System.out.println("invoking getAmountByDish: " + dishName);
		double amount = 0.0;

		if("Masala Dosa".equals(dishName))
		{
			amount = 50;
		}
		else if("Idli".equals(dishName))
		{
			amount = 30;
		}
		else if("Puri".equals(dishName))
		{
			amount = 45.50;
		}
		else if("Veg Meals".equals(dishName))
		{
			amount = 100;
		}
		else if("Paneer Curry".equals(dishName))
		{
			amount = 120;
		}
		else
		{
			amount = 0.0;
		}

		System.out.println("end of getAmountByDish");
		return amount;
	}

	public double calculateBill(double amount, int qty)
	{
		System.out.println("invoking calculateBill");

		double totalBill = amount * qty;

		System.out.println("end of calculateBill");
		return totalBill;
	}

	public double giveDiscount(double totalBill)
	{
		System.out.println("invoking giveDiscount");

		double finalBill = totalBill - (totalBill * 0.15); // 15% discount

		System.out.println("end of giveDiscount");
		return finalBill;
	}
}