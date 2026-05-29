package model;

import enums.FurColor;
import enums.Habitat;

// Aqui implementei a classe Cat que herda de Animal.
// Usei o Dog.java como referencia pra entender a estrutura:
// como chamar o super(), como fazer override dos metodos e como montar o displayInfo.
// A diferenca principal é que o Cat tem atributos proprios como lives, furColor,
// purringFrequency e isNeutered, que nao existem no Dog.

public class Cat extends Animal {

    private int      lives;            // numero de vidas do gato
    private FurColor furColor;         // cor da pelagem usando o enum que criei
    private boolean  isIndoor;         // se o gato vive dentro de casa ou nao
    private String   favoriteFood;     // comida favorita
    private int      purringFrequency; // frequencia do ronronar em Hz
    private boolean  isNeutered;       // se o gato é castrado

    // no construtor percebi que habitat e isWild dependem do isIndoor
    // se for indoor → Habitat.DOMESTIC e nao é selvagem (false)
    // se nao for    → Habitat.URBAN e é selvagem (true)
    // o lives começa sempre em 7, por isso nao coloquei como parametro
    public Cat(String name, int age, double weight, FurColor furColor,
               boolean isIndoor, String favoriteFood,
               int purringFrequency, boolean isNeutered) {
        super(name, 48, age, weight,
              isIndoor ? Habitat.DOMESTIC : Habitat.URBAN,
              !isIndoor);
        this.lives            = 7;
        this.furColor         = furColor;
        this.isIndoor         = isIndoor;
        this.favoriteFood     = favoriteFood;
        this.purringFrequency = purringFrequency;
        this.isNeutered       = isNeutered;
    }

    // OVERRIDE: substitui o makeSound do Animal
    // o gato mia e mostra a frequencia de ronronar em Hz
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow! (purring at " + purringFrequency + " Hz)");
    }

    // OVERRIDE: substitui o sleep do Animal
    // gato dorme 14h no lugar mais quente — comportamento bem diferente do Dog
    @Override
    public void sleep() {
        System.out.println(getName() + " sleeps 14 hours in the warmest spot in the house.");
    }

    // o move(int distance) basico é herdado de Animal, nao precisei reescrever

    // OVERLOAD de move: gato salta uma distancia com uma velocidade especifica
    public void move(int distance, int speed) {
        System.out.println(getName() + " leaped " + distance + " meters at " + speed + " km/h!");
    }

    // OVERLOAD de move: gato se aproxima em silencio de um alvo
    // usei String como segundo parametro pra diferenciar do overload acima
    public void move(int distance, String target) {
        System.out.println(getName() + " silently crept " + distance + " meters toward the " + target + ".");
    }

    // metodo exclusivo do Cat — exibe o ronronar com a frequencia
    public void purr() {
        System.out.println(getName() + " is purring at " + purringFrequency + " Hz~");
    }

    // decrementa uma vida; se ja estiver em 0 avisa que nao tem mais
    // coloquei o if pra nao deixar lives ficar negativo
    public void loseLife() {
        if (lives > 0) {
            lives--;
            System.out.println(getName() + " lost a life! Lives remaining: " + lives);
        } else {
            System.out.println(getName() + " has no lives left.");
        }
    }

    // OVERRIDE: chama o displayInfo da superclasse primeiro (igual o Dog faz)
    // depois imprime os campos especificos do Cat
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Lives:             " + lives);
        System.out.println("Fur color:         " + furColor.getDisplayName());
        System.out.println("Indoor:            " + (isIndoor ? "Yes" : "No"));
        System.out.println("Favorite food:     " + favoriteFood);
        System.out.println("Purring frequency: " + purringFrequency + " Hz");
        System.out.println("Neutered:          " + (isNeutered ? "Yes" : "No"));
    }

    // Getters de todos os campos privados do Cat
    public int      getLives()            { return lives; }
    public FurColor getFurColor()         { return furColor; }
    public boolean  isIndoor()            { return isIndoor; }
    public String   getFavoriteFood()     { return favoriteFood; }
    public int      getPurringFrequency() { return purringFrequency; }
    public boolean  isNeutered()          { return isNeutered; }
}
