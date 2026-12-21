abstract class Vehicle {
    private final String registrationNumber;
    protected final double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Registration number cannot be blank.");
        }
        if (rentalRate < 0) {
            throw new IllegalArgumentException("Rental rate cannot be negative.");
        }

        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    final double calculateRentalAmount(int rentalDays) {
        if (rentalDays <= 0) {
            throw new IllegalArgumentException("Rental days must be positive.");
        }
        return calculateCategoryCharge(rentalDays);
    }

    abstract double calculateCategoryCharge(int rentalDays);

    void display() {
        System.out.println("Registration Number: " + registrationNumber
                + ", Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {
    private static final double INSURANCE_FEE_PER_DAY = 20.0;

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateCategoryCharge(int rentalDays) {
        return (rentalRate + INSURANCE_FEE_PER_DAY) * rentalDays;
    }
}

class Bike extends Vehicle {
    private static final double HELMET_FEE_PER_DAY = 5.0;

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateCategoryCharge(int rentalDays) {
        return (rentalRate + HELMET_FEE_PER_DAY) * rentalDays;
    }
}

public class abstract4 {
    public static void main(String[] args) {
        Vehicle car = new Car("CAR-1234", 100.0);
        Vehicle bike = new Bike("BIKE-5678", 50.0);
        int rentalDays = 3;

        car.display();
        System.out.println("Car rental amount for " + rentalDays + " days: "
                + car.calculateRentalAmount(rentalDays));

        bike.display();
        System.out.println("Bike rental amount for " + rentalDays + " days: "
                + bike.calculateRentalAmount(rentalDays));
    }
}
