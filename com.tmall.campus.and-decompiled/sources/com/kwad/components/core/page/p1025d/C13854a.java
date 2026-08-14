package com.kwad.components.core.page.p1025d;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.InnerEcUserLoginBindInfo;
import com.kwad.components.core.innerEc.InterfaceC13634c;
import com.kwad.components.core.innerEc.local.C13752a;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a;
import com.kwad.components.core.page.p1025d.p1026a.C13856b;
import com.kwad.components.core.page.p1025d.p1026a.C13860f;
import com.kwad.components.core.webview.jshandler.p1041a.InterfaceC14030c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1133a.C15228c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13854a extends AbstractC13855a implements InterfaceC13634c, InterfaceC14030c {
    public AdWebViewActivityProxy.C13832a adC;
    private boolean adK = false;
    private volatile boolean adL = false;
    public AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private ViewOnClickListenerC13571a mTitleBarHelper;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m64204a(C13854a c13854a, boolean z) {
        c13854a.adL = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_video_webview_h5auth);
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13856b c13856b = this.adZ;
        this.adC = c13856b.adC;
        this.mAdTemplate = c13856b.mAdTemplate;
        m64215uf();
        m64210fA();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14994c.m68247d("H5AuthLoadPresenter", "onUnbind hasGetCode: " + this.adL);
        if (this.adL) {
            return;
        }
        C14552c.m67135a(this.mAdTemplate, AtomString.ATOM_reject, "h5", 0);
        C13752a.m63900g(this.mAdTemplate, "h5");
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.d.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13854a.this.adZ.aef != null) {
                    C13854a.this.adZ.aef.mo64151tP();
                }
            }
        });
    }

    /* JADX INFO: renamed from: uf */
    private void m64215uf() {
        ViewOnClickListenerC13571a viewOnClickListenerC13571a = new ViewOnClickListenerC13571a(this.adZ.mRootContainer);
        this.mTitleBarHelper = viewOnClickListenerC13571a;
        viewOnClickListenerC13571a.m62981a(new C13572b("授权登录"));
        this.mTitleBarHelper.m62982ak(true);
        this.mTitleBarHelper.m62983al(false);
        this.mTitleBarHelper.m62980a(new ViewOnClickListenerC13571a.a() { // from class: com.kwad.components.core.page.d.a.2
            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: w */
            public final void mo62985w(View view) {
                C14994c.m68247d("H5AuthLoadPresenter", "onBackClicked");
                C13854a.this.getActivity().onBackPressed();
            }

            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: x */
            public final void mo62986x(View view) {
                C14994c.m68247d("H5AuthLoadPresenter", "onCloseClicked");
                C13854a.this.getActivity().finish();
            }
        });
        this.mTitleBarHelper.m62984ib().setVisibility(0);
        this.adZ.m64219a(new C13860f.a() { // from class: com.kwad.components.core.page.d.a.3
            @Override // com.kwad.components.core.page.p1025d.p1026a.C13860f.a
            /* JADX INFO: renamed from: bx */
            public final void mo64217bx(int i) {
                C13854a.this.mTitleBarHelper.m62984ib().setVisibility(0);
            }
        });
    }

    /* JADX INFO: renamed from: fA */
    private void m64210fA() {
        C15228c c15228c = new C15228c() { // from class: com.kwad.components.core.page.d.a.4
            @Override // com.kwad.sdk.core.webview.p1133a.C15228c, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                C14994c.m68256w("KsAdWebViewClient", "shouldOverrideUrlLoading url=" + str);
                if (!TextUtils.isEmpty(C14969e.m68169KU()) && str.contains(C14969e.m68169KU())) {
                    if (C13637f.m63454a(str, C13854a.this)) {
                        C13854a.m64204a(C13854a.this, true);
                        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.d.a.4.1
                            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                            public final void doTask() {
                                if (C13854a.this.adZ.aef != null) {
                                    C13854a.this.adZ.aef.mo64149tN();
                                }
                            }
                        });
                    } else {
                        C14552c.m67135a(C13854a.this.mAdTemplate, "fail", "h5", 0);
                        C13854a.this.mo63432rc();
                        C13752a.m63899f(C13854a.this.mAdTemplate, "h5");
                    }
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        };
        c15228c.setClientConfig(this.mAdWebView.getClientConfig());
        this.mAdWebView.setWebViewClient(c15228c);
        this.mAdWebView.setVisibility(0);
        C14994c.m68247d("H5AuthLoadPresenter", "loadUrl url: " + this.adZ.mH5AuthUrl);
        this.mAdWebView.loadUrl(this.adZ.mH5AuthUrl);
        this.mAdWebView.onActivityCreate();
    }

    @Override // com.kwad.components.core.webview.jshandler.p1041a.InterfaceC14030c
    /* JADX INFO: renamed from: ug */
    public final void mo64216ug() {
        Activity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.kwad.components.core.innerEc.InterfaceC13634c
    /* JADX INFO: renamed from: a */
    public final void mo63431a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
        C14552c.m67135a(this.mAdTemplate, "success", "h5", 1);
        C13752a.m63897aQ("h5");
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.d.a.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13854a.this.adZ.aef != null) {
                    C13854a.this.adZ.aef.mo64150tO();
                }
            }
        });
    }

    @Override // com.kwad.components.core.innerEc.InterfaceC13634c
    /* JADX INFO: renamed from: rc */
    public final void mo63432rc() {
        mo64216ug();
        C14552c.m67135a(this.mAdTemplate, "fail", "h5", 0);
        C13752a.m63899f(this.mAdTemplate, "h5");
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.d.a.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13854a.this.adZ.aef != null) {
                    C13854a.this.adZ.aef.mo64148aP(C13854a.this.adL);
                }
            }
        });
    }
}
