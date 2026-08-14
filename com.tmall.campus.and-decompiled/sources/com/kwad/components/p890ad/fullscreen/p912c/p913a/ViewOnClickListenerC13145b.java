package com.kwad.components.p890ad.fullscreen.p912c.p913a;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15135d;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13145b extends C13385b implements View.OnClickListener {

    /* JADX INFO: renamed from: kA */
    private TextView f55697kA;

    /* JADX INFO: renamed from: kB */
    private String f55698kB;

    /* JADX INFO: renamed from: kC */
    private long f55699kC;

    /* JADX INFO: renamed from: kf */
    private C14012m f55700kf = new C14012m() { // from class: com.kwad.components.ad.fullscreen.c.a.b.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            ViewOnClickListenerC13145b.this.m60005n(j2);
        }
    };
    private C13609d mApkDownloadHelper;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55697kA = (TextView) findViewById(C14385R.id.ksad_detail_call_btn);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m60002ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m60002ds() {
        this.f55699kC = C15135d.m69149eA(this.mAdTemplate);
        String strM69150eB = C15135d.m69150eB(this.mAdTemplate);
        this.f55698kB = strM69150eB;
        if (TextUtils.isEmpty(strM69150eB)) {
            return;
        }
        C13290g c13290g = this.f57143uj;
        this.mApkDownloadHelper = c13290g.mApkDownloadHelper;
        c13290g.f56633sz.m61281a(this.f55700kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        if (TextUtils.isEmpty(this.f55698kB)) {
            return;
        }
        this.f57143uj.f56633sz.m61283b(this.f55700kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.f55697kA = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m60005n(long j) {
        if (j >= this.f55699kC) {
            m60003dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m60003dt() {
        if (this.f55697kA.getVisibility() == 0) {
            return;
        }
        this.f55697kA.setText(C15135d.m69150eB(this.mAdTemplate));
        this.f55697kA.setVisibility(0);
        this.f55697kA.setOnClickListener(this);
        m60004du();
    }

    /* JADX INFO: renamed from: du */
    private void m60004du() {
        C14552c.m67139b(this.mAdTemplate, 18, this.f57143uj.mReportExtData);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f55697kA) {
            C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63209aM(40).m63208aL(1).m63221as(false).m63216ap(this.f57143uj.m61085gU()).m63210aN(1).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.fullscreen.c.a.b.2
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13145b.this.notifyAdClick();
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        C14552c.m67132a(this.mAdTemplate, new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(40), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }
}
