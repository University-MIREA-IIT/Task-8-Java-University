class Car extends Thread {
    private String name;
    private double maxSpeed;
    private double acceleration;
    private double fuel;
    private double maxFuel;
    private double fuelRefillTime;
    private double distanceCovered = 0;
    private double raceDistance;
    private boolean finished = false;

    public Car(String name, double maxSpeed, double acceleration, double fuel, double maxFuel, double fuelRefillTime, double raceDistance) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.fuel = fuel;
        this.maxFuel = maxFuel;
        this.fuelRefillTime = fuelRefillTime;
        this.raceDistance = raceDistance;
    }

    @Override
    public void run() {
        double currentSpeed = 0;
        double time = 0;

        while (distanceCovered < raceDistance) {
            if (fuel <= 0) {
                System.out.println(name + " заправляется...");
                try {
                    Thread.sleep((long) (fuelRefillTime * 1000));
                } catch (InterruptedException error) {
                    System.out.println(error.getMessage());
                }
                fuel = maxFuel;
                currentSpeed = 0;
                System.out.println(name + " заправлен!");
            }
            if (currentSpeed < maxSpeed) {
                currentSpeed += acceleration;
                if (currentSpeed > maxSpeed) {
                    currentSpeed = maxSpeed;
                }
            }

            fuel -= 1;

            distanceCovered += currentSpeed;
            time++;

            if (distanceCovered >= raceDistance) {
                finished = true;
                System.out.println(name + " достиг финиша!");
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException error) {
                System.out.println(error.getMessage());
            }
        }

        if (!finished) {
            System.out.println(name + " остановился из-за нехватки топлива.");
        }
    }
}

class RaceTimer extends Thread {
    private boolean raceFinished = false;

    public void setRaceFinished(boolean raceFinished) {
        this.raceFinished = raceFinished;
    }

    @Override
    public void run() {
        int time = 0;
        while (!raceFinished) {
            System.out.println("Время гонки: " + time + " секунд");
            time++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException error) {
                System.out.println(error.getMessage());
            }
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Car car1 = new Car("Car 1", 25, 5, 10, 10, 4, 250);
        Car car2 = new Car("Car 2", 15, 4, 12, 12,3, 250);
        RaceTimer raceTimer = new RaceTimer();

        car1.start();
        car2.start();
        raceTimer.start();

        car1.join();
        car2.join();

        raceTimer.setRaceFinished(true);

        System.out.println("Гонка завершена!");
    }
}