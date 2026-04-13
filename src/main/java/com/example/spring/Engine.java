package com.example.spring;



public class Engine {

    private int engineId;
    private String engineType;
    private int horsepower;

    public Engine() {
    }

    public int getEngineId() {
        return engineId;
    }

    public void setEngineId(int engineId) {
        this.engineId = engineId;
    }

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }

    @Override
    public String toString() {
        return "Engine [engineId=" + engineId + ", engineType=" + engineType + ", horsepower=" + horsepower + "]";
    }
}
