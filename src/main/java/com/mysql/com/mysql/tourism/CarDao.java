package com.mysql.com.mysql.tourism;

public class CarDao {

		private Integer carId;
		private String carName;
		private String price;
		public CarDao() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Integer getCarId() {
			return carId;
		}
		public void setCarId(Integer carId) {
			this.carId = carId;
		}
		public String getCarName() {
			return carName;
		}
		public void setCarName(String carName) {
			this.carName = carName;
		}
		public String getPrice() {
			return price;
		}
		public void setPrice(String price) {
			this.price = price;
		}
		public CarDao(Integer carId, String carName, String price) {
			super();
			this.carId = carId;
			this.carName = carName;
			this.price = price;
		}
		

	

}
