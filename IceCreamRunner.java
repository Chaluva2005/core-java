class IceCreamRunner
{
	public static void main(String[] args)
	{
		IceCreamShop shop = new IceCreamShop();

		String flavor = "Chocolate";
		int qty = 3;

		// Step 1
		double rate = shop.getRateByFlavor(flavor);

		// Step 2
		double total = shop.computeBill(rate, qty);

		// Step 3
		double finalAmount = shop.applySeasonDiscount(total);

		// Output
		System.out.println("Flavor: " + flavor);
		System.out.println("Quantity: " + qty);
		System.out.println("Rate: " + rate);
		System.out.println("Total: " + total);
		System.out.println("Final Amount after Discount: " + finalAmount);
	}
}