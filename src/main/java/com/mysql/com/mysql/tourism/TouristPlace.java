package com.mysql.com.mysql.tourism;

public class TouristPlace {
	  private Integer id;
	  private String placename;
	  private String famousSpot;
	  private String state;
	  public Integer getId() {
		  return id;
	  }
	  public void setId(Integer id) {
		  this.id = id;
	  }
	  public String getPlacename() {
		  return placename;
	  }
	  public void setPlacename(String placename) {
		  this.placename = placename;
	  }
	  public String getFamousSpot() {
		  return famousSpot;
	  }
	  public void setFamousSpot(String famousSpot) {
		  this.famousSpot = famousSpot;
	  }
	  public String getState() {
		  return state;
	  }
	  public void setState(String state) {
		  this.state = state;
	  }
	  public TouristPlace(Integer id, String placename, String famousSpot, String state) {
		super();
		this.id = id;
		this.placename = placename;
		this.famousSpot = famousSpot;
		this.state = state;
	  }
	  public TouristPlace() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  
}
