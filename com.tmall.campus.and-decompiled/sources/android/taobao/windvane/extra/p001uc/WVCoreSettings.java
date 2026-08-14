package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.webview.CoreEventCallback;
import android.taobao.windvane.webview.CoreEventCallback2;
import android.taobao.windvane.webview.CoreEventCallbackResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WVCoreSettings {
    public static WVCoreSettings instance;
    public List<CoreEventCallback> coreEventCallbacks;
    public List<CoreEventCallback2> coreEventCallbacks2;

    public static WVCoreSettings getInstance() {
        if (instance == null) {
            synchronized (WVCoreSettings.class) {
                try {
                    if (instance == null) {
                        instance = new WVCoreSettings();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void notifyCoreEventCallback2Success() {
        List<CoreEventCallback2> list = this.coreEventCallbacks2;
        if (list != null) {
            Iterator<CoreEventCallback2> it = list.iterator();
            while (it.hasNext()) {
                it.next().onUCCorePrepared();
            }
            this.coreEventCallbacks2.clear();
        }
    }

    public void notifyCoreEventCallback2Fail(CoreEventCallback2 coreEventCallback2, CoreEventCallbackResult coreEventCallbackResult) {
        if (coreEventCallback2 != null) {
            coreEventCallback2.onUCCoreInitFailed(coreEventCallbackResult);
            List<CoreEventCallback2> list = this.coreEventCallbacks2;
            if (list != null) {
                list.remove(coreEventCallback2);
            }
        }
    }

    public void notifyCoreEventCallback2Fail(CoreEventCallbackResult coreEventCallbackResult) {
        List<CoreEventCallback2> list = this.coreEventCallbacks2;
        if (list != null) {
            Iterator<CoreEventCallback2> it = list.iterator();
            while (it.hasNext()) {
                it.next().onUCCoreInitFailed(coreEventCallbackResult);
            }
            this.coreEventCallbacks2.clear();
        }
    }

    public void setCoreEventCallback2(CoreEventCallback2 coreEventCallback2) {
        if (coreEventCallback2 == null) {
            return;
        }
        if (WVCore.getInstance().isUCSupport()) {
            coreEventCallback2.onUCCorePrepared();
            return;
        }
        if (this.coreEventCallbacks2 == null) {
            this.coreEventCallbacks2 = new CopyOnWriteArrayList();
        }
        if (!this.coreEventCallbacks2.contains(coreEventCallback2)) {
            this.coreEventCallbacks2.add(coreEventCallback2);
        }
        try {
            int i = WVUCWebView.webviewIndentifier;
        } catch (Throwable unused) {
        }
    }

    public void setCoreEventCallback(CoreEventCallback coreEventCallback) {
        if (coreEventCallback == null) {
            return;
        }
        if (WVCore.getInstance().isUCSupport()) {
            coreEventCallback.onUCCorePrepared();
            return;
        }
        if (this.coreEventCallbacks == null) {
            if (WVCommonConfig.commonConfig.fixCoreEventCallback) {
                this.coreEventCallbacks = new CopyOnWriteArrayList();
            } else {
                this.coreEventCallbacks = new ArrayList();
            }
        }
        if (!this.coreEventCallbacks.contains(coreEventCallback)) {
            this.coreEventCallbacks.add(coreEventCallback);
        }
        try {
            int i = WVUCWebView.webviewIndentifier;
        } catch (Throwable unused) {
        }
    }
}
