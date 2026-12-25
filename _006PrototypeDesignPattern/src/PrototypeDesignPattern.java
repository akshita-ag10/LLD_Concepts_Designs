/*
The Prototype Design Pattern is a creational design pattern
in which we create new objects by cloning existing objects instead of constructing them from scratch.

The main idea is: Build an object once, keep it as a prototype, and create new objects by copying it
and modifying only the properties that need to change.
 */


import java.util.*;

public class PrototypeDesignPattern  {
    public static void main(String[] args) {
        System.out.println("Loading Game... ");
        //creating prototype obj
        BossEnemy stdBossEnemy = new BossEnemy();
        System.out.println("std BossEnemy created");

        //creating other boss enemies
        BossEnemy bossEnemy1 = stdBossEnemy.clone();
        System.out.println("BossEnemy 1 created");
        BossEnemy bossEnemy2 = stdBossEnemy.clone();
        System.out.println("BossEnemy 2 created");

        bossEnemy1.setHealth(700);
        bossEnemy2.setHealth(800);
    }

}

interface Clonable<T>{  //since Clonable is already an interface in java.lang package, we can name our interface as Prototype<T>
    T clone();
}


class BossEnemy implements  Clonable<BossEnemy>{

    private String model;                   //heavy
    private List<String> animations;        //heavy
    private AIEngine aiEngine;              //complex object graph
    private List<String> sounds;            //heavy
    private Weapon weapon;                  //object
    private int health;

    public BossEnemy(){
        simulateDelay("Loading 3D Model", 2000);
        this.model = "BossModel";

        simulateDelay("Loading Animations", 1500);
        this.animations = List.of("Walk", "Attack", "Roar");

        simulateDelay("Loading AI", 1000);
        this.aiEngine = new AIEngine();

        simulateDelay("Loading sounds", 1000);
        this.sounds = List.of("Roar.wav", "Hit.wav");

        simulateDelay("Loading Weapon", 500);
        this.weapon = new Weapon("Hammer");

        simulateDelay("Loading Skills", 500);
        this.health = 1000;
    }

    public BossEnemy(BossEnemy other){
        //-----------SHALLOW COPY------------------
        //A shallow copy copies the reference values, not the referenced objects.
        //Both BossEnemy objects now point to the same AIEngine and Weapon objects.
        //Problem: If Boss 1 changes the shared weapon, Boss 2 may also be affected.
//        this.model = other.model;
//        this.animations = other.animations;
//        this.aiEngine = other.aiEngine;
//        this.sounds = other.sounds;
//        this.weapon = other.weapon;
//        this.health = other.health;

        //------------DEEP COPY------------
        //A deep copy creates separate copies of mutable nested objects.
        //mutable parameter objects need to be deep copied if we don't want them to share the resources across BossEnemy objects
        this.model = other.model;
        this.animations = other.animations;
        this.aiEngine = new AIEngine(other.aiEngine); // In deep copying, creating new objects still takes time.
                                                      // However, expensive initialization can be avoided by
                                                      // implementing a copy constructor in the AIEngine class,
                                                      // which copies the already-initialized state instead of
                                                      // repeating the initialization process.
        this.sounds = other.sounds;
        this.weapon = new Weapon(other.weapon);
        this.health = other.health;

        //Now each BossEnemy has its own AIEngine and Weapon objects.
        //Important nuance: We don't necessarily need to deep-copy everything.

        //In real games, large 3D models, textures and audio assets
        // are often shared through an asset manager rather than duplicated in memory.

    }

    private void simulateDelay(String task, int time){ //we are adding this delay just to show that actual lading and initialization of these properties will take time
                                                        //this time can be reduced by cloning
        System.out.println(task);
        try{
            Thread.sleep(time);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    @Override
    public BossEnemy clone(){           //we can return BossEnemy here b/c the return type of clone method is generics <T> in the interface
        return new BossEnemy(this);
    }

    public void setHealth(int h){
        this.health = h;
    }

}

class AIEngine{
    //some_properties
    public AIEngine(){}
    public AIEngine(AIEngine aiEngine) {
        //this.some_properties = aiEngine.some_properties
    }
}
class Weapon{
    String name;
    Weapon(String name){
        this.name = name;
    }
    Weapon(Weapon w){
        this.name = w.name;
    }
}
