import java.util.Scanner;

public class invoice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // -------------------- BILL TO --------------------
        System.out.println("Enter Bill To Name:");
        String billName = sc.nextLine();

        System.out.println("Enter Bill To Address Line 1:");
        String billAddr1 = sc.nextLine();

        System.out.println("Enter Bill To Address Line 2:");
        String billAddr2 = sc.nextLine();

        System.out.println("Enter Bill To GST:");
        String billGST = sc.nextLine();

        System.out.println("Enter Bill To Phone:");
        String billPhone = sc.nextLine();

        System.out.println("Enter Bill To Email:");
        String billEmail = sc.nextLine();

        // -------------------- SHIP TO --------------------
        System.out.println("\nEnter Ship To Name:");
        String shipName = sc.nextLine();

        System.out.println("Enter Ship To Address Line 1:");
        String shipAddr1 = sc.nextLine();

        System.out.println("Enter Ship To Address Line 2:");
        String shipAddr2 = sc.nextLine();

        System.out.println("Enter Ship To GST:");
        String shipGST = sc.nextLine();

        System.out.println("Enter Ship To Phone:");
        String shipPhone = sc.nextLine();

        System.out.println("Enter Ship To Email:");
        String shipEmail = sc.nextLine();

        // -------------------- PRODUCT 1 --------------------
        System.out.println("\nEnter Product 1 Code:");
        int code1 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 1 Name:");
        String name1 = sc.nextLine();

        System.out.println("Enter Product 1 HSN:");
        int hsn1 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty1 = sc.nextInt();

        System.out.println("Enter unit1:");
        sc.nextLine();
        String unit1 = sc.nextLine();

        System.out.println("Enter Rate:");
        double rate1 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax1 = sc.nextDouble();

        double amount1 = qty1 * rate1;
        double total1 = amount1 + (amount1 * tax1 / 100);

        // -------------------- PRODUCT 2 --------------------
        System.out.println("\nEnter Product 2 Code:");
        int code2 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 2 Name:");
        String name2 = sc.nextLine();

        System.out.println("Enter Product 2 HSN:");
        int hsn2 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty2 = sc.nextInt();

        System.out.println("Enter unit2:");
        sc.nextLine();
        String unit2 = sc.nextLine();

        System.out.println("Enter Rate:");
        double rate2 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax2 = sc.nextDouble();

        double amount2 = qty2 * rate2;
        double total2 = amount2 + (amount2 * tax2 / 100);

        // -------------------- PRODUCT 3 --------------------
        System.out.println("\nEnter Product 3 Code:");
        int code3 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 3 Name:");
        String name3 = sc.nextLine();

        System.out.println("Enter Product 3 HSN:");
        int hsn3 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty3 = sc.nextInt();

        System.out.println("Enter unit3:");
        sc.nextLine();
        String    unit3 = sc.nextLine();

        System.out.println("Enter Rate:");
        double rate3 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax3 = sc.nextDouble();

        double amount3 = qty3 * rate3;
        double total3 = amount3 + (amount3 * tax3 / 100);

        // -------------------- PRODUCT 4 --------------------
        System.out.println("\nEnter Product 4 Code:");
        int code4 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 4 Name:");
        String name4 = sc.nextLine();

        System.out.println("Enter Product 4 HSN:");
        int hsn4 = sc.nextInt();


        System.out.println("Enter Quantity:");
        int qty4 = sc.nextInt();

        System.out.println("Enter unit4:");
        sc.nextLine();
        String unit4 = sc.nextLine();

        System.out.println("Enter Rate:");
        double rate4 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax4 = sc.nextDouble();

        double amount4 = qty4 * rate4;
        double total4 = amount4 + (amount4 * tax4 / 100);

        // -------------------- PRODUCT 5 --------------------
        System.out.println("\nEnter Product 5 Code:");
        int code5 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 5 Name:");
        String name5 = sc.nextLine();

        System.out.println("Enter Product 5 HSN:");
        int hsn5 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty5 = sc.nextInt();

        System.out.println("Enter unit 5:");
        sc.nextLine();
        String unit5 =sc.nextLine();

        System.out.println("Enter Rate:");
        double rate5 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax5 = sc.nextDouble();

        double amount5 = qty5 * rate5;
        double total5 = amount5 + (amount5 * tax5 / 100);

        // -------------------- PRODUCT 6 --------------------
        System.out.println("\nEnter Product 6 Code:");
        int code6 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 6 Name:");
        String name6 = sc.nextLine();

        System.out.println("Enter Product 6 HSN:");
        int hsn6 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty6 = sc.nextInt();

        System.out.println("Enter unit 6:");
        sc.nextLine();
        String unit6 = sc.nextLine();

        System.out.println("Enter Rate:");
        double rate6 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax6 = sc.nextDouble();

        double amount6 = qty6 * rate6;
        double total6 = amount6 + (amount6 * tax6 / 100);

        // -------------------- PRODUCT 7 --------------------
        System.out.println("\nEnter Product 7 Code:");
        int code7 = sc.nextInt(); sc.nextLine();

        System.out.println("Enter Product 7 Name:");
        String name7 = sc.nextLine();

        System.out.println("Enter Product 7 HSN:");
        int hsn7 = sc.nextInt();

        System.out.println("Enter Quantity:");
        int qty7 = sc.nextInt();

        System.out.println("Enter unit 7:");
        sc.nextLine();
        String unit7 =sc.nextLine();

        System.out.println("Enter Rate:");
        double rate7 = sc.nextDouble();

        System.out.println("Enter Tax %:");
        double tax7 = sc.nextDouble();

        double amount7 = qty7 * rate7;
        double total7 = amount7 + (amount7 * tax7 / 100);

        // -------------------- TOTALS --------------------
        double subtotal = total1 + total2 + total3 + total4 + total5 + total6 + total7;

        double discountPercent = 0.6368;
        double discount = subtotal * (discountPercent / 100);

        double grand = subtotal - discount;

        // -------------------- PRINT OUTPUT --------------------
        System.out.println("---------------------------------------------------------------------------------------");

        System.out.printf("%-45s %-40s\n", "Bill To:", "Ship To:");

        System.out.println("---------------------------------------------------------------------------------------");
        System.out.printf("%-45s %-40s\n", billName, shipName);
        System.out.printf("%-45s %-40s\n", billAddr1, shipAddr1);
        System.out.printf("%-45s %-40s\n", billAddr2, shipAddr2);
        System.out.printf("%-45s %-40s\n", "GSTIN: " + billGST, "GSTIN: " + shipGST);
        System.out.printf("%-45s %-40s\n", "Contact: " + billPhone, "Phone: " + shipPhone);
        System.out.printf("%-45s %-40s\n", "Email: " + billEmail, "Email: " + shipEmail);

        System.out.println("\n-------------------------------------------------------------------------------------");

        // Header
        System.out.printf("%-5s %-15s %-15s %-8s %-10s %-10s %-10s %-10s %-10s\n",
                "S.No", "Product Code", "Product Name", "HSN code", "Quantity","Units", "Rate", "Tax %", "Amount");

        System.out.println("-------------------------------------------------------------------------------------------------");

        // Products
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                1, code1, name1, hsn1, qty1, unit1, rate1, tax1, total1);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                2, code2, name2, hsn2, qty2, unit2, rate2, tax2, total2);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                3, code3, name3, hsn3, qty3, unit3, rate3, tax3, total3);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                4, code4, name4, hsn4, qty4, unit4, rate4, tax4, total4);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                5, code5, name5, hsn5, qty5, unit5, rate5, tax5, total5);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                6, code6, name6, hsn6, qty6, unit6, rate6, tax6, total6);
        System.out.printf("%-5d %-15d %-15s %-8d %-10d %-10s %-10.2f %-10.2f %-10.2f\n",
                7, code7, name7, hsn7, qty7, unit7, rate7, tax7, total7);

        System.out.println("-------------------------------------------------------------------------------------------------");

        // aligned totals
        System.out.printf("%70s : %10.2f\n", "Subtotal", subtotal);
        System.out.printf("%70s : %10.2f\n", "Discount (0.6368%)", discount);
        System.out.printf("%70s : %10.2f\n", "GRAND TOTAL", grand);

        System.out.println("-------------------------------------------------------------------------------------------------");
    }
}