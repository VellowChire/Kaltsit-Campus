package com.fluid.afm.markdown.image;

import android.annotation.SuppressLint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.fluid.afm.markdown.ElementClickEventCallback;

/* JADX INFO: loaded from: classes4.dex */
public class FootnoteClickSpan extends ClickableSpan {
    private final ElementClickEventCallback mClickCallback;
    private final String mIndexSequence;

    public FootnoteClickSpan(String str, ElementClickEventCallback elementClickEventCallback) {
        this.mIndexSequence = str;
        this.mClickCallback = elementClickEventCallback;
    }

    @Override // android.text.style.ClickableSpan
    @SuppressLint({"ClickableViewAccessibility"})
    public void onClick(@NonNull View view) {
        ElementClickEventCallback elementClickEventCallback = this.mClickCallback;
        if (elementClickEventCallback != null) {
            elementClickEventCallback.onFootnoteClicked(this.mIndexSequence);
        }
    }
}
