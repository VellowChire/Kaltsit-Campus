package android.taobao.windvane.extra;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IPerformanceListener {
    int getFlag();

    void onPerformanceEventOccur(int i, Map<String, String> map);
}
