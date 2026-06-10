package lr2;

class Animal {
    protected String name;
    protected int years;

    public Animal(String label, int years) {
        this.name = label;
        this.years = years;
    }

    public void makeSound() {
        System.out.println(name + " издает звук");
    }

    public String getName() {
        return name;
    }

    public int getYears() {
        return years;
    }
}



