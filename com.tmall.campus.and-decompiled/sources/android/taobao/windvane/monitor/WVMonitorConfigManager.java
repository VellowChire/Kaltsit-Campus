package android.taobao.windvane.monitor;

import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitorConfigManager {
    public static volatile WVMonitorConfigManager instance;
    public WVMonitorConfig config = new WVMonitorConfig();

    public static WVMonitorConfigManager getInstance() {
        if (instance == null) {
            synchronized (WVMonitorConfigManager.class) {
                try {
                    if (instance == null) {
                        instance = new WVMonitorConfigManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public static class PageFinshWVEventListener implements WVEventListener {
        public PageFinshWVEventListener() {
        }

        @Override // android.taobao.windvane.service.WVEventListener
        public WVEventResult onEvent(int i, WVEventContext wVEventContext, Object... objArr) {
            if (i != 1002) {
                return null;
            }
            try {
                double d = WVMonitorConfigManager.getInstance().config.perfCheckSampleRate;
                String str = WVMonitorConfigManager.getInstance().config.perfCheckURL;
                if (TextUtils.isEmpty("scriptUrl") || d <= Math.random()) {
                    return null;
                }
                wVEventContext.webView.evaluateJavascript(String.format("(function(d){var s = d.createElement('script');s.src='%s';d.head.appendChild(s);})(document)", str));
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public void init() {
        WVEventService.getInstance().addEventListener(new PageFinshWVEventListener());
    }
}
