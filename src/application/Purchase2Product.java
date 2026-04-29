package application;

public class Purchase2Product {
	 private int quantity;
	    private String dateOfPurchase;
	    private int productId;
	    private int purchaseId;

	    public Purchase2Product(int quantity, String dateOfPurchase, int productId, int purchaseId) {
	        this.quantity = quantity;
	        this.dateOfPurchase = dateOfPurchase;
	        this.productId = productId;
	        this.purchaseId = purchaseId;
	    }

	    public int getQuantity() {
	        return quantity;
	    }

	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    public String getDateOfPurchase() {
	        return dateOfPurchase;
	    }

	    public void setDateOfPurchase(String dateOfPurchase) {
	        this.dateOfPurchase = dateOfPurchase;
	    }

	    public int getProductId() {
	        return productId;
	    }

	    public void setProductId(int productId) {
	        this.productId = productId;
	    }

	    public int getPurchaseId() {
	        return purchaseId;
	    }

	    public void setPurchaseId(int purchaseId) {
	        this.purchaseId = purchaseId;
	    }

	    @Override
	    public String toString() {
	        return "Product2Purchase{" +
	                "quantity=" + quantity +
	                ", dateOfPurchase='" + dateOfPurchase + '\'' +
	                ", productId=" + productId +
	                ", purchaseId=" + purchaseId +
	                '}';
	    }
}
