package com.kwad.components.p890ad.reward.presenter.p958d.p960b;

import android.view.View;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13398b extends C13385b implements View.OnClickListener, InterfaceC13399c {

    /* JADX INFO: renamed from: Ak */
    private View f57210Ak;

    /* JADX INFO: renamed from: Al */
    private boolean f57211Al;

    /* JADX INFO: renamed from: Am */
    private final Runnable f57212Am = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.d.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            if (ViewOnClickListenerC13398b.this.getActivity() == null || ViewOnClickListenerC13398b.this.getActivity().isFinishing()) {
                return;
            }
            ViewOnClickListenerC13398b.this.m61659kb();
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        View viewFindViewById = findViewById(C14385R.id.ksad_end_close_btn);
        this.f57210Ak = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57211Al = C15133b.m69080eH(C15136e.m69168eO(this.f57143uj.mAdTemplate));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57210Ak.setVisibility(8);
        C15599by.m71278b(this.f57212Am);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kb */
    public void m61659kb() {
        C14994c.m68247d("RewardPlayEndCloseBtn", "showPageCloseBtn mPlayEndH5ShowSuccess: " + this.f57143uj.f56652ts + ", needHideCloseButton: " + this.f57211Al);
        if (this.f57143uj.f56652ts && this.f57211Al) {
            return;
        }
        this.f57210Ak.setVisibility(0);
        this.f57210Ak.setAlpha(0.0f);
        this.f57210Ak.animate().alpha(1.0f).setDuration(500L).start();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57210Ak) {
            PlayableSource playableSourceM61090hb = this.f57143uj.m61090hb();
            if (playableSourceM61090hb != null && (playableSourceM61090hb.equals(PlayableSource.PENDANT_CLICK_NOT_AUTO) || playableSourceM61090hb.equals(PlayableSource.PENDANT_CLICK_AUTO) || playableSourceM61090hb.equals(PlayableSource.PENDANT_AUTO) || playableSourceM61090hb.equals(PlayableSource.ACTIONBAR_CLICK))) {
                C13254a.m60886gs().m60893gt();
            } else {
                C13403f.m61694v(this.f57143uj);
            }
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p958d.p960b.InterfaceC13399c
    /* JADX INFO: renamed from: ka */
    public final void mo61657ka() {
        C13290g c13290g = this.f57143uj;
        if (c13290g.f56635tb) {
            return;
        }
        long j = c13290g.f56646tm;
        if (j == 0) {
            this.f57212Am.run();
        } else {
            C15599by.runOnUiThreadDelay(this.f57212Am, j);
        }
    }
}
