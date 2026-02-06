package com.digital.app.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table
public class Cart_items {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @ManyToOne // Changed from @OneToOne (usually many items belong to one customer)
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne // Changed from @OneToMany
    @JoinColumn(name = "product_id")
    Product product;
     @Column
    int quantity;
public Cart_items() {
	// TODO Auto-generated constructor stub
}
    public Cart_items(User user, Product product, int quantity) {
        this.user = user;
        this.product = product;
        this.quantity = quantity;
    }
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
