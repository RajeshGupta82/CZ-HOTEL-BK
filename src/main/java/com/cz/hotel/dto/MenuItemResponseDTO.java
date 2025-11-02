package com.cz.hotel.dto;

public class MenuItemResponseDTO {

    private Long id;
    private String name;
    private Double price;
    private boolean available;

    private Long orderTypeId;      // helps populate dropdowns
    private String orderTypeName;  // frontend friendly
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public boolean isAvailable() {
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	public Long getOrderTypeId() {
		return orderTypeId;
	}
	public void setOrderTypeId(Long orderTypeId) {
		this.orderTypeId = orderTypeId;
	}
	public String getOrderTypeName() {
		return orderTypeName;
	}
	public void setOrderTypeName(String orderTypeName) {
		this.orderTypeName = orderTypeName;
	}
	public MenuItemResponseDTO(Long id, String name, Double price, boolean available, Long orderTypeId,
			String orderTypeName) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.available = available;
		this.orderTypeId = orderTypeId;
		this.orderTypeName = orderTypeName;
	}
	public MenuItemResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    
}

