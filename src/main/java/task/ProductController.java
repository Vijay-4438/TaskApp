package task;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/products")
public class ProductController {
	 @Autowired
	    private ProductService productService;
	 @PostMapping
	    public ResponseEntity<?> addProduct(@RequestBody Product product) {
	        try {
	            Product saved = productService.addProduct(product);
	            return ResponseEntity.ok(saved);
	        } catch (RuntimeException e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        }
	    }
	    @GetMapping
	    public List<Product> getAllProducts() {
	        return productService.getAll();
	    }
	    @GetMapping("/search")
	    public List<Product> searchByName(@RequestParam("name") String name) {
	        return productService.search(name);
	    }
	    @GetMapping("/category/{category}")
	    public List<Product> filterByCategory(@PathVariable String category) {
	        return productService.filterByCategory(category);
	    }
	    @GetMapping("/sort/price")
	    public List<Product> sortByPrice() {
	        return productService.sortByPrice();
	    }
	    @GetMapping("/inventory/value")
	    public double getInventoryValue() {
	        return productService.getInventoryValue();
	    }

}
