//package com.kodewala.exception1;
//
//public class Driver1 {
//
//	public static void main(String[] args) {
//
//		Account account = new Account();
//		String accNo=null;
//		account.doActivateAcc(accNo);
//		
//	}
//	 }
//	
//	class Account
//	{
//		private boolean isValid;
//		void doActivateAcc(String accNo) 
//		{
//			System.out.println("Account.doActivateAcc() START");
//			validateAccDetails(accNo);
//			System.out.println("Account.doActivateAcc()  END");
//		}
//		public boolean validateAccDetails(String accNo) 
//		{
//			System.out.println("Account.validateAccDetails() starts");
//			try {
//			boolean isValid = accNo.startsWith("SBI");
//			}catch (Exception e)
//			{
//				System.out.println("this gives null pointer exception");
//				e.printStackTrace();
//			}
//			System.out.println("Account.validateAccDetails() END");
//			return isValid;
//		}
//	}
//

package com.kodewala.exception1;

public class Driver1 {

	public static void main(String[] args) {

		Account account = new Account();

		String accNo = null;

		String[] address = { "Dhanbad" };

		account.doActivateAcc(accNo, address);

		System.out.println("Driver1.main() END");
	}
}


class Account {

	void doActivateAcc(String accNo, String address[]) {

		System.out.println("Account.doActivateAcc() START");

		validateAccDetails(accNo, address);

		System.out.println("Account.doActivateAcc() END");
	}


	public boolean validateAccDetails(String accNo, String address[]) {

		System.out.println("Account.validateAccDetails() START");

		System.out.println("Validating account details...");
		System.out.println("Checking account status...");

		int accountType = 1;
		String bankName = "State Bank of India";
		boolean isActive = true;

		System.out.println("Account Type: " + accountType);
		System.out.println("Bank Name: " + bankName);
		System.out.println("Account Active: " + isActive);

		boolean isValid = false;

		try {

			// 1. ArrayIndexOutOfBoundsException
			String homeAddress = address[1];

			System.out.println("Home Address: " + homeAddress);


			// 2. NullPointerException
			isValid = accNo.startsWith("SBI");


			// 3. ArithmeticException
			int amount = 100 / 0;


			// 4. NumberFormatException
			int accNoInt = Integer.parseInt(accNo);

		}

		catch (NullPointerException e) {

			System.out.println("Value is null");
			e.printStackTrace();

		}

		catch (ArrayIndexOutOfBoundsException e) {

			System.out.println(
					"You are trying to get a value from invalid index");

			e.printStackTrace();

		}

		catch (ArithmeticException e) {

			System.out.println(
					"ArithmeticException: Number cannot be divided by zero");

			e.printStackTrace();

		}

		catch (NumberFormatException e) {

			System.out.println(
					"Account number is not in valid number format");

			e.printStackTrace();

		}

		System.out.println("Account.validateAccDetails() END");

		return isValid;
	}
}

