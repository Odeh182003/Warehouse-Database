package application;

public class Sales {
	private int manegerId;
private Maneger maneger;
private int id;
private double totalRevenue;
private int quantity;

public Sales(int quantity,int manegerId, Maneger maneger, int id, double totalRevenue) {//
	super();
	this.quantity=quantity;
	this.manegerId = manegerId;
	this.maneger = maneger;
	this.id = id;
	this.totalRevenue = totalRevenue;
}

public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public int getManegerId() {
	return manegerId;
}
public void setManegerId(int manegerId) {
	this.manegerId = manegerId;
}
public Maneger getManeger() {
	return maneger;
}
public void setManeger(Maneger maneger) {
	this.maneger = maneger;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public double getTotalRevenue() {
	return totalRevenue;
}
public void setTotalRevenue(double totalRevenue) {
	this.totalRevenue = totalRevenue;
}

}
