package net.genai.ecommerce.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "images")
public class Image extends BaseEntity {

	@Id
	@GeneratedValue
	private UUID imageId;

	@Column(nullable = false)
	private String fileName;

	@Column(nullable = false)
	private String imageUrl;

	public UUID getImageId() {
		return imageId;
	}

	public void setImageId(UUID imageId) {
		this.imageId = imageId;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

}
