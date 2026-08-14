package com.kwad.components.core.innerEc.live.widget;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C13750o extends CharacterStyle {

    /* JADX INFO: renamed from: Fx */
    private int f59315Fx;
    private boolean aaD;
    private float mRadius = 3.0f;
    private float aaB = 0.0f;
    private float aaC = 3.0f;

    public C13750o(float f, float f2, float f3, int i) {
        this.f59315Fx = i;
    }

    /* JADX INFO: renamed from: aO */
    public final void m63894aO(boolean z) {
        this.aaD = true;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (this.aaD) {
            textPaint.setShadowLayer(this.mRadius, this.aaB, this.aaC, this.f59315Fx);
        }
    }
}
