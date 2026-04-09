class HotelRunner
{
	public static void main(String[] args)
	{
		HotelService service = new HotelService();

		String itemName = "Chicken Curry";
		int qty = 2;

		// Step 1
		double price = service.fetchPriceByItem(itemName);

		// Step 2
		double total = service.generateBill(price, qty);

		// Step 3
		double finalAmount = service.calculateFinalAmount(total);

		// Output
		System.out.println("Item Name: " + itemName);
		System.out.println("Quantity: " + qty);
		System.out.println("Price: " + price);
		System.out.println("Total Cost: " + total);
		System.out.println("Final Cost after Discount: " + finalAmount);
	}
}