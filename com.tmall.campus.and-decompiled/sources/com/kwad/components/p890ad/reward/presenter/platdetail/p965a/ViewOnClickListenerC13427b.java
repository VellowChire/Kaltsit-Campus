package com.kwad.components.p890ad.reward.presenter.platdetail.p965a;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13427b extends C13385b implements View.OnClickListener {

    /* JADX INFO: renamed from: kA */
    private TextView f57425kA;

    /* JADX INFO: renamed from: kC */
    private long f57426kC;

    /* JADX INFO: renamed from: kf */
    private C14012m f57427kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.b.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            ViewOnClickListenerC13427b.this.m61921n(j2);
        }
    };
    private C13609d mApkDownloadHelper;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(C14385R.id.ksad_detail_call_btn);
        this.f57425kA = textView;
        textView.setContentDescription("topBarCallLabel");
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m61918ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61918ds() {
        this.mApkDownloadHelper = this.f57143uj.mApkDownloadHelper;
        this.f57426kC = C15135d.m69149eA(this.mAdTemplate);
        this.f57143uj.f56633sz.m61281a(this.f57427kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57427kf);
        this.f57425kA.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m61921n(long j) {
        if (j >= this.f57426kC) {
            m61919dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m61919dt() {
        if (this.f57425kA.getVisibility() == 0) {
            return;
        }
        this.f57425kA.setText(C15135d.m69150eB(this.mAdTemplate));
        this.f57425kA.setVisibility(0);
        this.f57425kA.setOnClickListener(this);
        this.f57425kA.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.b.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13427b.this.m61920du();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: du */
    public void m61920du() {
        this.f57143uj.m61042E("native_id");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57425kA) {
            this.f57143uj.m61047a(1, view.getContext(), 40, 1, this.f57143uj.f56633sz.getPlayDuration());
        }
    }
}
