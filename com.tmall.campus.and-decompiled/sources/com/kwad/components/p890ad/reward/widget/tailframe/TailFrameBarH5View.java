package com.kwad.components.p890ad.reward.widget.tailframe;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class TailFrameBarH5View extends LinearLayout {

    /* JADX INFO: renamed from: gW */
    protected TextView f57789gW;

    /* JADX INFO: renamed from: gX */
    protected TextView f57790gX;

    /* JADX INFO: renamed from: mn */
    protected ValueAnimator f57791mn;

    public TailFrameBarH5View(Context context) {
        this(context, null, 0);
    }

    public TailFrameBarH5View(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TailFrameBarH5View(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: f */
    private void m62217f(Context context, int i) {
        C15668m.inflate(context, i, this);
        this.f57789gW = (TextView) findViewById(C14385R.id.ksad_tf_h5_ad_desc);
        this.f57790gX = (TextView) findViewById(C14385R.id.ksad_tf_h5_open_btn);
    }

    /* JADX INFO: renamed from: h */
    public final void m62219h(boolean z, boolean z2) {
        int i;
        if (!z) {
            i = C14385R.layout.ksad_video_tf_bar_h5_landscape;
        } else if (z2) {
            i = C14385R.layout.ksad_video_tf_bar_h5_portrait_vertical;
        } else {
            i = C14385R.layout.ksad_video_tf_bar_h5_portrait_horizontal;
        }
        m62217f(getContext(), i);
    }

    /* JADX INFO: renamed from: n */
    public final void m62221n(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f57789gW.setText(C15132a.m68791aA(adInfoM69168eO));
        this.f57790gX.setText(C15132a.m68801aK(adInfoM69168eO));
        m62218lQ();
    }

    public TextView getH5OpenBtn() {
        return this.f57790gX;
    }

    /* JADX INFO: renamed from: lQ */
    private void m62218lQ() {
        if (this.f57791mn != null) {
            m62220lR();
            this.f57791mn.start();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
        this.f57791mn = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1200L);
        this.f57791mn.setRepeatCount(-1);
        this.f57791mn.setRepeatMode(1);
        this.f57791mn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.tailframe.TailFrameBarH5View.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TailFrameBarH5View.this.f57790gX.setScaleY(fFloatValue);
                TailFrameBarH5View.this.f57790gX.setScaleX(fFloatValue);
            }
        });
        this.f57791mn.start();
    }

    /* JADX INFO: renamed from: lR */
    public final void m62220lR() {
        ValueAnimator valueAnimator = this.f57791mn;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f57791mn.cancel();
        this.f57791mn.end();
    }
}
