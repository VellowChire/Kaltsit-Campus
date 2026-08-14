package com.smartdigimkt.p1366m2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.specialnote.BaseSpecialNoteView;

/* JADX INFO: renamed from: com.smartdigimkt.m2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18235e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSpecialNoteView f67676a;

    public C18235e(BaseSpecialNoteView baseSpecialNoteView) {
        this.f67676a = baseSpecialNoteView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f67676a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
