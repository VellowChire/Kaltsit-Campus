package com.kwad.components.core.webview.p1039a;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.WorkerThread;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15612ce;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14014a {

    /* JADX INFO: renamed from: QS */
    private C13609d f59422QS;
    private WebView ade;
    private boolean aow;
    private KsAppDownloadListener aph;
    private int api = -100;
    private int apj = 0;

    /* JADX INFO: renamed from: fi */
    private C15229b f59423fi;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.a.a$a */
    @KsJson
    public static final class a extends C15131a {
        public String packageName;
        public String url;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.a.a$b */
    @KsJson
    public static final class b extends C15131a {
        public int progress;
        public int status;
    }

    public C14014a(WebView webView, C15229b c15229b) {
        this.ade = webView;
        this.mAdTemplate = c15229b.getAdTemplate();
        this.f59423fi = c15229b;
    }

    /* JADX INFO: renamed from: r */
    private synchronized void m64930r(String str, String str2) {
        this.f59422QS = new C13609d(this.mAdTemplate, null, str, str2);
        if (this.aph == null) {
            KsAppDownloadListener ksAppDownloadListenerM64933yr = m64933yr();
            this.aph = ksAppDownloadListenerM64933yr;
            this.f59422QS.m63299b(ksAppDownloadListenerM64933yr);
        }
    }

    @JavascriptInterface
    public final int getDownLoadStatus(String str, String str2) {
        if (m64932s(str, str2)) {
            return 0;
        }
        if (this.f59422QS == null) {
            m64930r(str, str2);
        }
        return this.f59422QS.m63313qn();
    }

    @JavascriptInterface
    public final int getProgress(String str, String str2) {
        if (m64932s(str, str2)) {
            return 0;
        }
        if (this.f59422QS == null) {
            m64930r(str, str2);
        }
        return this.apj;
    }

    @JavascriptInterface
    @WorkerThread
    public final void handleAdClick(final String str) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.a.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14014a.this.m64928bA(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bA */
    public void m64928bA(String str) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            if (m64932s(aVar.url, aVar.packageName)) {
                return;
            }
            if (this.f59422QS == null) {
                m64930r(aVar.url, aVar.packageName);
            }
            C13606a.a aVarM63224av = new C13606a.a(this.f59423fi.ade.getContext()).m63221as(true).m63222at(false).m63206aJ(this.mAdTemplate).m63224av(false);
            if (this.f59422QS.m63324w(aVarM63224av)) {
                return;
            }
            this.f59422QS.m63304d(this.aph);
            this.f59422QS.m63323v(aVarM63224av);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m64932s(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2);
    }

    /* JADX INFO: renamed from: yr */
    private KsAppDownloadListener m64933yr() {
        return new AbstractC15004a() { // from class: com.kwad.components.core.webview.a.a.2
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                C14014a.this.m64931s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (i == 0) {
                    C14014a.this.m64931s(1, 0);
                } else {
                    C14014a.this.m64931s(2, i);
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                C14014a.this.m64931s(8, 100);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                C14014a.this.m64931s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                C14014a.this.m64931s(12, 100);
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                C14014a.this.m64931s(4, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m64931s(int i, int i2) {
        this.apj = i2;
        if (this.api != i) {
            this.api = i;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            m64929q("onDownLoadStatusCallback", sb.toString());
        }
    }

    /* JADX INFO: renamed from: q */
    private void m64929q(String str, String str2) {
        WebView webView;
        if (this.aow || TextUtils.isEmpty(str) || (webView = this.ade) == null) {
            return;
        }
        C15612ce.m71326a(webView, str, str2);
    }

    public final void destroy() {
        this.aow = true;
        C13609d c13609d = this.f59422QS;
        if (c13609d != null) {
            c13609d.m63302c(this.aph);
        }
    }
}
