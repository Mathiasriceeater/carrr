public class Car {
        final private String model;
        final private String brand;
        private int mileage;

        public Car(String model, String brand, int mileage) {
            this.model = model;
            this.brand = brand;
            this.mileage = mileage;
        }

        public void printInfo() {
            System.out.println("Car: " + brand + " " + model);
        }

        public void drive(int distance) {
            if (distance < 0) {
                System.out.println("Distance must be positive.");
                return;
            }
            mileage += distance;
            System.out.println("Drove " + distance + " miles. Total mileage is now " + mileage + ".");
            
        }
          public static void main(String[] args) {
        Car myCar = new Car("Tesla", "Toyota", 2500);

        myCar.printInfo();
        myCar.drive(150);

        System.out.println("Mileage: " + myCar.mileage);
        }
    }