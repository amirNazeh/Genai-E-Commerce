package net.genai.ecommerce.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {
	@Id
	@GeneratedValue
	private UUID productId;

	@Column(nullable = false)
	private String name;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(nullable = false)
	private double weight;

	private String dimensions;

	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "product_category", joinColumns = @JoinColumn(name = "product_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
	private Set<Category> categories = new HashSet<>();

	@ManyToMany(fetch = FetchType.EAGER, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	private Set<Tag> tags = new HashSet<>();

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn()
	private List<ProductColor> productColors;

	private double averageRating;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "product", fetch = FetchType.LAZY)
	@JsonManagedReference
	private List<Review> reviews = new ArrayList<>();
	@OneToMany
	@JoinColumn()
	private List<Shipping> shippings;
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn()
	private List<SelectedSize> selectedSizes;
	private String sizeType;

	public String getSizeType() {
		return sizeType;
	}

	public void setSizeType(String sizeType) {
		this.sizeType = sizeType;
	}

	public UUID getProductId() {
		return productId;
	}

	public void setProductId(UUID productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getDimensions() {
		return dimensions;
	}

	public void setDimensions(String dimensions) {
		this.dimensions = dimensions;
	}

	public Set<Category> getCategories() {
		return categories;
	}

	public void setCategories(Set<Category> categories) {
		this.categories = categories;
	}

	public Set<Tag> getTags() {
		return tags;
	}

	public void setTags(Set<Tag> tags) {
		this.tags = tags;
	}

	// public List<Review> getReviews() {
	// return reviews;
	// }

	// public void setReviews(List<Review> reviews) {
	// this.reviews = reviews;
	// }

	public List<Shipping> getShippings() {
		return shippings;
	}

	public void setShippings(List<Shipping> shippings) {
		this.shippings = shippings;
	}

	public double getAverageRating() {
		return averageRating;
	}

	public void setAverageRating(double averageRating) {
		this.averageRating = averageRating;
	}

	public List<ProductColor> getProductColors() {
		return productColors;
	}

	public void setProductColors(List<ProductColor> productColors) {
		this.productColors = productColors;
	}

	public List<SelectedSize> getSelectedSizes() {
		return selectedSizes;
	}

	public void setSelectedSizes(List<SelectedSize> selectedSizes) {
		this.selectedSizes = selectedSizes;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", name=" + name + ", description=" + description + ", weight="
				+ weight + ", dimensions=" + dimensions + ", categories=" + categories + ", tags=" + tags
				+ ", productColors=" + productColors + ", averageRating=" + averageRating + ", reviews=" + reviews
				+ ", shippings=" + shippings + ", selectedSizes=" + selectedSizes + ", sizeType=" + sizeType + "]";
	}

}
