package com.kwad.components.p890ad.reward.presenter.p958d.p960b;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15135d;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13397a extends C13385b implements View.OnClickListener, InterfaceC13399c {

    /* JADX INFO: renamed from: Ah */
    private TextView f57207Ah;

    /* JADX INFO: renamed from: Ai */
    private TextView f57208Ai;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57207Ah = (TextView) findViewById(C14385R.id.ksad_end_left_call_btn);
        this.f57208Ai = (TextView) findViewById(C14385R.id.ksad_end_right_call_btn);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57207Ah.setVisibility(8);
        this.f57208Ai.setVisibility(8);
    }

    /* JADX INFO: renamed from: jY */
    private void m61655jY() {
        String strM69151eC = C15135d.m69151eC(this.f57143uj.mAdTemplate);
        if (this.f57143uj.mScreenOrientation == 1) {
            this.f57208Ai.setVisibility(8);
            this.f57207Ah.setText(strM69151eC);
            this.f57207Ah.setVisibility(0);
            this.f57207Ah.setOnClickListener(this);
        } else {
            this.f57207Ah.setVisibility(8);
            this.f57208Ai.setText(strM69151eC);
            this.f57208Ai.setVisibility(0);
            this.f57208Ai.setOnClickListener(this);
        }
        m61654du();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57207Ah || view == this.f57208Ai) {
            C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.f57143uj.mAdTemplate).m63229b(this.f57143uj.mApkDownloadHelper).m63221as(false).m63210aN(1).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.d.b.a.1
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13397a.this.m61656jZ();
                    ViewOnClickListenerC13397a.this.notifyAdClick();
                }
            }));
        }
    }

    /* JADX INFO: renamed from: du */
    private void m61654du() {
        C13290g c13290g = this.f57143uj;
        C14552c.m67139b(c13290g.mAdTemplate, 17, c13290g.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jZ */
    public void m61656jZ() {
        C14554b c14554bM67225ec = new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(39);
        C13290g c13290g = this.f57143uj;
        C13302b.m61171a(c13290g.mAdTemplate, "native_id", "endTopBar", c14554bM67225ec, c13290g.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        this.f57143uj.f56632sy.mo60066dc();
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p958d.p960b.InterfaceC13399c
    /* JADX INFO: renamed from: ka */
    public final void mo61657ka() {
        if (this.f57143uj.f56635tb) {
            return;
        }
        m61655jY();
    }
}
