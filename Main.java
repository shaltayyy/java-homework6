import java.util.ArrayList;

public class Main {
    
    // Метод для поиска машин по марке
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        ArrayList<Car> resultList = new ArrayList<>();
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                resultList.add(car);
            }
        }
        
        return resultList.toArray(new Car[0]);
    }
    
    // Метод для поиска машин по марке и годам эксплуатации
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        ArrayList<Car> resultList = new ArrayList<>();
        int currentYear = java.time.Year.now().getValue();
        
        for (Car car : cars) {
            int carAge = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && carAge > years) {
                resultList.add(car);
            }
        }
        
        return resultList.toArray(new Car[0]);
    }
    
    public static void main(String[] args) {
        // Создаем массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "A123BC"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "C789FG"),
            new Car(4, "BMW", "X5", 2018, "Blue", 45000.0, "D012HI")
        };
        
        // Тестируем метод getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
        
        // Тест с несуществующей маркой
        Car[] audiCars = getCarByBrend(cars, "Audi");
        System.out.println("Машины марки Audi: " + audiCars.length);
        
        // Тестируем метод getCarByBrendAndYearOperational
        System.out.println("\nМашины марки Toyota старше 2 лет:");
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 2);
        for (Car car : oldToyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear() + 
                              " (возраст: " + (java.time.Year.now().getValue() - car.getYear()) + " лет)");
        }
    }
}
