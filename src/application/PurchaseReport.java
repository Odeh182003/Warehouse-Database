package application;

public class PurchaseReport {
	// private  int id;
     private  double totalPrice;
     private  int managerId;
     private  int purchaseId;
     private String dateOfPurchase;
     private int quantity;
     private int productid;
	public PurchaseReport( int purchaseId,int managerId,double totalPrice , String dateOfPurchase,int quantity,int productid) {
		super();
		this.purchaseId = purchaseId;
		this.totalPrice = totalPrice;
		this.managerId = managerId;
		this.dateOfPurchase = dateOfPurchase;
		this.quantity=quantity;
		this.productid=productid;
	}
	
	public int getProductid() {
		return productid;
	}

	public void setProductid(int productid) {
		this.productid = productid;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public int getManagerId() {
		return managerId;
	}
	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}
	public int getPurchaseId() {
		return purchaseId;
	}
	public void setPurchaseId(int purchaseId) {
		this.purchaseId = purchaseId;
	}
	public String getDateOfPurchase() {
		return dateOfPurchase;
	}
	public void setDateOfPurchase(String dateOfPurchase) {
		this.dateOfPurchase = dateOfPurchase;
	}
     
}
