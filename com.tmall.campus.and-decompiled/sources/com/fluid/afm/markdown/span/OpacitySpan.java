package com.fluid.afm.markdown.span;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes4.dex */
public class OpacitySpan extends CharacterStyle implements UpdateAppearance {
    private final int opacity;

    public OpacitySpan(int i) {
        this.opacity = i;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setAlpha(this.opacity);
    }
}
