package com.meishu.sdk.meishu_ad;

import android.animation.ObjectAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16099m;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.t */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16274t extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RelativeLayout f60848a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageView f60849b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f60850c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60851d;

    public C16274t(C16276v c16276v, RelativeLayout relativeLayout, ImageView imageView, int i) {
        this.f60851d = c16276v;
        this.f60848a = relativeLayout;
        this.f60849b = imageView;
        this.f60850c = i;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        this.f60848a.setVisibility(0);
        this.f60849b.setVisibility(0);
        int iM71930a = C16099m.m71930a(this.f60851d.f60867a);
        int i = ((int) (((double) iM71930a) * 13.7d)) / 100;
        int height = this.f60849b.getHeight();
        if (height == 0) {
            height = (iM71930a * 5) / 100;
        }
        float f = (-i) + height;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f60849b, "translationY", 0.0f, f, f);
        this.f60851d.getClass();
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatCount(this.f60850c);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.start();
        this.f60851d.f60871e.add(objectAnimatorOfFloat);
    }
}
