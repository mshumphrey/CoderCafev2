import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CoderCafev2v2 {
    // check if order matches one of valid strings for given drink type
    public static boolean checkOrder(String[] validStrings, String order){
        int validStringsLength = validStrings.length;
        for(int i = 0; i < validStringsLength; i++){
            if(order.equalsIgnoreCase(validStrings[i])){
                return true;
            }
        }
        return false;
    }

    static void printRecLine(int quantity, double subtotal, String itemName){
        if(quantity != 0){
            System.out.printf("*\t%d x %-20s$ %.02f\t\t*\n", quantity, itemName, subtotal);
        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
        String formattedDateTime = now.format(formatter);

        // set variables
        int icedMatchaQuantity = 0;
        int icedLatteQuantity = 0;
        int cappuccinoQuantity = 0;
        int hotChocolateQuantity = 0;
        int chaiQuantity = 0;
        int cinnamonCroissantQuantity = 0;

        double icedMatchaPrice = 4.50;
        double icedLattePrice = 5.30;
        double cappuccinoPrice = 3.75;
        double hotChocolatePrice = 4.80;
        double chaiPrice = 4.20;
        double cinnamonCroissantPrice = 3.89;

        // valid order strings
        String[] matchaStrings = {"iced matcha", "matcha", "that green drink"};
        String[] latteStrings = {"iced latte", "latte", "iced coffee", "oat milk latte", "whole milk latte"};
        String[] cappuccinoStrings = {"cappuccino", "hot coffee"};
        String[] hotChocolateStrings = {"hot chocolate", "cocoa", "hot cocoa"};
        String[] chaiStrings = {"chai latte", "iced chai", "oat chai", "chai"};
        String[] cinnamonCroissantStrings = {"cinnamon croissant", "croissant", "baked good"};

        // print menu
        System.out.println("Hello & welcome to Emma's Coder Cafe :)");
        System.out.println("Right now on the menu we have: ");
        System.out.println("\t Iced Matcha: $4.50");
        System.out.println("\t Iced Latte $5.30");
        System.out.println("\t Cappuccino: $3.75");
        System.out.println("\t Hot Chocolate: $4.80");
        System.out.println("\t Chai Latte: $4.20");
        System.out.println("\t Cinnamon Croissant: 3.89");

        // take orders until user inputs 'nothing'
        String order;
        do{
            System.out.print("What can I get for you? Type 'nothing' if you are finished ordering: ");
            order = scanner.nextLine();
            if(order.equals("nothing")){
                System.out.println("Great, thanks! Here is your receipt: ");
            }
            if(checkOrder(matchaStrings, order)) {
                icedMatchaQuantity++;
            }
            else if(checkOrder(latteStrings, order)) {
                icedLatteQuantity++;
            }
            else if(checkOrder(cappuccinoStrings, order)) {
                cappuccinoQuantity++;
            }
            else if(checkOrder(hotChocolateStrings, order)) {
                hotChocolateQuantity++;
            }
            else if(checkOrder(chaiStrings, order)) {
                chaiQuantity++;
            }
            else if(checkOrder(cinnamonCroissantStrings, order)) {
                cinnamonCroissantQuantity++;
            }
            else {
                System.out.println("I'm so sorry, we don't have '" + order + "'. Please order something on the menu");
            }
        }while(!order.equals("nothing"));

        // calculate item subtotals
        double icedMatchaSubtotal = icedMatchaPrice * icedMatchaQuantity;
        double icedLatteSubtotal = icedLattePrice * icedLatteQuantity;
        double cappuccinoSubtotal = cappuccinoPrice * cappuccinoQuantity;
        double hotChocolateSubtotal = hotChocolatePrice * hotChocolateQuantity;
        double chaiSubtotal = chaiPrice * chaiQuantity;
        double cinnamonCroissantSubtotal = cinnamonCroissantPrice * cinnamonCroissantQuantity;

        // calculate fees
        double subtotal = icedLatteSubtotal + icedMatchaSubtotal + cappuccinoSubtotal + hotChocolateSubtotal + chaiSubtotal +cinnamonCroissantSubtotal;
        double salesTax = (int) ((subtotal * .08875) * 100) / 100.0;
        double serviceFee = 1.21;
        double coderCafeFee = (int) ((subtotal % (icedMatchaQuantity + icedLatteQuantity + cappuccinoQuantity + hotChocolateQuantity +cinnamonCroissantQuantity + chaiQuantity))
                * 100) / 100.0;
        double total = subtotal + salesTax + serviceFee + coderCafeFee;

        // print receipt
        System.out.println("*****************************************");
        System.out.println("*\t\t\t  Welcome to \t\t\t\t*");
        System.out.println("*\t\t  Emma's Coder Cafe! \t\t\t*");
        System.out.println("*\t\t  " + formattedDateTime + " \t\t\t*");
        System.out.println("*\t\t\t\t\t\t\t\t\t\t*");
        System.out.println("*\t\t\t\t\t\t\t\t\t\t*");
        printRecLine(icedMatchaQuantity, icedMatchaSubtotal, "Iced Matcha");
        printRecLine(icedLatteQuantity, icedLatteSubtotal, "Iced Latte");
        printRecLine(cappuccinoQuantity, cappuccinoSubtotal, "Cappuccino");
        printRecLine(hotChocolateQuantity, hotChocolateSubtotal, "Hot Chocolate");
        printRecLine(chaiQuantity, chaiSubtotal, "Chai Latte");
        printRecLine(cinnamonCroissantQuantity, cinnamonCroissantSubtotal, "Cinnamon Croissant");
        System.out.println("*\t\t\t\t\t\t\t\t\t\t*");
        System.out.printf("*\tSubtotal: \t\t \t \t$ %.2f\t \t*", subtotal);
        System.out.println();
        System.out.printf("*\tSales Tax: \t\t \t \t$ %.2f\t \t*", salesTax);
        System.out.println();
        System.out.printf("*\tService Fee: \t\t \t$ %.2f\t \t*", serviceFee);
        System.out.println();
        System.out.printf("*\tCoder Cafe Fee: \t\t$ %.2f\t \t*", coderCafeFee);
        System.out.println();
        System.out.println("*\t\t\t\t\t\t\t\t\t\t*");
        System.out.printf("*\tTotal: \t\t \t\t\t$ %.2f\t \t*", total);
        System.out.println();
        System.out.println("*\t\tThank you, come again!\t\t\t*");
        System.out.println("*****************************************");
    }
}
