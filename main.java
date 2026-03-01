import java.util.*;

class Car {
    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double basePricePerDay, boolean isAvailable) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = isAvailable;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }
}

class Customer {
    private String customerId;
    private String name;
    private String driverLicenseNumber;

    public Customer(String customerId, String name, String driverLicenseNumber) {
        this.customerId = customerId;
        this.name = name;
        this.driverLicenseNumber = driverLicenseNumber;
    }

    public String getcustomerId() {
        return customerId;
    }

    public String getname() {
        return name;
    }

    public String getdriversLicenseNumber() {
        return driverLicenseNumber;
    }
}

class Rental {
    private Car car;
    private Customer customer;
    private int rentalDays;

    public Rental(Car car, Customer customer, int rentalDays) {
        this.car = car;
        this.customer = customer;
        this.rentalDays = rentalDays;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getRentalDays() {
        return rentalDays;
    }
}

class CarRentalSystem {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addcar(Car car) {
        cars.add(car);
    }

    public void addcustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int rentalDays) {
        if (car.isAvailable()) {
            car.rent();
            rentals.add(new Rental(car, customer, rentalDays));
        } else {
            System.out.println("Car is not available for rent.");
        }
    }

    public void returnCar(Car car) {
        car.returnCar();
        Rental rentalToRemove = null;

        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                rentalToRemove = rental;
                break;
            }
        }

        if (rentalToRemove != null) {
            rentals.remove(rentalToRemove);
            System.out.println("Car returned successfully.");
        } else {
            System.out.println("Car was not rented.");
        }
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Car Rental System ===");
            System.out.println("1. Rent a car");
            System.out.println("2. Return a car");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                System.out.print("Enter your driver license number: ");
                String license = sc.nextLine();

                System.out.println("\nAvailable Cars:");
                for (Car car : cars) {
                    if (car.isAvailable()) {
                        System.out.println("Car ID: " + car.getCarId() + " | " + car.getBrand() + " " + car.getModel());
                    }
                }

                System.out.print("Enter Car ID to rent: ");
                String carId = sc.nextLine();

                System.out.print("Enter number of days: ");
                int rentalDays = sc.nextInt();
                sc.nextLine();

                Customer customer = new Customer("CUS" + (customers.size() + 1), name, license);
                addcustomer(customer);

                Car selectedCar = null;
                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && car.isAvailable()) {
                        selectedCar = car;
                        break;
                    }
                }

                if (selectedCar != null) {
                    double total = selectedCar.calculatePrice(rentalDays);
                    System.out.println("\nTotal Price: " + total);

                    System.out.print("Confirm rental? (yes/no): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("yes")) {
                        rentCar(selectedCar, customer, rentalDays);
                        System.out.println("Car rented successfully!");
                    } else {
                        System.out.println("Rental cancelled.");
                    }

                } else {
                    System.out.println("Invalid or unavailable car ID.");
                }

            } else if (choice == 2) {
                System.out.print("Enter Car ID to return: ");
                String carId = sc.nextLine();

                Car carToReturn = null;

                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && !car.isAvailable()) {
                        carToReturn = car;
                        break;
                    }
                }

                if (carToReturn != null) {
                    returnCar(carToReturn);
                } else {
                    System.out.println("Invalid or non-rented car ID.");
                }

            } else if (choice == 3) {
                System.out.println("Thank you for using the system!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

public class main {
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();

        // sample cars
        system.addcar(new Car("C1", "Toyota", "Corolla", 50, true));
        system.addcar(new Car("C2", "Honda", "City", 60, true));
        system.addcar(new Car("C3", "BMW", "X5", 120, true));

        system.menu();
    }
}
