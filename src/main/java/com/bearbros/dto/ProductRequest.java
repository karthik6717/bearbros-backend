package com.bearbros.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductRequest {
	@NotBlank(message = "Product name is required")
	private String name;

	private String description;

	@NotNull(message = "Price is required")
	@Positive(message = "Price must be positive")
	private BigDecimal price;

	private String imageFrontUrl;
	private String imageBackUrl;
	private String imageSideUrl;

	@NotBlank(message = "Category is required")
	private String category;

	@NotNull(message = "Stock is required")
	@PositiveOrZero(message = "Stock must be zero or positive")
	private Integer stock;

    private java.util.List<String> sizes;
    private java.util.List<String> colors;
}