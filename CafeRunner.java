class CafeRunner
{
	public static void main(String[] args)
	{
		CafeManager manager = new CafeManager();

		String item = "Pizza";
		int quantity = 1;

		// Step 1
		double price = manager.checkPriceByItem(item);

		// Step 2
		double total = manager.computeTotal(price, quantity);

		// Step 3
		double finalAmount = manager.applyOffer(total);

		// Output
		System.out.println("Item: " + item);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price: " + price);
		System.out.println("Total: " + total);
		System.out.println("Final Amount after Offer: " + finalAmount);
	}
}