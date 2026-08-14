package com.kwad.components.core.page.p1025d.p1026a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1022a.InterfaceC13847a;
import com.kwad.components.core.page.p1022a.InterfaceC13848b;
import com.kwad.components.core.page.p1025d.p1026a.C13860f;
import com.kwad.components.core.webview.jshandler.InterfaceC14060b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.mvp.AbstractC15470a;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13856b extends AbstractC15470a {

    @NonNull
    public AdWebViewActivityProxy.C13832a adC;
    public WebView aea;

    @Nullable
    public InterfaceC13848b aeb;

    @Nullable
    public KsAdWebView.InterfaceC15222c aec;

    @Nullable
    public C13860f.a aed;

    @Nullable
    @Deprecated
    public InterfaceC14060b aee;

    @Nullable
    public InterfaceC13847a aef;
    public ViewOnClickListenerC13571a aeg;
    public boolean aeh = false;
    public boolean aei = false;

    @NonNull
    public AdTemplate mAdTemplate;

    @NonNull
    public KsAdWebView mAdWebView;
    public boolean mAutoShow;

    @NonNull
    public Context mContext;
    public String mH5AuthUrl;

    @Nullable
    public String mPageTitle;

    @NonNull
    public String mPageUrl;

    @NonNull
    public ViewGroup mRootContainer;
    public boolean mShowPermission;

    @Nullable
    public InterfaceC15250b mWebCardCloseListener;

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        this.aec = null;
        this.aed = null;
        this.mWebCardCloseListener = null;
        this.aee = null;
    }

    /* JADX INFO: renamed from: tV */
    public final boolean m64223tV() {
        return this.mShowPermission;
    }

    /* JADX INFO: renamed from: a */
    public final void m64221a(KsAdWebView.InterfaceC15222c interfaceC15222c) {
        this.aec = interfaceC15222c;
    }

    /* JADX INFO: renamed from: a */
    public final void m64219a(C13860f.a aVar) {
        this.aed = aVar;
    }

    public final void setWebCardCloseListener(@Nullable InterfaceC15250b interfaceC15250b) {
        this.mWebCardCloseListener = interfaceC15250b;
    }

    public final void setH5AuthListener(@Nullable InterfaceC13847a interfaceC13847a) {
        this.aef = interfaceC13847a;
    }

    /* JADX INFO: renamed from: aU */
    private void m64218aU(boolean z) {
        this.aei = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m64222a(boolean z, View view) {
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null && ksAdWebView.canGoBack()) {
            this.mAdWebView.goBack();
            if (z) {
                C14552c.m67162cv(this.mAdTemplate);
                return;
            }
            return;
        }
        InterfaceC13848b interfaceC13848b = this.aeb;
        if (interfaceC13848b != null) {
            interfaceC13848b.mo64153tQ();
        }
    }

    /* JADX INFO: renamed from: uk */
    public final boolean m64225uk() {
        return this.aei;
    }

    /* JADX INFO: renamed from: a */
    public final void m64220a(InterfaceC14060b interfaceC14060b) {
        this.aee = interfaceC14060b;
        m64218aU(true);
    }

    /* JADX INFO: renamed from: ul */
    public final void m64226ul() {
        this.aee = null;
        m64218aU(false);
    }

    /* JADX INFO: renamed from: uc */
    public final void m64224uc() {
        InterfaceC14060b interfaceC14060b = this.aee;
        if (interfaceC14060b != null) {
            interfaceC14060b.mo64276ux();
        }
    }

    /* JADX INFO: renamed from: um */
    public final boolean m64227um() {
        return !m64223tV();
    }
}
