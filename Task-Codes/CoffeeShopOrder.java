import java.util.*;

public class CoffeeShopOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] Items = new int[0][0];  
        double[] Total = new double[0];
        int[] OrderItemCount = new int[0];
        double taxRate = 0.10;
        int Count = 0;

        while (true) {
            System.out.println("\n+-------------------------------+");
            System.out.println("|  COFFEE SHOP ORDER TRACKER   |");
            System.out.println("+-------------------------------+");
            System.out.println("1. New Order");
            System.out.println("2. Daily Report");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                if(Count < 50) {
                    System.out.print("\nNumber of items: ");
                    int numItems = sc.nextInt();
                    
                    if(Count == 0) {
                        Items = new int[50][3];
                        Total = new double[50];
                        OrderItemCount = new int[50];
                        
                        for(int x=0; x<50; x++) {
                            Total[x] = 0.0;
                            OrderItemCount[x] = 0;
                            for(int y=0; y<3; y++) {
                                Items[x][y] = 0;
                            }
                        }
                    }
                    
                    OrderItemCount[Count] = numItems;
                    
                    double subTotal = 0;
                    for(int i=0; i<numItems; i++) {
                        System.out.println("\nItem " + (i+1));
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        
                        double price = 0;
                        if(id == 101) price = 2.50;
                        else if(id == 102) price = 3.50;
                        else if(id == 103) price = 3.50;
                        else if(id == 104) price = 4.00;
                        else if(id == 105) price = 3.00;
                        else {
                            System.out.println("Invalid ID! Try again.");
                            i--;
                            continue;
                        }
                        
                        if(qty <= 0) {
                            System.out.println("Invalid Quantity! Try again.");
                            i--;
                            continue;
                        }
                        
                        Items[Count][0] = id;
                        Items[Count][1] = qty;
                        Items[Count][2] = (int)(price * 100);
                        subTotal += price * qty;
                    }
                    
                    double tax = subTotal * taxRate;
                    double total = subTotal + tax;
                    Total[Count] = total;
                    
                    System.out.println("\n--- ORDER #" + (Count+1) + " ---");
                    System.out.println("Subtotal: Rs." + subTotal);
                    System.out.println("Tax: Rs." + tax);
                    System.out.println("Total: Rs." + total);
                    
                    Count++;
                } else {
                    System.out.println("Order limit full!");
                }
            }
            else if(choice == 2) {
                if(Count == 0) {
                    System.out.println("No orders today!");
                } else {
                    double sum = 0;
                    int items = 0;
                    for(int i=0; i<Count; i++) {
                        sum += Total[i];
                        items += OrderItemCount[i];
                    }
                    System.out.println("\n--- DAILY REPORT ---");
                    System.out.println("Total Orders: " + Count);
                    System.out.println("Total Items: " + items);
                    System.out.println("Total Revenue: Rs." + sum);
                    System.out.println("Average per Order: Rs." + (sum/Count));
                }
            }
            else if(choice == 3) {
                System.out.println("Bye! Thank you...");
                break;
            }
            else {
                System.out.println("Invalid Choice!");
            }
        }
    }
}