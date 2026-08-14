package com.meishu.sdk.meishu_ad;

import android.animation.ObjectAnimator;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.Key;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.r */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16247r extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f60738a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60739b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C16276v f60740c;

    public C16247r(C16276v c16276v, ImageView imageView, int i) {
        this.f60740c = c16276v;
        this.f60738a = imageView;
        this.f60739b = i;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f60738a, Key.ROTATION, 0.0f, -45.0f, 0.0f);
        this.f60740c.getClass();
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatCount(this.f60739b);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.start();
        this.f60740c.f60871e.add(objectAnimatorOfFloat);
    }
}
