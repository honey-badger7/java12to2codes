package comparator;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		Product p1=new Product(123, "Laptop", 80000.0, 4.5f);
		Product p2=new Product(6789, "HeadPhone", 8000.0, 4.9f);
		Product p3=new Product(987, "Mouse", 800.0, 4.1f);
		Product p4=new Product(3456, "Mechanical Keyboard", 5000.0, 4.6f);
		
		Product[] products= {p1,p2,p3,p4};
		
		int choice=2;
		//price(low to high)
		if(choice==1) {
			Arrays.sort(products, new ProductPriceLowToHighComparator());
		}else if(choice==2) {
			Arrays.sort(products, new ProductPriceHighToLowComparator());
		}
		
		for(Product p:products) {
			System.out.println(p);
		}
	}

}
