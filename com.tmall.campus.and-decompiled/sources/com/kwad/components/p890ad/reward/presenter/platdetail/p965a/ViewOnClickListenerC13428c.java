package com.kwad.components.p890ad.reward.presenter.platdetail.p965a;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13277e;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13428c extends C13385b implements View.OnClickListener {
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: zH */
    private ImageView f57432zH;

    /* JADX INFO: renamed from: zI */
    private TextView f57433zI;

    /* JADX INFO: renamed from: zJ */
    private boolean f57434zJ = false;

    /* JADX INFO: renamed from: zK */
    private View f57435zK = null;

    /* JADX INFO: renamed from: zL */
    private long f57436zL = -1;

    /* JADX INFO: renamed from: kf */
    private final C14012m f57431kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.1
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            if (ViewOnClickListenerC13428c.this.f57436zL >= 0) {
                if (j2 > Math.min(Math.min(ViewOnClickListenerC13428c.this.f57436zL, C15132a.m68827ak(ViewOnClickListenerC13428c.this.mAdInfo)), j)) {
                    ViewOnClickListenerC13428c.this.m61928jK();
                }
            }
        }
    };

    /* JADX INFO: renamed from: kL */
    private final InterfaceC13277e f57430kL = new InterfaceC13277e() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.2
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13277e
        /* JADX INFO: renamed from: dw */
        public final void mo60014dw() {
            ViewOnClickListenerC13428c.m61923a(ViewOnClickListenerC13428c.this, true);
            ViewOnClickListenerC13428c.this.m61928jK();
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61923a(ViewOnClickListenerC13428c viewOnClickListenerC13428c, boolean z) {
        viewOnClickListenerC13428c.f57434zJ = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57432zH = (ImageView) findViewById(C14385R.id.ksad_detail_close_btn);
        this.f57433zI = (TextView) findViewById(C14385R.id.ksad_top_toolbar_close_tip);
        if (!TextUtils.isEmpty(C13256b.m60896hM())) {
            this.f57433zI.setText(C13256b.m60896hM());
            this.f57435zK = this.f57433zI;
        } else {
            if (C13256b.m60895hL() == 0) {
                this.f57432zH.setImageResource(C14385R.drawable.ksad_page_close);
            } else {
                this.f57432zH.setImageResource(C14385R.drawable.ksad_video_skip_icon);
            }
            this.f57435zK = this.f57432zH;
        }
        this.f57435zK.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m61927ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61927ds() {
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
        this.f57143uj.f56633sz.m61281a(this.f57431kf);
        this.f57143uj.f56614sJ.add(this.f57430kL);
        long jM68826aj = C15132a.m68826aj(this.mAdInfo);
        this.f57436zL = jM68826aj;
        if (jM68826aj == 0) {
            this.f57435zK.setVisibility(0);
        } else {
            this.f57435zK.setVisibility(8);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57431kf);
        this.f57143uj.f56614sJ.remove(this.f57430kL);
        this.f57435zK.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jK */
    public void m61928jK() {
        if (this.f57435zK.getVisibility() == 0) {
            return;
        }
        this.f57435zK.setAlpha(0.0f);
        this.f57435zK.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.c.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewOnClickListenerC13428c.this.f57435zK.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57435zK) {
            C13403f.m61681a(this.f57143uj, this.f57434zJ);
        }
    }
}
