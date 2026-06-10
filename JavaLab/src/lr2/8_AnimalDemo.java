package lr2;

class AnimalDemo {
    public static void main(String[] args) {
        Dog dog = new Dog("Шарик", 10, "Дворняга");
        Cat cat = new Cat("Мурка", 1, "Молоко");
        Bird bird = new Bird("Кеша", 1, true);

        dog.makeSound();
        dog.fetch();

        cat.makeSound();
        cat.sleep();

        bird.makeSound();
        bird.fly();
    }
}


