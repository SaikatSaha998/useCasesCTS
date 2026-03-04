package Ecommerce;

public class Product {
	private int proId;
	private String prodName;
	private double price;
	public Product(int proId, String prodName, double price) {
		this.proId = proId;
		this.prodName = prodName;
		this.price = price;
	}
	
	public int getProductId() {
		return proId;
	}
	public String getProductName() {
		return prodName;
	}
	public double getPrice() {
		return price;
	}
	@Override
	public String toString() {
		return prodName + "----" + price;
	}
	
}

