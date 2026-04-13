package com.example.spring;



public class Car {

    private int carId;
    private String carName;
    private String brand;
    private Engine engineObj;

    public Car() {
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Engine getEngineObj() {
        return engineObj;
    }

    public void setEngineObj(Engine engineObj) {
        this.engineObj = engineObj;
    }

    @Override
    public String toString() {
        return "Car [carId=" + carId + ", carName=" + carName + ", brand=" + brand + ", engineObj=" + engineObj + "]";
    }
}
