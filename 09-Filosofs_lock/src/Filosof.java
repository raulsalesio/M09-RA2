import java.util.Random;

public class Filosof extends Thread {

    private long iniciGana;
    private long fiGana;
    private long gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private Random random;

    public Filosof(String nom) {
        super(nom);
        this.random = new Random();
        resetGana();
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
    }

    public void deixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public long calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
        long ganaActual = calcularGana();
        System.out.println(getName() + " menja amb gana " + ganaActual);

        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        deixarForquilles();
    }

    public void pensar() {
        iniciGana = System.currentTimeMillis();
        System.out.println(getName() + " pensant");

        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}