public class Cow extends Animal {

    private String animalName;
    private String animalSound;
    private boolean farmAnimal;

    public Cow(String animalName, String animalSound, boolean farmAnimal) {

        super(animalName, animalSound);
        this.farmAnimal = farmAnimal;
    }

    public boolean getfarmAnimal() {
        return farmAnimal;
    }

    public void setfarmAnimal(boolean farmAnimal) {
        this.farmAnimal = farmAnimal;
    }
}