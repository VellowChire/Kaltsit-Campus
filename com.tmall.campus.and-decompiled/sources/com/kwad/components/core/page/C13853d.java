package com.kwad.components.core.page;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1005n.AbstractC13776d;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1022a.InterfaceC13848b;
import com.kwad.components.core.page.p1025d.p1026a.C13856b;
import com.kwad.components.core.page.p1025d.p1026a.C13857c;
import com.kwad.components.core.page.p1025d.p1026a.C13858d;
import com.kwad.components.core.page.p1025d.p1026a.C13859e;
import com.kwad.components.core.page.p1025d.p1026a.C13860f;
import com.kwad.components.core.page.p1025d.p1026a.C13861g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.page.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13853d extends AbstractC13776d<C13856b> {
    private AdWebViewActivityProxy.C13832a adC;
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private boolean mAutoShow;
    private Context mContext;
    private String mH5AuthUrl;
    private InterfaceC13848b mLandPageViewListener;
    private String mPageTitle;
    private String mPageUrl;
    private boolean mShowPermission;
    private InterfaceC15250b mWebCardCloseListener;

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final void initData() {
    }

    public C13853d(Context context) {
        super(context);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public void mo59078a(@NonNull ViewGroup viewGroup) {
        this.mAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_video_webview);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        KsAdWebView ksAdWebView = this.mAdWebView;
        if (ksAdWebView != null) {
            ksAdWebView.release();
            this.mAdWebView = null;
        }
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public int getLayoutId() {
        return C14385R.layout.ksad_activity_ad_webview;
    }

    /* JADX INFO: renamed from: b */
    public static C13853d m64200b(Context context, AdWebViewActivityProxy.C13832a c13832a) {
        C13853d c13853d = new C13853d(context);
        c13853d.m64201c(context, c13832a);
        return c13853d;
    }

    /* JADX INFO: renamed from: c */
    public final void m64201c(Context context, AdWebViewActivityProxy.C13832a c13832a) {
        this.adC = c13832a;
        this.mContext = context;
        this.mAdTemplate = c13832a.getAdTemplate();
        this.mPageUrl = c13832a.m64168tT();
        this.mH5AuthUrl = c13832a.m64173tY();
        this.mPageTitle = c13832a.m64167tS();
        this.mShowPermission = c13832a.m64170tV();
        this.mAutoShow = c13832a.m64172tX();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: ub */
    public C13856b mo59082an() {
        C13856b c13856b = new C13856b();
        c13856b.mContext = this.mContext;
        c13856b.mAdTemplate = this.mAdTemplate;
        c13856b.adC = this.adC;
        c13856b.mPageTitle = this.mPageTitle;
        c13856b.mPageUrl = this.mPageUrl;
        c13856b.mH5AuthUrl = this.mH5AuthUrl;
        c13856b.mAutoShow = this.mAutoShow;
        c13856b.mShowPermission = this.mShowPermission;
        c13856b.aeb = this.mLandPageViewListener;
        c13856b.setWebCardCloseListener(this.mWebCardCloseListener);
        c13856b.mRootContainer = this.f59332oC;
        return c13856b;
    }

    public void setLandPageViewListener(InterfaceC13848b interfaceC13848b) {
        this.mLandPageViewListener = interfaceC13848b;
    }

    public void setWebCardCloseListener(InterfaceC15250b interfaceC15250b) {
        this.mWebCardCloseListener = interfaceC15250b;
        if (this.mAdWebView != null || interfaceC15250b == null) {
            return;
        }
        interfaceC15250b.mo64152b(null);
    }

    public boolean getCanInterceptBackClick() {
        return ((C13856b) this.mPresenter.m70400SB()).m64225uk();
    }

    /* JADX INFO: renamed from: uc */
    public final void m64202uc() {
        ((C13856b) this.mPresenter.m70400SB()).m64224uc();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13860f());
        presenter.m70401a(new C13859e());
        if (C15136e.m69156S(((C13856b) this.abm).mAdTemplate)) {
            presenter.m70401a(new C13857c());
        }
        if (C15132a.m68811aU(C15136e.m69168eO(((C13856b) this.abm).mAdTemplate)) && C13935a.m64598wm().m64610ws() && C13935a.m64598wm().m64605wn() == 1) {
            presenter.m70401a(new C13858d());
        }
        presenter.m70401a(new C13861g());
        return presenter;
    }
}
