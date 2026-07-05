package com.mysql.com.mysql.tourism;

public class RTO_DOW {
  private Integer id;
  private String vehicleName;
  private String vehicleNumber;
  private String vehicleType;
  public RTO_DOW() {
	super();
	// TODO Auto-generated constructor stub
}
  public RTO_DOW(Integer id, String vehicleName, String vehicleNumber, String vehicleType) {
	super();
	this.id = id;
	this.vehicleName = vehicleName;
	this.vehicleNumber = vehicleNumber;
	this.vehicleType = vehicleType;
}
  public Integer getId() {
	return id;
  }
  public void setId(Integer id) {
	this.id = id;
  }
  public String getVehicleName() {
	return vehicleName;
  }
  public void setVehicleName(String vehicleName) {
	this.vehicleName = vehicleName;
  }
  public String getVehicleNumber() {
	return vehicleNumber;
  }
  public void setVehicleNumber(String vehicleNumber) {
	this.vehicleNumber = vehicleNumber;
  }
  public String getVehicleType() {
	return vehicleType;
  }
  public void setVehicleType(String vehicleType) {
	this.vehicleType = vehicleType;
  }
}
