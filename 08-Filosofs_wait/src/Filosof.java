import java.util.Random;

public class Filosof extends Thread {

    private int numComensal;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random;

    public Filosof(int numComensal) {
        super("Fil" + numComensal);
        this.numComensal = numComensal;
        this.gana = 0;
        this.random = new Random();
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
        synchronized (forquillaEsquerra) {
            while (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:" + forquillaEsquerra.getPropietari());
                try {
                    forquillaEsquerra.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            forquillaEsquerra.setPropietari(numComensal);
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            } else {
                System.out.println(getName() + " espera forquilla dreta en mans de:" + forquillaDreta.getPropietari());
                return false;
            }
        }
    }

    public void agafarForquilles() {
        boolean teForquilles = false;

        while (!teForquilles) {
            System.out.println(getName() + " intenta agafar forquilla esquerra");
            agafarForquillaEsquerra();

            if (agafarForquillaDreta()) {
                teForquilles = true;
                System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                        + ") dreta(" + forquillaDreta.getNumero() + ") i gana:" + gana);
            } else {
                synchronized (forquillaEsquerra) {
                    forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                    forquillaEsquerra.notifyAll();
                }
                gana++;
                try {
                    Thread.sleep(500 + random.nextInt(501));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void deixarForquilles() {
        synchronized (forquillaDreta) {
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            forquillaDreta.notifyAll();
        }
        synchronized (forquillaEsquerra) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaEsquerra.notifyAll();
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.println(getName() + " menja");
        try {
            Thread.sleep(1000 + random.nextInt(1001));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        deixarForquilles();
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() {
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