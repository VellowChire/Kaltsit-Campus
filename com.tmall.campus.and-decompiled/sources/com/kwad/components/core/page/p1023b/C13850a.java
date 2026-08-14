package com.kwad.components.core.page.p1023b;

import android.webkit.WebView;
import com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.page.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13850a extends AbstractC13855a {
    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14994c.m68256w("MerchantWebViewPresenter", "onBind mCallerContext.mPageUrl:  " + this.adZ.mPageUrl);
        WebView webView = this.adZ.aea;
        if (webView != null) {
            try {
                C14994c.m68256w("MerchantWebViewPresenter", "onBind mCallerContext mMerchantWebView classLoader: " + webView.getClass().getClassLoader());
                final String str = this.adZ.mPageUrl;
                C14994c.m68247d("MerchantWebViewPresenter", "onBind delay: 100");
                C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.b.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13850a.this.adZ.aea.loadUrl(str);
                    }
                }, 100L);
            } catch (Throwable th) {
                C14994c.m68256w("MerchantWebViewPresenter", "onBind loadUrl error: " + th.getMessage());
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }
}
