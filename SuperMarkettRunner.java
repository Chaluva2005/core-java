class SuperMarkettRunner
{
	public static void main(String[] args)
	{
		SuperMarket market = new SuperMarket();

		String product = "Oil";
		int quantity = 3;

		// Step 1
		double price = market.getPriceByProduct(product);

		// Step 2
		double total = market.calculateTotalBill(price, quantity);

		// Step 3
		double finalAmount = market.applyFestivalDiscount(total);

		// Output
		System.out.println("Product: " + product);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price: " + price);
		System.out.println("Total Bill: " + total);
		System.out.println("Final Bill after Discount: " + finalAmount);
	}
}