import java.util.*;

public class InMemoryRepository<T extends Identifiable<ID>, ID> implements Repository<T, ID> {

    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public void save(T entity) {

        if (entity == null){
            throw new IllegalArgumentException("Invalid Entity");
        }

        ID id = entity.getId();

        if (storage.containsKey(id)){
            throw new IllegalArgumentException("This entity already exists");
        }

        storage.put(id, entity);

        if (entity instanceof Product product) {
            System.out.println("Product Saved: " + product.getName());
        } else if (entity instanceof User user) {
            System.out.println("User Saved: " + user.getUsername());
        }
    }

    @Override
    public T findById(ID id) {

        T entity = storage.get(id);

        if (entity == null) {
            throw new NoSuchElementException("Entity not found");
        }
        return entity;
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public boolean deleteById(ID id) {
        if (!storage.containsKey(id)){
            System.out.println("Entity not found");
            return false;
        }
        storage.remove(id);
        System.out.println("Product deleted successfully");
        return true;
    }
}
