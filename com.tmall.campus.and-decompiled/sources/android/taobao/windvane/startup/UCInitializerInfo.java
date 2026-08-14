package android.taobao.windvane.startup;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class UCInitializerInfo {
    public static final UCInitializerInfo INSTANCE = new UCInitializerInfo();
    public final Map<Integer, Long> mStages = new ConcurrentHashMap();

    public static UCInitializerInfo getInstance() {
        return INSTANCE;
    }

    public void markStage(int i) {
        if (this.mStages.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.mStages.put(Integer.valueOf(i), Long.valueOf(SystemClock.uptimeMillis()));
    }

    public long getStage(int i) {
        Long l = this.mStages.get(Integer.valueOf(i));
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }
}
