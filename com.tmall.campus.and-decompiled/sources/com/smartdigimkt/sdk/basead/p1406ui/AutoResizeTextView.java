package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public class AutoResizeTextView extends TextView {

    /* JADX INFO: renamed from: a */
    public final TextPaint f69005a;

    /* JADX INFO: renamed from: b */
    public float f69006b;

    /* JADX INFO: renamed from: c */
    public float f69007c;

    /* JADX INFO: renamed from: d */
    public boolean f69008d;

    /* JADX INFO: renamed from: e */
    public boolean f69009e;

    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69006b = 1.0f;
        this.f69007c = 0.0f;
        this.f69008d = false;
        this.f69009e = false;
        this.f69005a = new TextPaint();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f69009e) {
            return;
        }
        if (!this.f69008d) {
            super.onDraw(canvas);
            return;
        }
        CharSequence text = getText();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (width == 0 || height == 0 || TextUtils.isEmpty(text)) {
            return;
        }
        this.f69009e = true;
        int textSize = (int) getTextSize();
        while (textSize >= 5) {
            this.f69005a.setTextSize(textSize);
            int iMeasureText = (int) this.f69005a.measureText(text, 0, text.length());
            int height2 = new StaticLayout(text, this.f69005a, width, Layout.Alignment.ALIGN_NORMAL, this.f69006b, this.f69007c, true).getHeight();
            if (iMeasureText < width && height2 < height) {
                break;
            } else {
                textSize--;
            }
        }
        setTextSize(0, textSize);
        this.f69009e = false;
        this.f69008d = false;
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f69008d = true;
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f69008d = true;
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.f69006b = f2;
        this.f69007c = f;
    }

    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69006b = 1.0f;
        this.f69007c = 0.0f;
        this.f69008d = false;
        this.f69009e = false;
        this.f69005a = new TextPaint();
    }

    public AutoResizeTextView(Context context) {
        super(context);
        this.f69006b = 1.0f;
        this.f69007c = 0.0f;
        this.f69008d = false;
        this.f69009e = false;
        this.f69005a = new TextPaint();
    }
}
