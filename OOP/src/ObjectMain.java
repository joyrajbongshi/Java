class Product {

    String name;
    float price;

    public Product (String name, float price) {
        this.name = name;
        this.price = price;
    }

    // Setter method (optional)
    public void setName (String name) {
        this.name = name;
    }

    public void setPrice (float price) {
        this.price = price;
    }

    //Getter method
    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    void display() {
        System.out.println("Name : " + name + ", Price : " + price);
    }
}

public class ObjectMain {

    public static void main(String[] args) {

        Product p1 = new Product("Toyota", 1000.045f);
        p1.display();
    }

}
