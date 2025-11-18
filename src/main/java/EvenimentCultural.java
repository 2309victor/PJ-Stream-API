import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
public class EvenimentCultural {
    public tipEveniment tip_eveniment;
    public float popularitate;

    public EvenimentCultural() {
    }

    public EvenimentCultural(tipEveniment tip_eveniment, float popularitate) {
        this.tip_eveniment = tip_eveniment;
        this.popularitate = popularitate;
    }

    public tipEveniment getTip_eveniment() {
        return tip_eveniment;
    }

    public void setTip_eveniment(tipEveniment tip_eveniment) {
        this.tip_eveniment = tip_eveniment;
    }

    public float getPoluaritate() {
        return popularitate;
    }

    public void setPoluaritate(float poluaritate) {
        this.popularitate = poluaritate;
    }

    @Override
    public String toString() {
        return "EvenimentCultural{" +
                "tip_eveniment=" + tip_eveniment +
                ", poluaritate=" + popularitate +
                '}';
    }
}
