import java.util.ArrayList;

public class Animals {
    private ArrayList<Animal> animals;
    public Animals(){
        animals = new ArrayList<>();
    }

    public String getAnimalList(){
        StringBuilder list = new StringBuilder();
        for (Animal animal: animals){
            list.append(animal).append("\n");
        }
        return list.toString();
    }
    public void addAnimal(Animal animal){
        animals.add(animal);
    }

    private void removeAnimal(String name){
        animals.remove(findAnimal(name));
    }

    public Animal findAnimal(String name){
        for (Animal animal: animals){
            if (animal.getName().equals(name)){
                return animal;
            }
        }
        throw new RuntimeException("Животное с таким именем не найдено");
    }

    public Animal getAnimal(String name){
        Animal animal = findAnimal(name);
        removeAnimal(name);
        return animal;
    }

}
