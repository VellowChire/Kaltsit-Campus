package com.kwad.components.core.p976e.p979c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.View;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.core.e.c.a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C13601a extends KSFrameLayout {

    /* JADX INFO: renamed from: Qv */
    private final AlertDialogC13602b f58638Qv;

    /* JADX INFO: renamed from: Qw */
    private final AlertDialogC13602b.b f58639Qw;

    /* JADX INFO: renamed from: Qx */
    private C13604d f58640Qx;

    /* JADX INFO: renamed from: Qy */
    private a f58641Qy;
    private final AdTemplate mAdTemplate;
    private final Context mContext;
    private Presenter mPresenter;
    private final AdBaseFrameLayout mRootContainer;

    /* JADX INFO: renamed from: com.kwad.components.core.e.c.a$a */
    public interface a {
        /* JADX INFO: renamed from: pF */
        void mo63141pF();
    }

    public C13601a(Context context, AlertDialogC13602b alertDialogC13602b, AlertDialogC13602b.b bVar) {
        super(context);
        this.mContext = context;
        this.f58638Qv = alertDialogC13602b;
        this.f58639Qw = bVar;
        this.mAdTemplate = bVar.adTemplate;
        C15668m.inflate(context, C14385R.layout.ksad_download_dialog_layout, this);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
        this.mRootContainer = adBaseFrameLayout;
        m63138b(adBaseFrameLayout, "rootView is null");
        m63138b((KsAdWebView) adBaseFrameLayout.findViewById(C14385R.id.ksad_download_tips_web_card_webView), "webView is null");
    }

    /* JADX INFO: renamed from: b */
    private void m63138b(View view, String str) {
        if (view != null) {
            return;
        }
        throw new RuntimeException("inflateView fail " + str + "\n--viewCount:" + getChildCount() + "\n--context:" + this.mContext.getClass().getName() + "\n--LayoutInflater context: " + LayoutInflater.from(this.mContext).getContext().getClass().getName() + "\n--classloader:" + C13601a.class.getClassLoader().getClass().getName());
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        this.f58640Qx = m63140pE();
        Presenter presenterM63139bJ = m63139bJ();
        this.mPresenter = presenterM63139bJ;
        presenterM63139bJ.m70398N(this.mRootContainer);
        this.mPresenter.m70404q(this.f58640Qx);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        C13604d c13604d = this.f58640Qx;
        if (c13604d != null) {
            c13604d.release();
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
    }

    /* JADX INFO: renamed from: pE */
    private C13604d m63140pE() {
        C13604d c13604d = new C13604d();
        c13604d.f58652Qv = this.f58638Qv;
        c13604d.f58653Qw = this.f58639Qw;
        AdTemplate adTemplate = this.mAdTemplate;
        c13604d.mAdTemplate = adTemplate;
        c13604d.mRootContainer = this.mRootContainer;
        if (C15132a.m68802aL(C15136e.m69168eO(adTemplate))) {
            c13604d.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        }
        return c13604d;
    }

    /* JADX INFO: renamed from: bJ */
    private static Presenter m63139bJ() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new ViewOnClickListenerC13605e());
        return presenter;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a aVar = this.f58641Qy;
        if (aVar != null) {
            aVar.mo63141pF();
        }
    }

    public final void setChangeListener(a aVar) {
        this.f58641Qy = aVar;
    }
}
