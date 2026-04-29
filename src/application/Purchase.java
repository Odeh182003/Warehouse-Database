package application;

public class Purchase {
	 private  Maneger maneger;
     private  int id;
     private  double totalPrice;
     private  int managerId;
     private  int purchaseId;
     private int quantity;
     public Purchase(int quantity,Maneger maneger, int id, double totalPrice,int managerId,int purchaseId) {
        this.quantity=quantity;
    	 this.maneger = maneger;
         this.id = id;
         this.totalPrice = totalPrice;
         this.managerId = managerId;
         this.purchaseId = purchaseId;
     }

     public Purchase(int quantity,int id, double totalPrice, int managerId, int purchaseId) {
		super();
		this.quantity=quantity;
		this.id = id;
		this.totalPrice = totalPrice;
		this.managerId = managerId;
		this.purchaseId = purchaseId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Maneger getManeger() {
         return maneger;
     }

     public int getId() {
         return id;
     }
     public int getManagerId() {
         return managerId;
     }
     public void setManagerId(int managerId) {
    	 this.managerId=managerId;
     }
     public double getTotalPrice() {
         return totalPrice;
     }
     public int getPurchaseId() {
         return purchaseId;
     }
     public void setPurchaseId(int purchaseId) {
    	 this.purchaseId = purchaseId;
     }
	@Override
	public String toString() {
		return "Purchase [maneger=" + maneger + ", id=" + id + ", totalPrice=" + totalPrice + "]";
	}
 

}
