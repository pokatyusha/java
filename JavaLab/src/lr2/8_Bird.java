package lr2;

class Bird extends Animal {
    private boolean canFly;

    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    public void fly() {
        if (canFly) {
            System.out.println(getName() + " летит");
        } else {
            System.out.println(getName() + " не умеет летать");
        }
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " чирикает");
    }
}


