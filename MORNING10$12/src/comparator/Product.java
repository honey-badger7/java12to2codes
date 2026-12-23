package comparator;

import java.util.Objects;

public class Product {
	private long pid;
	private String name;
	private double price;
	private float rating;
	
	public Product(long pid, String name, double price, float rating) {
		super();
		this.pid = pid;
		this.name = name;
		this.price = price;
		this.rating = rating;
	}

	public long getPid() {
		return pid;
	}

	public void setPid(long pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name, pid, price, rating);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(name, other.name) && pid == other.pid
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
				&& Float.floatToIntBits(rating) == Float.floatToIntBits(other.rating);
	}

	@Override
	public String toString() {
		return "Product [pid=" + pid + ", name=" + name + ", price=" + price + ", rating=" + rating + "]";
	}


}
