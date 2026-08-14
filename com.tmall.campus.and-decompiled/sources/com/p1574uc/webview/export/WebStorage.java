package com.p1574uc.webview.export;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IWebStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebStorage {
    private static HashMap<Integer, WebStorage> sInstances;
    private IWebStorage mWebStorage;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class Origin {
        private String mOrigin;
        private long mQuota;
        private long mUsage;

        public Origin(String str, long j, long j2) {
            this.mOrigin = str;
            this.mQuota = j;
            this.mUsage = j2;
        }

        public Origin(String str, long j) {
            this.mUsage = 0L;
            this.mOrigin = str;
            this.mQuota = j;
        }

        public Origin(String str) {
            this.mQuota = 0L;
            this.mUsage = 0L;
            this.mOrigin = str;
        }

        public String getOrigin() {
            return this.mOrigin;
        }

        public long getQuota() {
            return this.mQuota;
        }

        public long getUsage() {
            return this.mUsage;
        }
    }

    private WebStorage(IWebStorage iWebStorage) {
        this.mWebStorage = iWebStorage;
    }

    public void getOrigins(ValueCallback<Map> valueCallback) {
        this.mWebStorage.getOrigins(valueCallback);
    }

    public void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.mWebStorage.getUsageForOrigin(str, valueCallback);
    }

    public void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.mWebStorage.getQuotaForOrigin(str, valueCallback);
    }

    @Deprecated
    public void setQuotaForOrigin(String str, long j) {
        this.mWebStorage.setQuotaForOrigin(str, j);
    }

    public void deleteOrigin(String str) {
        this.mWebStorage.deleteOrigin(str);
    }

    public void deleteAllData() {
        this.mWebStorage.deleteAllData();
    }

    public static WebStorage getInstance() {
        return getInstance(C23766e.m81795a());
    }

    public static WebStorage getInstance(WebView webView) {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized WebStorage getInstance(int i) throws RuntimeException {
        WebStorage webStorage;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            webStorage = sInstances.get(Integer.valueOf(i));
            if (webStorage == null) {
                webStorage = new WebStorage(C23763b.m81785d(i));
                sInstances.put(Integer.valueOf(i), webStorage);
            }
        } catch (Throwable th) {
            throw th;
        }
        return webStorage;
    }

    public String toString() {
        return "WebStorage@" + hashCode() + "[" + this.mWebStorage + "]";
    }
}
