package com.kwad.components.p890ad.reward.presenter.platdetail;

import android.graphics.Color;
import android.view.View;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13444c extends C13385b implements InterfaceC15645d {
    private C13609d mApkDownloadHelper;
    private DetailVideoView mDetailVideoView;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mDetailVideoView = (DetailVideoView) findViewById(C14385R.id.ksad_video_player);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.mApkDownloadHelper = this.f57143uj.mApkDownloadHelper;
        new GestureDetectorOnGestureListenerC15649h(this.mDetailVideoView, this);
        this.mDetailVideoView.setBackgroundColor(Color.parseColor(C15132a.m68875be(C15136e.m69168eO(this.mAdTemplate)) ? "#B3000000" : "#4D000000"));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.mDetailVideoView.setClickListener(null);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62072d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f57143uj.mAdTemplate, f, f2, f3, f4)) {
            m62072d(view, false);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m62072d(View view, final boolean z) {
        C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.c.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C13444c.this.m62070M(z);
            }
        }).m63229b(this.mApkDownloadHelper).m63221as(false).m63198D(this.f57143uj.f56638te).m63210aN(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m62070M(boolean z) {
        C13302b.m61171a(this.mAdTemplate, "native_id", "videoPlayer", new C14554b().m67225ec(z ? 85 : 153).m67245f(this.f57143uj.mRootContainer.getTouchCoords()), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }
}
