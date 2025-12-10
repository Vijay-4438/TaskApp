package task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ProductService {
	 @Autowired
	    private ProductRepository repo;
	 public Product addProduct(Product p) {
	        if (repo.existsByPartNumber(p.getPartNumber())) {
	            throw new RuntimeException("Duplicate partNumber not allowed");
	        }
	        if (p.getPrice() < 0 || p.getStock() < 0) {
	            throw new RuntimeException("price and stock cannot be negative");
	        }

	        return repo.save(p);
	    }
	    public List<Product> getAll() {
	        return repo.findAll();
	    }
	    public List<Product> search(String name) {
	        return repo.findByPartNameContainingIgnoreCase(name);
	    }
	    public List<Product> filterByCategory(String category) {
	        return repo.findByCategoryIgnoreCase(category);
	    }
	    public List<Product> sortByPrice() {
	        return repo.findAll()
	                   .stream()
	                   .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
	                   .toList();
	    }
	    public double getInventoryValue() {
	        return repo.findAll()
	                   .stream()
	                   .mapToDouble(p -> p.getPrice() * p.getStock())
	                   .sum();
	    }

}
