package android.taobao.windvane.extra;

import android.taobao.windvane.thread.WVExecutor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WVPerformanceListenerManager {
    public static volatile WVPerformanceListenerManager sInstance;
    public final List<IPerformanceListener> mPerformanceListeners = new CopyOnWriteArrayList();

    public static WVPerformanceListenerManager getInstance() {
        if (sInstance == null) {
            synchronized (WVPerformanceListenerManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WVPerformanceListenerManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void onWhitePageOccur(final Map<String, String> map) {
        if (this.mPerformanceListeners.size() == 0) {
            return;
        }
        WVExecutor.getInstance().runOnBackground(new Runnable() { // from class: android.taobao.windvane.extra.WVPerformanceListenerManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    for (IPerformanceListener iPerformanceListener : WVPerformanceListenerManager.this.mPerformanceListeners) {
                        if ((iPerformanceListener.getFlag() & 1) == 1) {
                            iPerformanceListener.onPerformanceEventOccur(1, map);
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
