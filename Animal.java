 public class Animal{
private String animalName;
private  String animalSound;

public Animal(String animalName, String animalSound ){
    this.animalName=animalName;
    this.animalSound=animalSound;
}
public String getanimalName(){
    return animalName;
}
public String getanimalSound(){
    return animalSound;
}
public void setanimalName(String animalName){
    this.animalName=animalName;
}
public void setanimalSound( String animalSoundl){
    this.animalSound=animalSoundl;
}
public void  makeSound(){

    System.out.println( this.animalName +"Is making sound");

}

}