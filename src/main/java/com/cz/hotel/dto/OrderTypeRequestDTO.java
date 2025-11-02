package com.cz.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class OrderTypeRequestDTO {

    @NotBlank(message = "Order Type name is required")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    private String name;

    @Size(max = 200, message = "Description cannot exceed 200 characters")
    private String description;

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

	@Override
	public String toString() {
		return "OrderTypeRequestDTO [name=" + name + ", description=" + description + "]";
	}

	public OrderTypeRequestDTO(
			@NotBlank(message = "Order Type name is required") @Size(max = 50, message = "Name cannot exceed 50 characters") String name,
			@Size(max = 200, message = "Description cannot exceed 200 characters") String description) {
		super();
		this.name = name;
		this.description = description;
	}

    
}

