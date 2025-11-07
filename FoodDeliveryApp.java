package SenarioBasedProblems;
	abstract class FoodOrder {
	    protected double itemPrice;
	    protected double deliveryCharge;

	    public FoodOrder(double itemPrice) {
	        this.itemPrice = itemPrice;
	    }
	    public abstract double calculateTotal();

	    public void generateBill() {
	        System.out.println("--- Generating Bill ---");
	        System.out.println("Item Price: $" + itemPrice);
	        System.out.println("Total Bill: $" + calculateTotal());
	        System.out.println("-----------------------");
	    }
	}

	class RestaurantOrder extends FoodOrder {
	    private double serviceTax;

	    public RestaurantOrder(double itemPrice, double deliveryCharge, double serviceTax) {
	        super(itemPrice);
	        this.deliveryCharge = deliveryCharge;
	        this.serviceTax = serviceTax;
	    }

	    
	    @Override
	    public double calculateTotal() {
	        return itemPrice + deliveryCharge + serviceTax;
	    }
	}

	class CloudKitchenOrder extends FoodOrder {

	    public CloudKitchenOrder(double itemPrice, double deliveryCharge) {
	        super(itemPrice);
	        this.deliveryCharge = deliveryCharge;
	    }

	    @Override
	    public double calculateTotal() {
	        return itemPrice + deliveryCharge;
	    }
	}

	public class FoodDeliveryApp {
	    public static void main(String[] args) {
	        System.out.println("Processing a Restaurant Order:");
	        FoodOrder restaurantOrder = new RestaurantOrder(500, 50, 25);
	        restaurantOrder.generateBill();

	        System.out.println("\nProcessing a Cloud Kitchen Order:");
	        FoodOrder cloudKitchenOrder = new CloudKitchenOrder(300, 40);
	        cloudKitchenOrder.generateBill();
	    }
	}
