import java.util.Random;

public class Treballador extends Thread {

    private float sou_anual_brut;
    private int edad_inici_treball;
    private int edad_fi_treball;
    private int edad_actual;
    private float cobrat;
    private Random rnd;

    public Treballador(String nom, float sou_anual_brut, int edad_inici_treball, int edad_fi_treball) {
        super(nom);
        this.sou_anual_brut = sou_anual_brut;
        this.edad_inici_treball = edad_inici_treball;
        this.edad_fi_treball = edad_fi_treball;
        this.edad_actual = 0;
        this.cobrat = 0.0f;
        this.rnd = new Random();
    }

    public void cobra() {
        float souMensual = sou_anual_brut / 12.0f;
        cobrat += souMensual;
    }

    public void pagaImpostos() {
        float souMensual = sou_anual_brut / 12.0f;
        cobrat -= souMensual * 0.24f;
    }

    @Override
    public void run() {
        while (edad_actual < edad_fi_treball) {
            if (edad_actual >= edad_inici_treball) {
                for (int mes = 0; mes < 12; mes++) {
                    cobra();
                    pagaImpostos();
                }
            }
            edad_actual++;
            try {
                Thread.sleep(rnd.nextInt(10));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public float getCobrat() {
        return cobrat;
    }

    public int getEdat() {
        return edad_actual;
    }
}