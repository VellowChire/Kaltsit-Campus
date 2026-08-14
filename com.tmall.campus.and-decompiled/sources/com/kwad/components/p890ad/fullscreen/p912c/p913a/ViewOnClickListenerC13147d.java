package com.kwad.components.p890ad.fullscreen.p912c.p913a;

import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.fullscreen.p910a.C13138b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13277e;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13147d extends C13385b implements View.OnClickListener {

    /* JADX INFO: renamed from: kI */
    private ImageView f55707kI;

    /* JADX INFO: renamed from: kJ */
    private TextView f55708kJ;

    /* JADX INFO: renamed from: kK */
    private View f55709kK = null;

    /* JADX INFO: renamed from: kL */
    private InterfaceC13277e f55710kL = new InterfaceC13277e() { // from class: com.kwad.components.ad.fullscreen.c.a.d.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13277e
        /* JADX INFO: renamed from: dw */
        public final void mo60014dw() {
            ViewOnClickListenerC13147d.this.m60012dv();
        }
    };

    /* JADX INFO: renamed from: kf */
    private C14012m f55711kf = new C14012m() { // from class: com.kwad.components.ad.fullscreen.c.a.d.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            ViewOnClickListenerC13147d.this.m60013n(j2);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55707kI = (ImageView) findViewById(C14385R.id.ksad_skip_icon);
        this.f55708kJ = (TextView) findViewById(C14385R.id.ksad_top_toolbar_close_tip);
        if (!TextUtils.isEmpty(C13138b.m59972df())) {
            this.f55708kJ.setText(C13138b.m59972df());
            this.f55707kI.setVisibility(8);
            this.f55709kK = this.f55708kJ;
        } else {
            if (C13138b.m59971de() == 0) {
                this.f55707kI.setImageResource(C14385R.drawable.ksad_page_close);
            } else {
                this.f55707kI.setImageResource(C14385R.drawable.ksad_video_skip_icon);
            }
            this.f55708kJ.setVisibility(8);
            this.f55709kK = this.f55707kI;
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m60011ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m60011ds() {
        this.f57143uj.f56633sz.m61281a(this.f55711kf);
        this.f57143uj.f56614sJ.add(this.f55710kL);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56614sJ.remove(this.f55710kL);
        this.f57143uj.f56633sz.m61283b(this.f55711kf);
    }

    /* JADX INFO: renamed from: n */
    public final void m60013n(long j) {
        if (j >= C15132a.m68832ap(C15136e.m69168eO(this.mAdTemplate))) {
            m60012dv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dv */
    public void m60012dv() {
        if (this.f55709kK.getVisibility() == 0) {
            return;
        }
        this.f55709kK.setAlpha(0.0f);
        this.f55709kK.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.c.a.d.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewOnClickListenerC13147d.this.f55709kK.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat.start();
        this.f55709kK.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f55709kK) {
            C13403f.m61681a(this.f57143uj, false);
        }
    }
}
