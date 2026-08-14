package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.map3d.R$styleable;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadProgressView extends View {

    /* JADX INFO: renamed from: a */
    private String f9291a;

    /* JADX INFO: renamed from: b */
    private int f9292b;

    /* JADX INFO: renamed from: c */
    private int f9293c;

    /* JADX INFO: renamed from: d */
    private float f9294d;

    /* JADX INFO: renamed from: e */
    private float f9295e;

    /* JADX INFO: renamed from: f */
    private TextPaint f9296f;

    /* JADX INFO: renamed from: g */
    private TextPaint f9297g;

    /* JADX INFO: renamed from: h */
    private float f9298h;

    /* JADX INFO: renamed from: i */
    private float f9299i;

    public DownloadProgressView(Context context) {
        super(context);
        this.f9292b = SupportMenu.CATEGORY_MASK;
        this.f9293c = SupportMenu.CATEGORY_MASK;
        this.f9294d = 0.0f;
        this.f9295e = 0.6f;
        m6945a(null, 0);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9292b = SupportMenu.CATEGORY_MASK;
        this.f9293c = SupportMenu.CATEGORY_MASK;
        this.f9294d = 0.0f;
        this.f9295e = 0.6f;
        m6945a(attributeSet, 0);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9292b = SupportMenu.CATEGORY_MASK;
        this.f9293c = SupportMenu.CATEGORY_MASK;
        this.f9294d = 0.0f;
        this.f9295e = 0.6f;
        m6945a(attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private void m6945a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f9172a, i, 0);
        this.f9291a = typedArrayObtainStyledAttributes.getString(0);
        this.f9292b = typedArrayObtainStyledAttributes.getColor(3, this.f9292b);
        this.f9294d = typedArrayObtainStyledAttributes.getDimension(1, this.f9294d);
        this.f9293c = typedArrayObtainStyledAttributes.getColor(2, this.f9293c);
        typedArrayObtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint();
        this.f9296f = textPaint;
        textPaint.setFlags(1);
        this.f9296f.setTextAlign(Paint.Align.RIGHT);
        TextPaint textPaint2 = new TextPaint();
        this.f9297g = textPaint2;
        textPaint2.setStyle(Paint.Style.FILL);
        m6944a();
    }

    /* JADX INFO: renamed from: a */
    private void m6944a() {
        this.f9296f.setTextSize(this.f9294d);
        this.f9296f.setColor(this.f9292b);
        this.f9297g.setColor(this.f9293c);
        this.f9298h = this.f9296f.measureText(this.f9291a);
        this.f9299i = this.f9296f.getFontMetrics().bottom;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int width = (getWidth() - paddingLeft) - paddingRight;
        int height = (getHeight() - paddingTop) - paddingBottom;
        String str = String.valueOf((int) (this.f9295e * 100.0f)) + "%";
        canvas.drawRect(new Rect(0, (int) (height * 0.8f), (int) (width * this.f9295e), height), this.f9297g);
        canvas.drawText(str, (int) (this.f9295e * r3), (int) (r1 - 3.0d), this.f9296f);
    }

    public void setProgress(int i) {
        if (i > 100 || i < 0) {
            return;
        }
        this.f9295e = i / 100.0f;
        invalidate();
    }
}
