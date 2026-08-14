package com.kwad.components.core.innerEc.live.widget;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13749n extends ClickableSpan {

    /* JADX INFO: renamed from: gh */
    @Nullable
    private final View.OnClickListener f59314gh;

    public C13749n(@Nullable View.OnClickListener onClickListener) {
        this.f59314gh = onClickListener;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(@NonNull View view) {
        if (view instanceof TextView) {
            ((TextView) view).setHighlightColor(0);
        }
        View.OnClickListener onClickListener = this.f59314gh;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
