class BakeryRunner
{
	public static void main(String[] args)
	{
		BakerySystem bakery = new BakerySystem();

		String product = "Cake";
		int quantity = 2;

		// Step 1
		double cost = bakery.getCostByProduct(product);

		// Step 2
		double total = bakery.calculateAmount(cost, quantity);

		// Step 3
		double finalPrice = bakery.applyDiscountOffer(total);

		// Output
		System.out.println("Product: " + product);
		System.out.println("Quantity: " + quantity);
		System.out.println("Cost: " + cost);
		System.out.println("Total Amount: " + total);
		System.out.println("Final Amount after Discount: " + finalPrice);
	}
}