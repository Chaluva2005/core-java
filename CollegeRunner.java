class CollegeRunner
{
	public static void main(String[] args)
	{
		CollegeFeeSystem college = new CollegeFeeSystem();

		String course = "BE";
		int duration = 4;

		// Step 1
		double fee = college.getFeeByCourse(course);

		// Step 2
		double total = college.calculateTotalFee(fee, duration);

		// Step 3
		double finalAmount = college.applyScholarship(total);

		// Output
		System.out.println("Course: " + course);
		System.out.println("Duration (years): " + duration);
		System.out.println("Fee per year: " + fee);
		System.out.println("Total Fee: " + total);
		System.out.println("Final Fee after Scholarship: " + finalAmount);
	}
}