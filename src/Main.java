import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){

        System.out.println("========== Generic Repository Manager ==========\n");
        System.out.println("--- Product Repository ---\n");

        Repository<Product, Integer> productRepository =
                new InMemoryRepository<>();

        productRepository.save(new Product(101, "Laptop", 5000));
        productRepository.save(new Product(102, "Mouse", 500));
        productRepository.save(new Product(103, "Keyboard", 1500));

        System.out.println("\nFind Product By ID 101:");
        System.out.println(productRepository.findById(101).getName());

        System.out.println("\nTotal Products: "
                + productRepository.findAll().size());

        System.out.println("\nDelete Product 102:");
        productRepository.deleteById(102);

        System.out.println("\nTotal Products After Delete: " +
                productRepository.findAll().size());

        System.out.println("\n--- User Repository ---\n");

        Repository<User, Long> userRepository =
                new InMemoryRepository<>();

        userRepository.save(new User(1L,"Ali", "ali@example.com"));
        userRepository.save(new User(2L, "Sara", "Sara@example.com"));

        System.out.println("\nTotal Users: " +
                userRepository.findAll().size());

        System.out.println("\n--- Generic Methods ---\n");

        List<Integer> numbers = List.of(10, 20, 30);
        List<Double> prices = List.of(10.5, 20.5, 30.5);

        List<Number> nums = new ArrayList<>();

        System.out.println("Integer Sum: " +
                GenericUtils.calculateSum(numbers));

        System.out.println("\nDouble Sum: " +
                GenericUtils.calculateSum(prices));

        GenericUtils.copyElements(numbers, nums);

        System.out.println("\nCopied Elements:");
        System.out.println(nums);

        System.out.println("\n===============================================");
    }
}
