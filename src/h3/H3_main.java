package h3;

public class H3_main {
    public static void main(String[] args) {
        Mensch m = new Mensch();
        m.setName("Elsa");
        m.setGebJahr(2010);
        m.setAlter();

        System.out.println(m.getName());
        System.out.println(m.getGebJahr());
        System.out.println(m.getAlter());
    }
}
