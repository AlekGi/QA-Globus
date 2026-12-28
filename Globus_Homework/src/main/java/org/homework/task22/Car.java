package org.homework.task22;

public class Car extends Vehicle implements VehicleInterface {

    private String carBody;

    public Car(String name, int numberOfWheels, String carBody) {
        super(name, numberOfWheels);
        this.carBody = carBody;
    }


    public String getCarBody() {
        return carBody;
    }

    public void setCarBody(String carBody) {
        this.carBody = carBody;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        if (numberOfWheels >= 4) {
            super.setNumberOfWheels(numberOfWheels);
        }
    }

    public void print(){
        super.print();
        System.out.println("Тип кузова: " + carBody);
    }

    @Override
    public void drive() {
        System.out.println("Машина едет");
    }

    @Override
    public void stop() {
        System.out.println("Машина остановилась");
    }
}
