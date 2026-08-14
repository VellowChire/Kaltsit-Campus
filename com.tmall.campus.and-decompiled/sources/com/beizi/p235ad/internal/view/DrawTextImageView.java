package com.beizi.p235ad.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class DrawTextImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    private String f22191a;

    /* JADX INFO: renamed from: b */
    private float f22192b;

    /* JADX INFO: renamed from: c */
    private float f22193c;

    /* JADX INFO: renamed from: d */
    private float f22194d;

    /* JADX INFO: renamed from: e */
    private int f22195e;

    /* JADX INFO: renamed from: f */
    private int f22196f;

    public DrawTextImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22191a = "";
        this.f22192b = 30.0f;
        this.f22193c = -1000.0f;
        this.f22194d = -1000.0f;
        this.f22195e = 0;
        this.f22196f = 3;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f22191a.equals("")) {
            return;
        }
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(this.f22195e));
        paint.setStrokeWidth(this.f22196f);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(this.f22192b);
        String str = this.f22191a;
        float width = this.f22193c;
        if (width == -1000.0f) {
            width = canvas.getWidth() - (this.f22192b * this.f22191a.length());
        }
        float height = this.f22194d;
        if (height == -1000.0f) {
            height = canvas.getHeight() - 50;
        }
        canvas.drawText(str, width, height, paint);
    }

    public void setDrawLocalXY(float f, float f2) {
        this.f22193c = f;
        this.f22194d = f2;
        drawableStateChanged();
    }

    public void setDrawText(String str) {
        this.f22191a = str;
        drawableStateChanged();
    }

    public void setDrawTextColorResourse(int i) {
        this.f22195e = i;
        drawableStateChanged();
    }

    public void setDrawTextSize(float f) {
        this.f22192b = f;
        drawableStateChanged();
    }

    public void setDrawTextStrokeWidth(int i) {
        this.f22196f = i;
        drawableStateChanged();
    }

    public DrawTextImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22191a = "";
        this.f22192b = 30.0f;
        this.f22193c = -1000.0f;
        this.f22194d = -1000.0f;
        this.f22195e = 0;
        this.f22196f = 3;
    }

    public DrawTextImageView(Context context) {
        super(context);
        this.f22191a = "";
        this.f22192b = 30.0f;
        this.f22193c = -1000.0f;
        this.f22194d = -1000.0f;
        this.f22195e = 0;
        this.f22196f = 3;
    }
}
