package lr2;

class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public void fetch() {
        System.out.println(getName() + " взял косточку");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " лает");
    }
}


