package task;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Product {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 @NotBlank(message = "partNumber is required")
	  @Column(unique = true)
	  private String partNumber;
	  @NotBlank(message = "partName is required")
	 private String partName;
	@NotBlank(message = "category is required")
	 private String category;
	   @Min(value = 0, message = "price cannot be negative")
	  private double price;
	   @Min(value = 0, message = "stock cannot be negative")
	  private int stock;
	   @PrePersist
	    @PreUpdate
	    public void normalizeName() {
	        if (this.partName != null) {
	            this.partName = this.partName.toLowerCase();
	        }
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getPartNumber() {
			return partNumber;
		}

		public void setPartNumber(String partNumber) {
			this.partNumber = partNumber;
		}

		public String getPartName() {
			return partName;
		}

		public void setPartName(String partName) {
			this.partName = partName;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public double getPrice() {
			return price;
		}

		public void setPrice(double price) {
			this.price = price;
		}

		public int getStock() {
			return stock;
		}

		public void setStock(int stock) {
			this.stock = stock;
		}
	    

}
