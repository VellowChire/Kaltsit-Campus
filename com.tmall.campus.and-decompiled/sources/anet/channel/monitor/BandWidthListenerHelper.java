package anet.channel.monitor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class BandWidthListenerHelper {
    public static volatile BandWidthListenerHelper instance;
    public Map<INetworkQualityChangeListener, QualityChangeFilter> qualityListeners = new ConcurrentHashMap();
    public QualityChangeFilter defaultFilter = new QualityChangeFilter();

    public static BandWidthListenerHelper getInstance() {
        if (instance == null) {
            synchronized (BandWidthListenerHelper.class) {
                try {
                    if (instance == null) {
                        instance = new BandWidthListenerHelper();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void onNetworkSpeedValueNotify(double d) {
        boolean zDetectNetSpeedSlow;
        for (Map.Entry<INetworkQualityChangeListener, QualityChangeFilter> entry : this.qualityListeners.entrySet()) {
            INetworkQualityChangeListener key = entry.getKey();
            QualityChangeFilter value = entry.getValue();
            if (key != null && value != null && !value.checkShouldDelay() && value.isNetSpeedSlow() != (zDetectNetSpeedSlow = value.detectNetSpeedSlow(d))) {
                value.setNetSpeedSlow(zDetectNetSpeedSlow);
                key.onNetworkQualityChanged(zDetectNetSpeedSlow ? NetworkSpeed.Slow : NetworkSpeed.Fast);
            }
        }
    }
}
