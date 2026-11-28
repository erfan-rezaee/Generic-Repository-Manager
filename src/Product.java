public class Product implements Identifiable<Integer> {

    private final int id;
    private String name;
    private double price;

    public Product(int id, String name, double price){


        if (!Double.isFinite(price) || price <= 0){
            throw new IllegalArgumentException("Invalid price");
        }
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Invalid name");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
