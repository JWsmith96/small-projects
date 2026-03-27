import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class ProductManager {

    public static void main(String[] args) {

        ArrayList<Product> list = new ArrayList<Product>();
        Iterator<Product> iter = list.iterator();
        System.out.println("Input 1 to create a new product");
        System.out.println("Input 2 to display the list of products sorted in ascending order based on their names");
        System.out.println("Input 3 to display the list of products sorted in descending order based on their prices");
        System.out.println("Input 4 to display the list of products sorted in ascending order based on their quantities");
        System.out.println("Input 5 to display the product with the highest price");
        System.out.println("Input 6 to clone the entire collection of products and display the contents of the cloned list");
        System.out.println("Input 0 to exit");

        Scanner Input = new Scanner(System.in);
        int input = Input.nextInt();

        if(input == 0)
            return;

        do{
            switch(input)
            {
                case 1:

                    System.out.println("Enter a name for your product");
                    String name = Input.next();
                    System.out.println("Enter the Price for your product");
                    double price = Input.nextDouble();
                    System.out.println("Enter the quantity of your product");
                    int quantity = Input.nextInt();

                    Product prod = new Product(name, price, quantity);

                    list.add(prod);

                break;
                case 2:

                    list.sort(null);

                    iter = list.iterator();

                    while(iter.hasNext()){
                        System.out.println(iter.next());
                    }

                break;
                case 3:
                    list.sort(new ProductPrices());

                    iter = list.iterator();

                    while(iter.hasNext()){
                        System.out.println(iter.next());
                    }

                break;
                case 4:
                    list.sort(new ProductQuantities());

                    iter = list.iterator();

                    while(iter.hasNext()){
                        System.out.println(iter.next());
                    }

                break;
                case 5:
                    list.sort(new ProductPrices());

                    iter = list.iterator();

                    System.out.println(iter.next());

                break;
                case 6:

                    ArrayList<Product> clonedList = (ArrayList<Product>) list.clone();

                    iter = clonedList.iterator();

                    while(iter.hasNext()){
                        System.out.println(iter.next());
                    }

                break;
            }

        System.out.println("Input 1 to create a new product");
        System.out.println("Input 2 to display the list of products sorted in ascending order based on their names");
        System.out.println("Input 3 to display the list of products sorted in descending order based on their prices");
        System.out.println("Input 4 to display the list of products sorted in ascending order based on their quantities");
        System.out.println("Input 5 to display the product with the highest price");
        System.out.println("Input 6 to clone the entire collection of products and display the contents of the cloned list");
        System.out.println("Input 0 to exit");

        input = Input.nextInt();

        }while(input != 0);
    }
}
