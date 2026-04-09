class JuiceRunner
{
	public static void main(String[] args)
	{
		JuiceCenter center = new JuiceCenter();

		String juice = "Mango Juice";
		int quantity = 2;

		// Step 1
		double price = center.findPriceByJuice(juice);

		// Step 2
		double total = center.calculateTotalAmount(price, quantity);

		// Step 3
		double finalBill = center.giveSpecialDiscount(total);

		// Output
		System.out.println("Juice: " + juice);
		System.out.println("Quantity: " + quantity);
		System.out.println("Price: " + price);
		System.out.println("Total Amount: " + total);
		System.out.println("Final Bill after Discount: " + finalBill);
	}
}