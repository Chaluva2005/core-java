class MobileStoreRunner
{
	public static void main(String[] args)
	{
		MobileStore store = new MobileStore();

		String mobile = "Samsung";
		int quantity = 1;

		// Step 1
		double price = store.getPriceByMobile(mobile);

		// Step 2
		double total = store.calculateTotalCost(price, quantity);

		// Step 3
		double finalAmount = store.applyStoreDiscount(total);

		// Output
		System.out.println("Mobile: " + mobile);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price: " + price);
		System.out.println("Total Cost: " + total);
		System.out.println("Final Cost after Discount: " + finalAmount);
	}
}