package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.view.DXNativeTextView;

/* JADX INFO: loaded from: classes6.dex */
public class TNativeIconFontView extends DXNativeTextView {
    private static Typeface sTaoIconfont;
    private int sTaoReference;

    public TNativeIconFontView(Context context) {
        super(context);
        this.sTaoReference = 0;
    }

    public TNativeIconFontView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.sTaoReference = 0;
    }

    public TNativeIconFontView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.sTaoReference = 0;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (sTaoIconfont == null) {
            try {
                sTaoIconfont = Typeface.createFromAsset(getContext().getAssets(), "uik_iconfont.ttf");
            } catch (Exception unused) {
            }
        }
        setTypeface(sTaoIconfont);
        this.sTaoReference++;
        setIncludeFontPadding(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int i = this.sTaoReference - 1;
        this.sTaoReference = i;
        if (i == 0) {
            sTaoIconfont = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        if (sTaoIconfont == null) {
            try {
                sTaoIconfont = Typeface.createFromAsset(getContext().getAssets(), "uik_iconfont.ttf");
            } catch (Exception unused) {
            }
        }
        return sTaoIconfont;
    }
}
