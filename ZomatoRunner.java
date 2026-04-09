class ZomatoRunner
{
	public static void main(String[] args)
	{
		ZomatoService service = new ZomatoService();

		String foodItem = "Biriyani";
		int quantity = 2;

		double cost = service.findCostByItem(foodItem);

		double totalAmount = service.calculateTotal(cost, quantity);

	
		double finalAmount = service.applyDiscount(totalAmount);

		System.out.println("Food Item: " + foodItem);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price per item: " + cost);
		System.out.println("Total Amount: " + totalAmount);
		System.out.println("Final Amount after Discount: " + finalAmount);
	}
}