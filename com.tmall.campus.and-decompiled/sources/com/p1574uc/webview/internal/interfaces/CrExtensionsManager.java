package com.p1574uc.webview.internal.interfaces;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.Sdk2CoreHost;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public class CrExtensionsManager implements IExtender {

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public interface ExtenderID {
        public static final int SUPPORT_FEATURE = 1724422726;
    }

    public void doAction(String str, Map<String, Object> map) {
    }

    public void installCrxExtension(String str, Map<String, Object> map) {
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public boolean isEnabled() {
        return false;
    }

    public void notifyActiveWebViewChanged(WebView webView, Map<String, Object> map) {
    }

    public void uninstallExtension(String str, Map<String, Object> map) {
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile CrExtensionsManager sInstance;

        public static CrExtensionsManager get() {
            if (sInstance != null) {
                return sInstance;
            }
            synchronized (Instance.class) {
                if (sInstance != null) {
                    return sInstance;
                }
                try {
                    Object objInvoke = Sdk2CoreHost.impl().invoke(8, null);
                    if (objInvoke instanceof CrExtensionsManager) {
                        sInstance = (CrExtensionsManager) objInvoke;
                    } else {
                        sInstance = new CrExtensionsManager();
                    }
                } catch (Throwable th) {
                    Log.m81522w("CrExtensionsManager", "get failed", th);
                }
                return sInstance;
            }
        }
    }

    public CrExtensionInfo[] getAllExtensions(Map<String, Object> map) {
        return new CrExtensionInfo[0];
    }

    public void getAllExtensions(Map<String, Object> map, ValueCallback<CrExtensionInfo[]> valueCallback) {
        if (valueCallback != null) {
            valueCallback.onReceiveValue(new CrExtensionInfo[0]);
        }
    }

    public boolean supportFeature(int i) {
        Object objInvoke = invoke(ExtenderID.SUPPORT_FEATURE, new Object[]{Integer.valueOf(i)});
        if (objInvoke == null || !(objInvoke instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objInvoke).booleanValue();
    }
}
