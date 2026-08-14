package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.util.WVUrlUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVPrefetchTrigger {
    public static volatile WVPrefetchTrigger mWVPrefetchTrigger;
    public static final Map<String, WVPrefetchNetworkAdapter> mPrefetchNetwork = new ConcurrentHashMap();
    public static int retryTimes = 1;
    public static int connectTimeout = 10000;
    public static int readTimeout = 10000;

    public static WVPrefetchTrigger getInstance() {
        if (mWVPrefetchTrigger == null) {
            synchronized (WVPrefetchTrigger.class) {
                try {
                    if (mWVPrefetchTrigger == null) {
                        mWVPrefetchTrigger = new WVPrefetchTrigger();
                    }
                } finally {
                }
            }
        }
        return mWVPrefetchTrigger;
    }

    public boolean hasPrefetchUrl(String str) {
        return mPrefetchNetwork.containsKey(WVUrlUtil.formatNoQueryUrl(str));
    }

    public WVPrefetchNetworkAdapter getPrefetchNetworkAdapter(String str) {
        return mPrefetchNetwork.get(WVUrlUtil.formatNoQueryUrl(str));
    }
}
