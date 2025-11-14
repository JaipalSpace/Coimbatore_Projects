package com.practice;

import java.util.Scanner;
public class Dine {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		System.out.println("Enter the partner details");
		
		String details = sc.nextLine();
		
		
	}
}

class ServicePartner {
	
	protected String partnerId;
	protected String partnerName;
	protected String contactNumber;
	protected double orderAmount;
	
	
	public ServicePartner(String partnerId, String partnerName, String contactNumber, double orderAmount) {
		super();
		this.partnerId = partnerId;
		this.partnerName = partnerName;
		this.contactNumber = contactNumber;
		this.orderAmount = orderAmount;
	}
	
	public String getPartnerId() {
		return partnerId;
	}
	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}
	public String getPartnerName() {
		return partnerName;
	}
	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public double getOrderAmount() {
		return orderAmount;
	}
	public void setOrderAmount(double orderAmount) {
		this.orderAmount = orderAmount;
	}
	
	
}

class RestaurantPartner extends ServicePartner {
	
	private double discountPercentage;
	private double taxPercentage;
	
	public RestaurantPartner(String partnerId, String partnerName, String contactNumber, double orderAmount,double discountPercentage, double taxPercentage) {
		super(partnerId, partnerName, contactNumber, orderAmount);
		this.discountPercentage = discountPercentage;
		this.taxPercentage = taxPercentage;
	}
	public double getDiscountPercentage() {
		return discountPercentage;
	}
	public void setDiscountPercentage(double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}
	public double getTaxPercentage() {
		return taxPercentage;
	}
	public void setTaxPercentage(double taxPercentage) {
		this.taxPercentage = taxPercentage;
	}
	
	public double calculateOrderCost() {
		if(orderAmount>500) {
			double amount=orderAmount-(discountPercentage/100)*orderAmount+(taxPercentage/100)*orderAmount;
			return amount;
		} else {
			double amount=orderAmount+(taxPercentage/100)*orderAmount;
			return amount;
		}
		
	}
	
}

class DeliveryPartner extends ServicePartner {
	
	private double distanceInKm;
	private double deliveryRatePerKm;
	
	public DeliveryPartner(String partnerId, String partnerName, String contactNumber, double orderAmount,double discountPercentage, double taxPercentage) {
		super(partnerId, partnerName, contactNumber, orderAmount);
		this.distanceInKm = distanceInKm;
		this.deliveryRatePerKm = deliveryRatePerKm;
	}

	public double getDistanceInKm() {
		return distanceInKm;
	}

	public void setDistanceInKm(double distanceInKm) {
		this.distanceInKm = distanceInKm;
	}

	public double getDeliveryRatePerKm() {
		return deliveryRatePerKm;
	}

	public void setDeliveryRatePerKm(double deliveryRatePerKm) {
		this.deliveryRatePerKm = deliveryRatePerKm;
	}
	
	public double calculateDeliveryCharge() {
		if(orderAmount>20000) {
			return 0;
		} else {
			double amount = distanceInKm*deliveryRatePerKm;
			
			if(distanceInKm>10) {
				return amount + 50;
			} else {
				return amount;
			}
		}
	}
	
}


