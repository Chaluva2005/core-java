class FoodDeliveryRunner
{
	public static void main(String[] args)
	{
		FoodDeliveryApp app = new FoodDeliveryApp();

		String dish = "Veg Meals";
		int qty = 3;

		// Step 1
		double amount = app.getAmountByDish(dish);

		// Step 2
		double total = app.calculateBill(amount, qty);

		// Step 3
		double finalAmount = app.giveDiscount(total);

		// Output
		System.out.println("Dish Name: " + dish);
		System.out.println("Quantity: " + qty);
		System.out.println("Price: " + amount);
		System.out.println("Total Bill: " + total);
		System.out.println("Final Bill after Discount: " + finalAmount);
	}
}