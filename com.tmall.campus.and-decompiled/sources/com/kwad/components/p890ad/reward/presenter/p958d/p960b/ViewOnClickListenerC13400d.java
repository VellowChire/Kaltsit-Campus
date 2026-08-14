package com.kwad.components.p890ad.reward.presenter.p958d.p960b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.b.d */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13400d extends C13385b implements View.OnClickListener, InterfaceC13399c {

    /* JADX INFO: renamed from: As */
    private static final String[] f57214As = {"未获得奖励", "已获得奖励1/2", "已获得全部奖励"};

    /* JADX INFO: renamed from: Ao */
    private ViewGroup f57215Ao;

    /* JADX INFO: renamed from: Ap */
    private ImageView f57216Ap;

    /* JADX INFO: renamed from: Aq */
    private ViewGroup f57217Aq;

    /* JADX INFO: renamed from: Ar */
    private TextView f57218Ar;
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.d.b.d.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (C13290g.m61016T(ViewOnClickListenerC13400d.this.f57143uj.mAdTemplate)) {
                ViewOnClickListenerC13400d.this.m61665kd();
            }
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57215Ao = (ViewGroup) findViewById(C14385R.id.ksad_end_reward_icon_layout);
        this.f57216Ap = (ImageView) findViewById(C14385R.id.ksad_end_reward_icon);
        this.f57217Aq = (ViewGroup) findViewById(C14385R.id.ksad_detail_reward_deep_task_view_playend);
        this.f57218Ar = (TextView) findViewById(C14385R.id.ksad_reward_deep_task_count_down_playend);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m61663ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61663ds() {
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.f57215Ao.setVisibility(0);
        this.f57217Aq.setVisibility(C13290g.m61016T(this.f57143uj.mAdTemplate) ? 0 : 8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        this.f57215Ao.setVisibility(8);
        this.f57216Ap.setVisibility(8);
        this.f57217Aq.setVisibility(8);
    }

    /* JADX INFO: renamed from: kc */
    private void m61664kc() {
        ImageView imageView = this.f57216Ap;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.f57216Ap.setOnClickListener(this);
        }
        ViewGroup viewGroup = this.f57215Ao;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
            this.f57215Ao.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kd */
    public void m61665kd() {
        this.f57218Ar.setText(f57214As[2]);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57216Ap || view == this.f57215Ao) {
            C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.f57143uj.mAdTemplate).m63229b(this.f57143uj.mApkDownloadHelper).m63221as(false).m63210aN(2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.d.b.d.2
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13400d.this.notifyAdClick();
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        C14554b c14554bM67225ec = new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(41);
        C13290g c13290g = this.f57143uj;
        C13302b.m61171a(c13290g.mAdTemplate, (String) null, (String) null, c14554bM67225ec, c13290g.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p958d.p960b.InterfaceC13399c
    /* JADX INFO: renamed from: ka */
    public final void mo61657ka() {
        C13290g c13290g = this.f57143uj;
        if (c13290g.f56635tb) {
            if (C15132a.m68841ay(C15136e.m69168eO(c13290g.mAdTemplate))) {
                this.f57217Aq.setVisibility(8);
            }
        } else if (C13290g.m61014R(c13290g.mAdTemplate) || C13290g.m61015S(this.f57143uj.mAdTemplate)) {
            if (this.f57143uj.m61097hi()) {
                return;
            }
            this.f57218Ar.setText(this.f57143uj.f56625sU ? f57214As[1] : f57214As[0]);
        } else if (this.f57143uj.m61097hi()) {
            m61664kc();
        }
    }
}
