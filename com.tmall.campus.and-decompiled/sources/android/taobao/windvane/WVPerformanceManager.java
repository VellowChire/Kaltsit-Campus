package android.taobao.windvane;

/* JADX INFO: loaded from: classes.dex */
public class WVPerformanceManager {
    public static WVPerformanceManager instance;
    public WVPerformanceConfig config;

    public static WVPerformanceManager getInstance() {
        if (instance == null) {
            synchronized (WVPerformanceManager.class) {
                try {
                    if (instance == null) {
                        instance = new WVPerformanceManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public WVPerformanceConfig getConfig() {
        if (this.config == null) {
            this.config = new WVPerformanceConfig();
        }
        return this.config;
    }
}
