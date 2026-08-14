package com.meishu.sdk.core.webview;

import android.webkit.ValueCallback;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.r */
/* JADX INFO: compiled from: WebViewUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16182r extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f60450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16181q f60451b;

    /* JADX INFO: renamed from: com.meishu.sdk.core.webview.r$a */
    /* JADX INFO: compiled from: WebViewUtil.java */
    public class a implements ValueCallback<String> {
        public a(C16182r c16182r) {
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(String str) {
            LogUtil.m71802e("WebViewUtil", "onReceiveValue:" + str);
        }
    }

    public C16182r(C16181q c16181q, String str) {
        this.f60451b = c16181q;
        this.f60450a = str;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            this.f60451b.f60442a.evaluateJavascript(String.format("javascript:window.ADMateJSBridge.updateTempState('%s')", this.f60450a), new a(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
