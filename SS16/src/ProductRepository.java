import java.util.*;

public class ProductRepository implements IRepository<Product> {

    private List<Product> productList = new ArrayList<>();
    private Map<String, Product> productMap = new HashMap<>();

    @Override
    public boolean add(Product item) {
        if (item == null || item.getId() == null) {
            return false;
        }
        if (productMap.containsKey(item.getId())) {
            return false; // trùng id
        }

        productList.add(item);
        productMap.put(item.getId(), item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        if (id == null || !productMap.containsKey(id)) {
            return false;
        }

        Product p = productMap.remove(id);
        productList.remove(p);
        return true;
    }

    @Override
    public Product findById(String id) {
        if (id == null) return null;
        return productMap.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(productList);
    }

    public Map<String, Integer> statisticsByType() {
        Map<String, Integer> stats = new HashMap<>();

        for (Product p : productList) {
            if (p instanceof ElectronicProduct) {
                stats.put("Electronic",
                        stats.getOrDefault("Electronic", 0) + 1);
            } else if (p instanceof FoodProduct) {
                stats.put("Food",
                        stats.getOrDefault("Food", 0) + 1);
            }
        }
        return stats;
    }
}