package anetwork.channel.monitor;

import anet.channel.monitor.BandWidthSampler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Monitor {
    public static AtomicBoolean isInit = new AtomicBoolean(false);

    public static synchronized void init() {
        if (isInit.compareAndSet(false, true)) {
            BandWidthSampler.getInstance().startNetworkMeter();
        }
    }
}
