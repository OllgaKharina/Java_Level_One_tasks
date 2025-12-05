import Task_1.Employee;
import Task_2.Animal;
import Task_2.Cat;
import Task_2.Dog;
import Task_3.*;

public class Main {
    public static void main(String[] args) {

       Employee[] employees = new Employee[5];

        employees[0] = new Employee("Иванов Иван Иванович", "Тимлид", "ivanov@mail.com", "+996700033301", 100000, 45);
        employees[1] = new Employee("Петров Петр Иванович", "Инженер", "petrov@mail.com", "+996700000001", 70000, 30);
        employees[2] = new Employee("Крокодилова Елена Сергеевна", "Бухгалтер", "croco@mail.com", "+996705550001", 60000, 39);
        employees[3] = new Employee("Сергеева Анна Ивановна", "HR-специалист", "sergeeva@mail.com", "+996700000758", 50000, 21);
        employees[4] = new Employee("Кузнецов Василий Алексеевич", "Менеджер", "kuznetzov@mail.com", "+996700002548", 50000, 41);

        for (Employee employee : employees) {
            if (employee.getAge() > 40) {
                employee.printInfo();
            }
        }

        Animal cat1 = new Cat("Мурзик");
        Animal cat2 = new Cat("Барсик");

        Animal dog1 = new Dog("Бобик");
        Animal dog2 = new Dog("Рекс");

        cat1.run(150);
        cat2.swim(5);

        dog1.run(400);
        dog2.swim(15);

        System.out.println();
        System.out.println("--- Итоговые данные ---");
        System.out.println("Всего животных создано: " + Animal.animalsCount);
        System.out.println("Котов создано: " + Cat.catsCount);
        System.out.println("Собак создано: " + Dog.dogsCount);

        Participant[] participants = {
                new Human("Иван", 500, 2),
                new CatTask3("Мурзик", 200, 3),
                new Robot("R2D2", 1000, 1)
        };

        Object[] obstacles = {
                new Treadmill(300),
                new Wall(2),
                new Treadmill(600),
                new Wall(5)
        };

        for (Participant p : participants) {

            for (Object o : obstacles) {

                if (!p.isActive()) {
                    System.out.println("Участник выбыл!");
                    break;
                }

                if (o instanceof Treadmill) {
                    ((Treadmill) o).pass(p);
                } else {
                    ((Wall) o).pass(p);
                }
            }

            System.out.println("-----");
        }
    }
}
