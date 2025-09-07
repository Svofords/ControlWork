import java.util.ArrayList;

public abstract class Animal {

    private String name;
    private int age;
    private ArrayList<String> commands;
    private String type;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
        commands = new ArrayList<>();

    }
    @Override
    public String toString(){
        return getType() + " с именем " + getName() + " и возрастом " + getAge() + " лет";
    };

    public String getType() {
        return type;
    };

    public String getName() {
        return name;
    }

    public int getAge(){
        return age;
    }

    public void addCommand(String command){
        commands.add(command);
    }
    public String getCommands(){
        StringBuilder commandList = new StringBuilder();
        for (String command: commands) {
            commandList.append(command + "\n");
        }
        return commandList.toString();
    }
}
