public class Expozitie extends EvenimentCultural {
    private int nrLucrari;
    private float durataMinute;

    public Expozitie(tipEveniment tip_eveniment, float popularitate, int nrLucrari, float durataMinute) {
        super(tip_eveniment, popularitate);
        this.nrLucrari = nrLucrari;
        this.durataMinute = durataMinute;
    }

    public int getNrLucrari() {
        return nrLucrari;
    }

    public void setNrLucrari(int nrLucrari) {
        this.nrLucrari = nrLucrari;
    }

    public float getDurataMinute() {
        return durataMinute;
    }

    public void setDurataMinute(float durataMinute) {
        this.durataMinute = durataMinute;
    }

    @Override
    public String toString() {
        return "Expozitie{" +
                "nrLucrari=" + nrLucrari +
                ", durataMinute=" + durataMinute +
                ", tip_eveniment=" + tip_eveniment +
                ", poluaritate=" + popularitate +
                '}';
    }
}
