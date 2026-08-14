package android.taobao.windvane.monitor;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface WVHSCMonitorInterface$WVNetWorkMonitorInterface {
    void onFormatRequest(String str, String str2, String str3);

    void onResponse(String str, String str2, int i, boolean z, Map<String, List<String>> map);
}
