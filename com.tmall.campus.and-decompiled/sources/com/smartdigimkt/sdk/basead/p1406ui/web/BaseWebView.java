package com.smartdigimkt.sdk.basead.p1406ui.web;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.anythink.core.common.res.C5094d;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.p1372n2.C18341w;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19246j;

/* JADX INFO: loaded from: classes6.dex */
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: b */
    public static boolean f69853b = false;

    /* JADX INFO: renamed from: a */
    public boolean f69854a;

    public BaseWebView(Context context) {
        super(context);
        mo77850a();
    }

    /* JADX INFO: renamed from: a */
    public void mo77850a() {
        Looper.myLooper();
        Looper.getMainLooper();
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
        setWebChromeClient(new C18341w(null));
        AbstractC19246j.m78319a(this);
        if (f69853b) {
            return;
        }
        getContext();
        f69853b = true;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f69854a) {
            return;
        }
        this.f69854a = true;
        AbstractC19107d.m78052a(this);
        stopLoading();
        setWebChromeClient(null);
        setWebViewClient(null);
        clearHistory();
        clearCache(true);
        getSettings().setJavaScriptEnabled(false);
        loadUrl(C5094d.f16966a);
        removeAllViews();
        super.destroy();
    }

    public boolean isDestroyed() {
        return this.f69854a;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC18344z.m77357a(this);
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo77850a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo77850a();
    }
}
