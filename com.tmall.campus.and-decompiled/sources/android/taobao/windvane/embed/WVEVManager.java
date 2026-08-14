package android.taobao.windvane.embed;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import com.p1574uc.webview.export.extension.EmbedViewConfig;
import com.p1574uc.webview.export.extension.IEmbedViewContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVEVManager {
    public static final Map<String, WVEmbedViewInfo> embedViews = new ConcurrentHashMap();

    public static ArrayList<String> getEmbedViewNames() {
        Iterator<String> it = embedViews.keySet().iterator();
        ArrayList<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static void registerEmbedView(String str, Class<? extends BaseEmbedView> cls, boolean z) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        WVEmbedViewInfo wVEmbedViewInfo = new WVEmbedViewInfo(cls.getName(), z ? cls.getClassLoader() : null);
        Map<String, WVEmbedViewInfo> map = embedViews;
        if (map.containsKey(str)) {
            TaoLog.m19e("WVEVManager", "new view:[" + cls.getSimpleName() + "] will overlap the old view [" + map.get(str).getClassName() + "]");
        }
        map.put(str, wVEmbedViewInfo);
    }

    public static WVEmbedViewInfo getEv(String str) {
        return embedViews.get(str);
    }

    public static BaseEmbedView createEV(String str, String str2, IWVWebView iWVWebView, EmbedViewConfig embedViewConfig) {
        Class<?> clsLoadClass;
        WVEmbedViewInfo ev = getEv(str2);
        if (ev == null) {
            commitEVFailLog(str2, iWVWebView, -1);
            TaoLog.m19e("WVEVManager", "no register view with type:[" + str2 + "]");
            return null;
        }
        try {
            ClassLoader classLoader = ev.getClassLoader();
            if (classLoader == null) {
                clsLoadClass = Class.forName(ev.getClassName());
            } else {
                clsLoadClass = classLoader.loadClass(ev.getClassName());
            }
            if (clsLoadClass != null && BaseEmbedView.class.isAssignableFrom(clsLoadClass)) {
                BaseEmbedView baseEmbedView = (BaseEmbedView) clsLoadClass.newInstance();
                if (baseEmbedView.init(str, str2, iWVWebView, embedViewConfig)) {
                    commitEVSuccessLog(str2, iWVWebView);
                    return baseEmbedView;
                }
                commitEVFailLog(str2, iWVWebView, 1);
                TaoLog.m19e("WVEVManager", "type check error, required type:[" + baseEmbedView.getViewType() + "], real type:[" + str2 + "]");
            } else {
                commitEVFailLog(str2, iWVWebView, 2);
                TaoLog.m19e("WVEVManager", "no class found");
            }
        } catch (Throwable th) {
            commitEVFailLog(str2, iWVWebView, 3);
            TaoLog.m19e("WVEVManager", "create embed view error, type:" + str2 + " | msg:" + th.getMessage());
        }
        return null;
    }

    public static BaseEmbedView createEV(String str, String str2, IWVWebView iWVWebView, EmbedViewConfig embedViewConfig, IEmbedViewContainer iEmbedViewContainer) {
        Class<?> clsLoadClass;
        WVEmbedViewInfo ev = getEv(str2);
        if (ev == null) {
            commitEVFailLog(str2, iWVWebView, -1);
            TaoLog.m19e("WVEVManager", "no register view with type:[" + str2 + "]");
            return null;
        }
        try {
            ClassLoader classLoader = ev.getClassLoader();
            if (classLoader == null) {
                clsLoadClass = Class.forName(ev.getClassName());
            } else {
                clsLoadClass = classLoader.loadClass(ev.getClassName());
            }
            if (clsLoadClass != null && BaseEmbedView.class.isAssignableFrom(clsLoadClass)) {
                BaseEmbedView baseEmbedView = (BaseEmbedView) clsLoadClass.newInstance();
                if (baseEmbedView.init(str, str2, iWVWebView, embedViewConfig, iEmbedViewContainer)) {
                    commitEVSuccessLog(str2, iWVWebView);
                    return baseEmbedView;
                }
                commitEVFailLog(str2, iWVWebView, 1);
                TaoLog.m19e("WVEVManager", "type check error, required type:[" + baseEmbedView.getViewType() + "], real type:[" + str2 + "]");
            } else {
                commitEVFailLog(str2, iWVWebView, 2);
                TaoLog.m19e("WVEVManager", "no class found");
            }
        } catch (Throwable th) {
            commitEVFailLog(str2, iWVWebView, 3);
            TaoLog.m19e("WVEVManager", "create embed view error, type:" + str2 + " | msg:" + th.getMessage());
        }
        return null;
    }

    public static void commitEVSuccessLog(final String str, final IWVWebView iWVWebView) {
        Runnable runnable = new Runnable() { // from class: android.taobao.windvane.embed.WVEVManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IWVWebView iWVWebView2 = iWVWebView;
                    AppMonitorUtil.commitSuccess("EmbedView", str + "|" + (iWVWebView2 != null ? iWVWebView2.getUrl() : null));
                } catch (Throwable th) {
                    TaoLog.m19e("WVEVManager", "commit ev log fail" + th.getMessage());
                }
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static void commitEVFailLog(final String str, final IWVWebView iWVWebView, final int i) {
        Runnable runnable = new Runnable() { // from class: android.taobao.windvane.embed.WVEVManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IWVWebView iWVWebView2 = iWVWebView;
                    AppMonitorUtil.commitFail("EmbedView", i, str, iWVWebView2 != null ? iWVWebView2.getUrl() : null);
                } catch (Throwable th) {
                    TaoLog.m19e("WVEVManager", "commit ev log fail" + th.getMessage());
                }
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static class WVEmbedViewInfo {
        public ClassLoader classLoader;
        public String className;

        public WVEmbedViewInfo(String str, ClassLoader classLoader) {
            this.className = str;
            this.classLoader = classLoader;
        }

        public ClassLoader getClassLoader() {
            return this.classLoader;
        }

        public String getClassName() {
            return this.className;
        }
    }
}
