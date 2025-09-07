import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Animals animalShop = new Animals();
        Animals userAnimals = new Animals();
        Scanner scanner = new Scanner(System.in);
        boolean isEnd = false;

        Camel alex = new Camel("Alex", 7);
        Horse matt = new Horse("Matt", 5);
        animalShop.addAnimal(alex);
        animalShop.addAnimal(matt);

        try(Counter counter = new Counter()) {
            System.out.println("Вас приветсвует питомник!");

            while (!isEnd){
                System.out.println("Выберите действие\n" +
                        "1. завести новое животное \n" +
                        "2. посмотреть список животных магазина \n" +
                        "3. посмотреть список собственных животных\n" +
                        "4. Выбрать животное из собственного списка\n" +
                        "0. выйти из программы");

                switch (scanner.next()){
                    case "1":
                        System.out.println("Какое животное из питомника вы хотите взять?" +
                                "(введите имя животного, которое хотите добавить");
                        Animal animal = animalShop.getAnimal(scanner.next());
                        userAnimals.addAnimal(animal);
                        counter.add();
                        break;
                    case "2":
                        if(animalShop.getAnimalList().equals(null)){
                            System.out.println("В питомнике нет животных, увы");
                        }
                        else {
                            System.out.println(animalShop.getAnimalList());
                        }

                        break;
                    case "3":
                        if(animalShop.getAnimalList().equals(null)){
                            System.out.println("У вас пока что нет животных");
                        }
                        else {
                            System.out.println(userAnimals.getAnimalList());
                        }

                        break;
                    case "4":
                        System.out.println("Введите имя: ");
                        Animal userAnimal = userAnimals.findAnimal(scanner.next());
                        System.out.println(userAnimal);
                        System.out.println("Выберете, что хотите сделать с животным: \n" +
                                "1.добавить комманду \n" +
                                "2.посмотреть список комманд");

                        switch (scanner.next()){
                            case "1":
                                System.out.println("Введите комманду, которую хотите добавить:");
                                userAnimal.addCommand(scanner.next());
                                break;
                            case "2":
                                System.out.println(userAnimal.getCommands());
                                break;
                        }

                        break;
                    case "0":
                        isEnd = true;
                        break;
                }

            }
        }catch (Exception e){
           e.printStackTrace();
        }




    }
}
