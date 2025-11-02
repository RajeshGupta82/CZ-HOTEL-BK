package com.cz.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MenuItemRequestDTO {

    @NotBlank(message = "Menu item name is required")
    private String name;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than zero")
    private Double price;

    @NotNull(message = "Order Type ID is required")
    private Long orderTypeId;

    private boolean available = true;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Long getOrderTypeId() {
		return orderTypeId;
	}

	public void setOrderTypeId(Long orderTypeId) {
		this.orderTypeId = orderTypeId;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public MenuItemRequestDTO(@NotBlank(message = "Menu item name is required") String name,
			@NotNull(message = "Price is required") @Positive(message = "Price must be greater than zero") Double price,
			@NotNull(message = "Order Type ID is required") Long orderTypeId, boolean available) {
		super();
		this.name = name;
		this.price = price;
		this.orderTypeId = orderTypeId;
		this.available = available;
	}

	public MenuItemRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    
    
}
