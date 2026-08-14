package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    public RectF f60976a;

    /* JADX INFO: renamed from: b */
    public Path f60977b;

    /* JADX INFO: renamed from: c */
    public Paint f60978c;

    /* JADX INFO: renamed from: d */
    public int f60979d;

    /* JADX INFO: renamed from: e */
    public float f60980e;

    public MeishuImageView(Context context) {
        super(context);
        this.f60976a = new RectF();
        this.f60977b = new Path();
        this.f60978c = new Paint();
        m72177a();
    }

    /* JADX INFO: renamed from: a */
    public final void m72177a() {
        this.f60979d = -1;
        this.f60980e = getResources().getDisplayMetrics().scaledDensity;
        this.f60978c.setAntiAlias(true);
        this.f60978c.setDither(true);
        this.f60978c.setColor(this.f60979d);
        this.f60978c.setStyle(Paint.Style.STROKE);
        this.f60978c.setStrokeWidth(this.f60980e * 6.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f60976a.set(6.0f, 6.0f, getWidth() - 12, getHeight() - 12);
        this.f60977b.reset();
        Path path = this.f60977b;
        RectF rectF = this.f60976a;
        float f = this.f60980e * 6.0f;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.drawPath(this.f60977b, this.f60978c);
        canvas.clipPath(this.f60977b);
        canvas.drawColor(this.f60979d);
        super.onDraw(canvas);
    }

    public MeishuImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60976a = new RectF();
        this.f60977b = new Path();
        this.f60978c = new Paint();
        m72177a();
    }

    public MeishuImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60976a = new RectF();
        this.f60977b = new Path();
        this.f60978c = new Paint();
        m72177a();
    }
}
