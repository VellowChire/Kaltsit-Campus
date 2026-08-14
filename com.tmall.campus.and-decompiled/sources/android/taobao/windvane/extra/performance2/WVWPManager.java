package android.taobao.windvane.extra.performance2;

import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVWPManager {
    public static volatile WVWPManager sInstance;
    public final Map<Integer, WVWPData> wvwpMap = new ConcurrentHashMap();

    public static WVWPManager getInstance() {
        if (sInstance == null) {
            synchronized (WVWPManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WVWPManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void onViewInit(int i, WVWPData wVWPData) {
        this.wvwpMap.put(Integer.valueOf(i), wVWPData);
    }

    public void onDestroy(int i) {
        this.wvwpMap.remove(Integer.valueOf(i));
    }

    public WVWPData findDataByUrl(String str) {
        for (WVWPData wVWPData : this.wvwpMap.values()) {
            try {
                WeakReference<IWVWebView> weakReference = wVWPData.webviewWeakRef;
                if (weakReference != null) {
                    IWVWebView iWVWebView = weakReference.get();
                    if (iWVWebView instanceof IPerformance) {
                        String cachedUrl = ((IPerformance) iWVWebView).getCachedUrl();
                        boolean zIsPreInit = ((IPerformance) iWVWebView).isPreInit();
                        if (TextUtils.equals(WVUrlUtil.removeQueryParam(cachedUrl), WVUrlUtil.removeQueryParam(str))) {
                            if (!zIsPreInit) {
                                return wVWPData;
                            }
                            TaoLog.m19e("WVWPManager", "isPreInit, abort upload white page:" + cachedUrl);
                            return null;
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
            } catch (Throwable th) {
                TaoLog.m19e("WVWPManager", CommonUtils.getStackTrace(th));
            }
        }
        return null;
    }
}
