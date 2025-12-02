//Файл /src/main/java/classes/SigmaCat.java
package classes;
// Создаем класс (чертеж)
public class SigmaCat {
    // Состояние (поля класса)
    private String name;
    private int age;
    private String color;
    public SigmaCat() {
        this.name = "Unknown";
        this.age = 5;
        this.color = "Unclear";
    }
    public SigmaCat(String color) {
        this.name = "Unknown";
        this.age = 5;
        this.setColor(color);
    }
    public SigmaCat(String name, int age, String color) {
        this.name = name;
        this.age = age;
        this.setColor(color);
    }
    public int getAge() {
        return this.age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getColor() {
        return this.color;
    }
    public void setColor(String color) {
        //В нашей стране чёрные кошки запрещены
        if (color == "black") {
            this.color = "grey";
        } else {
            this.color = color;
        }
    }
    public void meow() {
        System.out.println("Miau! My name is " + this.name + " I am "
                + this.age + " year old, my color is " + this.color);
    }
    public void eat() {
        System.out.println(this.name + " is eating.");
    }
}