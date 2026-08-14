package com.anythink.core.basead.p106ui.web;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.anythink.core.basead.p106ui.p107a.C4474a;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.res.C5094d;

/* JADX INFO: loaded from: classes2.dex */
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: b */
    private static boolean f10466b = false;

    /* JADX INFO: renamed from: a */
    protected boolean f10467a;

    /* JADX INFO: renamed from: a */
    private static void m7481a(Context context) {
    }

    public BaseWebView(Context context) {
        super(context);
        m7480a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m7480a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m7480a();
    }

    /* JADX INFO: renamed from: a */
    private void m7480a() {
        m7483c();
        C4474a.m7475a(this);
        C5201o.m14613a(this);
        if (f10466b) {
            return;
        }
        m7481a(getContext());
        f10466b = true;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, C4571u.m8354a(getContext()).m8362b());
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f10467a) {
            return;
        }
        this.f10467a = true;
        C5180ak.m14359a((View) this);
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

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: b */
    private void m7482b() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setCacheMode(-1);
    }

    /* JADX INFO: renamed from: c */
    private void m7483c() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    public boolean isDestroyed() {
        return this.f10467a;
    }
}
