package com.kwad.components.p890ad.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d;
import com.kwad.components.p890ad.nativead.p933a.C13224b;
import com.kwad.components.p890ad.nativead.p934b.C13227b;
import com.kwad.components.p890ad.nativead.p934b.C13228c;
import com.kwad.components.p890ad.nativead.p934b.C13229d;
import com.kwad.components.p890ad.nativead.p934b.C13230e;
import com.kwad.components.p890ad.nativead.p934b.C13232g;
import com.kwad.components.p890ad.nativead.p934b.C13235j;
import com.kwad.components.p890ad.nativead.p934b.C13236k;
import com.kwad.components.p890ad.nativead.p934b.ViewOnClickListenerC13226a;
import com.kwad.components.p890ad.nativead.p934b.ViewOnClickListenerC13231f;
import com.kwad.components.p890ad.nativead.p934b.ViewOnClickListenerC13233h;
import com.kwad.components.p890ad.nativead.p934b.ViewOnClickListenerC13234i;
import com.kwad.components.p890ad.nativead.p936d.C13240a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15627o;
import com.kwad.sdk.widget.InterfaceC15653l;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13243f extends KSFrameLayout {

    /* JADX INFO: renamed from: eW */
    private InterfaceC15653l f56460eW;

    /* JADX INFO: renamed from: fx */
    private C14205c f56461fx;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private DetailVideoView mDetailVideoView;
    private Presenter mPresenter;

    /* JADX INFO: renamed from: pD */
    private DialogInterfaceOnDismissListenerC13239d.a f56462pD;

    /* JADX INFO: renamed from: pR */
    private AdBasePvFrameLayout f56463pR;

    /* JADX INFO: renamed from: pW */
    private C13224b f56464pW;

    /* JADX INFO: renamed from: pX */
    public C13240a f56465pX;

    /* JADX INFO: renamed from: pY */
    private KsAdVideoPlayConfig f56466pY;

    /* JADX INFO: renamed from: pZ */
    private boolean f56467pZ;

    /* JADX INFO: renamed from: pv */
    private KsNativeAd.VideoPlayListener f56468pv;

    /* JADX INFO: renamed from: qa */
    private boolean f56469qa;

    public C13243f(@NonNull Context context) {
        this(context, null);
    }

    private C13243f(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private C13243f(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.f56467pZ = false;
        this.f56469qa = false;
        this.f56460eW = new InterfaceC15653l() { // from class: com.kwad.components.ad.nativead.f.1
            @Override // com.kwad.sdk.widget.InterfaceC15653l
            /* JADX INFO: renamed from: aZ */
            public final void mo59322aZ() {
                C15627o.m71408fr(C13243f.this.mAdTemplate);
            }
        };
        m60856B(context);
    }

    /* JADX INFO: renamed from: g */
    public final void m60864g(int i, int i2) {
        if (i == 0) {
            this.f56469qa = true;
        }
        if (i2 == 0) {
            this.f56467pZ = true;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m60856B(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_native_video_layout, this);
        AdBasePvFrameLayout adBasePvFrameLayout = (AdBasePvFrameLayout) findViewById(C14385R.id.ksad_root_container);
        this.f56463pR = adBasePvFrameLayout;
        DetailVideoView detailVideoView = (DetailVideoView) adBasePvFrameLayout.findViewById(C14385R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.setAd(true);
        this.f56461fx = new C13244g(getParent() == null ? this : (View) getParent());
    }

    public final void setInnerAdInteractionListener(DialogInterfaceOnDismissListenerC13239d.a aVar) {
        this.f56462pD = aVar;
    }

    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.f56468pv = videoPlayListener;
    }

    public final void setPlayState(int i) {
        C13240a c13240a = this.f56465pX;
        if (c13240a != null) {
            c13240a.m60799af(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60863a(@NonNull AdTemplate adTemplate, @Nullable C13609d c13609d, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.mAdTemplate = adTemplate;
        this.mApkDownloadHelper = c13609d;
        this.f56466pY = ksAdVideoPlayConfig;
        this.f56463pR.setVisibleListener(this.f56460eW);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        if (this.f56465pX == null) {
            if (this.f56461fx == null) {
                this.f56461fx = new C13244g(getParent() == null ? this : (View) getParent());
            }
            this.f56465pX = new C13240a(this.mAdTemplate, this.f56461fx, this.mDetailVideoView, this.f56466pY);
        }
        this.f56464pW = m60862fC();
        Presenter presenterM60859bJ = m60859bJ();
        this.mPresenter = presenterM60859bJ;
        presenterM60859bJ.m70398N(this.f56463pR);
        this.mPresenter.m70404q(this.f56464pW);
        C14205c c14205c = this.f56461fx;
        if (c14205c != null) {
            c14205c.m65462Aa();
        }
        this.f56465pX.m60800bu();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.nativead.f.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13243f.this.f56461fx != null) {
                    C13243f.this.f56461fx.release();
                }
                C13240a c13240a = C13243f.this.f56465pX;
                if (c13240a != null) {
                    c13240a.m60801bw();
                }
                if (C13243f.this.f56464pW != null) {
                    C13243f.this.f56464pW.release();
                }
                if (C13243f.this.mPresenter != null) {
                    C13243f.this.mPresenter.destroy();
                }
            }
        });
    }

    /* JADX INFO: renamed from: fC */
    private C13224b m60862fC() {
        C13224b c13224b = new C13224b();
        c13224b.f56231pR = this.f56463pR;
        AdTemplate adTemplate = this.mAdTemplate;
        c13224b.mAdTemplate = adTemplate;
        c13224b.f56230pD = this.f56462pD;
        c13224b.f56233pv = this.f56468pv;
        if (C15132a.m68802aL(C15136e.m69168eO(adTemplate))) {
            C13609d c13609d = this.mApkDownloadHelper;
            if (c13609d == null) {
                c13224b.mApkDownloadHelper = new C13609d(this.mAdTemplate);
            } else {
                c13609d.m63312ql();
                c13224b.mApkDownloadHelper = this.mApkDownloadHelper;
            }
        }
        c13224b.f56235qd = this.f56469qa;
        c13224b.f56234qc = this.f56467pZ;
        c13224b.f56232pX = this.f56465pX;
        return c13224b;
    }

    /* JADX INFO: renamed from: bJ */
    private Presenter m60859bJ() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13230e());
        presenter.m70401a(new C13228c());
        presenter.m70401a(new ViewOnClickListenerC13234i());
        presenter.m70401a(new C13235j());
        presenter.m70401a(new C13229d());
        presenter.m70401a(new C13227b());
        presenter.m70401a(new C13236k());
        presenter.m70401a(new ViewOnClickListenerC13226a(this.f56466pY));
        presenter.m70401a(new C13232g());
        if (C15132a.m68802aL(C15136e.m69168eO(this.mAdTemplate))) {
            presenter.m70401a(new ViewOnClickListenerC13231f());
        } else {
            presenter.m70401a(new ViewOnClickListenerC13233h());
        }
        return presenter;
    }
}
