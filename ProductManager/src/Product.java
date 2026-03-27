public class Product implements Comparable<Product>, Cloneable {

    private String name;
    private double price;
    private int quantity;

    Product(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price = price;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Product o) {
        if(this.name.compareTo(o.getName()) > 0){
            return 1;
        }
        else if(this.name.compareTo(o.getName()) < 0){
            return -1;
        }
        else
            return 0;
    }

    @Override
    public String toString(){
        return "Name = " + name + " Price = " + price + " Quantity = " + quantity;
    }

    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }

}
