package anet.channel.flow;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class FlowAttribute implements Serializable {
    public HashMap<String, Long> reportUseCellFlow = null;
    public HashMap<String, DayFlowStat> topTraffic;
    public HashMap<String, SingleFlowStat> topTrafficUrl;
    public HashMap<String, Double> useCellFlow;

    public FlowAttribute() {
        this.topTraffic = null;
        this.topTrafficUrl = null;
        this.useCellFlow = null;
        this.topTraffic = new HashMap<>();
        if (this.topTrafficUrl == null) {
            this.topTrafficUrl = new HashMap<>();
        }
        if (this.useCellFlow == null) {
            this.useCellFlow = new HashMap<>();
        }
    }
}
