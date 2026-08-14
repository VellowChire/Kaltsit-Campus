package com.p1574uc.webview.internal.android;

import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import com.p1574uc.webview.export.WebStorage;
import com.p1574uc.webview.internal.interfaces.IWebStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.internal.android.m */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23760m implements IWebStorage {

    /* JADX INFO: renamed from: a */
    private WebStorage f74302a = WebStorage.getInstance();

    /* JADX INFO: renamed from: com.uc.webview.internal.android.m$a */
    /* JADX INFO: compiled from: U4Source */
    public class a implements ValueCallback<Map> {

        /* JADX INFO: renamed from: b */
        private ValueCallback<Map> f74304b;

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(Map map) {
            Map map2 = map;
            ValueCallback<Map> valueCallback = this.f74304b;
            if (valueCallback != null) {
                HashMap map3 = new HashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    WebStorage.Origin origin = (WebStorage.Origin) entry.getValue();
                    map3.put(entry.getKey(), new WebStorage.Origin(origin.getOrigin(), origin.getQuota(), origin.getUsage()));
                }
                valueCallback.onReceiveValue(map3);
            }
        }

        public a(ValueCallback<Map> valueCallback) {
            this.f74304b = valueCallback;
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    public final void getOrigins(ValueCallback<Map> valueCallback) {
        this.f74302a.getOrigins(new a(valueCallback));
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    public final void getUsageForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f74302a.getUsageForOrigin(str, valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    public final void getQuotaForOrigin(String str, ValueCallback<Long> valueCallback) {
        this.f74302a.getQuotaForOrigin(str, valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    @Deprecated
    public final void setQuotaForOrigin(String str, long j) {
        this.f74302a.setQuotaForOrigin(str, j);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    public final void deleteOrigin(String str) {
        this.f74302a.deleteOrigin(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebStorage
    public final void deleteAllData() {
        this.f74302a.deleteAllData();
    }
}
