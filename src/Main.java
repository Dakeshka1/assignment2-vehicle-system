public class Main {
    public static void main(String[] args) {
        // 1. Создание объектов Car, Motorcycle и Truck
        Vehicle car = new Car("Toyota Camry", 2022, 4, "Gasoline");
        Vehicle motorcycle = new Motorcycle("Harley-Davidson", 2020, false);
        Vehicle truck = new Truck("Volvo FH16", 2021, 25.5, 4);

        // 2. Создание объектов Driver
        Driver driver1 = new Driver("Alexey Smirnov", "KZ-984512");
        Driver driver2 = new Driver("Elena Kim", "KZ-332109");

        // 3. Назначение водителей (driver1 управляет двумя ТС — демонстрация агрегации)
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        // 4. Создание массива объектов Vehicle
        Vehicle[] vehicles = { car, motorcycle, truck };

        // 5 и 6. Цикл по массиву: запуск, инфо, остановка и вывод водителя
        System.out.println("=== VEHICLE MANAGEMENT SYSTEM ===\n");
        for (Vehicle v : vehicles) {
            if (v != null) {
                v.startEngine();
                v.displayInfo();
                v.showAssignedDriver();
                v.stopEngine();
                System.out.println("---------------------------------");
            }
        }
    }
}