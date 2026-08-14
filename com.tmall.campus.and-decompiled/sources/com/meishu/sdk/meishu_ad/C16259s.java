package com.meishu.sdk.meishu_ad;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.s */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16259s extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f60789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60790b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16276v f60791c;

    public C16259s(C16276v c16276v, ImageView imageView, int i) {
        this.f60791c = c16276v;
        this.f60789a = imageView;
        this.f60790b = i;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f60789a, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f60789a, "scaleY", 0.0f, 1.0f);
        this.f60791c.getClass();
        animatorSet.setDuration(800L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatCount(this.f60790b);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat2.setRepeatCount(this.f60790b);
        objectAnimatorOfFloat2.setRepeatMode(1);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        this.f60791c.f60871e.add(animatorSet);
    }
}
