package application;

public class product2sales {
	 private int quantity;
	    private String dateOfPurchase;
	    private int productId;
	    private int saleId;
	    
		public product2sales(int quantity, String dateOfPurchase, int productId, int saleId) {
			super();
			this.quantity = quantity;
			this.dateOfPurchase = dateOfPurchase;
			this.productId = productId;
			this.saleId = saleId;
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
		public int getSaleId() {
			return saleId;
		}
		public void setSaleId(int saleId) {
			this.saleId = saleId;
		}
	    
}
