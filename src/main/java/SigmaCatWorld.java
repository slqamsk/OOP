import classes.SigmaCat;
public class SigmaCatWorld {
    public static void main(String[] args) {
        SigmaCat murzik = new SigmaCat("Murzik", 3, "white");
        SigmaCat wild1 = new SigmaCat();
        SigmaCat wild2 = new SigmaCat("ginger");
        SigmaCat wild3 = new SigmaCat("black");

        murzik.meow();
        wild1.meow();
        wild2.meow();
        wild3.meow();
    }
}
