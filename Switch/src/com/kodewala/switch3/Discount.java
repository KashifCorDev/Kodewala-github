
package com.kodewala.switch3;

public class Discount {

    public static void main(String[] args) {

        String customerType = args[0];
        int amount = Integer.parseInt(args[1]);

        Discount discount = new Discount();

        double dis = discount.calculateDiscount(customerType, amount);

        System.out.println("Amount : " + amount);
        System.out.println("Customer Type : " + customerType);
        System.out.println("Discount : " + dis);
        System.out.println("Amount After Discount : " + (amount - dis));
    }

    public double calculateDiscount(String customerType, int amount) {

        double discount = 0;

        if (amount >= 1000) {

            switch (customerType) {

                case "Gold":
                    discount = amount * 0.20;
                    break;

                case "Silver":
                    discount = amount * 0.10;
                    break;

                case "regular":
                    discount = amount * 0.05;
                    break;

                default:
                    System.out.println("Enter valid customer type");
                    return 0;
            }
        }

        if (discount > 2500) {
            discount = 2500;
        }

        return discount;
    }
}
