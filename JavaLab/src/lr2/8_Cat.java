package lr2;

class Cat extends Animal {
    private String favoriteFood;

    public Cat(String name, int age, String favoriteFood) {
        super(name, age);
        this.favoriteFood = favoriteFood;
    }

    public void sleep() {
        System.out.println(getName() + " спит");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " мяукает");
    }
}


