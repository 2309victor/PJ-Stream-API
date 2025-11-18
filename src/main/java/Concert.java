public class Concert extends EvenimentCultural {
    private int durataMinute;
    private String artistPrincipal;

    public Concert(tipEveniment tip_eveniment, float popularitate, int durataMinute, String artistPrincipal) {
        super(tip_eveniment, popularitate);
        this.durataMinute = durataMinute;
        this.artistPrincipal = artistPrincipal;
    }

    public int getDurataMinute() {
        return durataMinute;
    }

    public void setDurataMinute(int durataMinute) {
        this.durataMinute = durataMinute;
    }

    public String getArtistPrincipal() {
        return artistPrincipal;
    }

    public void setArtistPrincipal(String artistPrincipal) {
        this.artistPrincipal = artistPrincipal;
    }

    @Override
    public String toString() {
        return "Concert{" +
                "durataMinute=" + durataMinute +
                ", artistPrincipal='" + artistPrincipal + '\'' +
                ", tip_eveniment=" + tip_eveniment +
                ", poluaritate=" + popularitate +
                '}';
    }
}
