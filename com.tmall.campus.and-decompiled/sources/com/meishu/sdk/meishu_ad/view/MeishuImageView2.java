package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuImageView2 extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    public RectF f60981a;

    /* JADX INFO: renamed from: b */
    public Path f60982b;

    /* JADX INFO: renamed from: c */
    public Paint f60983c;

    /* JADX INFO: renamed from: d */
    public float f60984d;

    public MeishuImageView2(Context context) {
        super(context);
        this.f60981a = new RectF();
        this.f60982b = new Path();
        this.f60983c = new Paint();
        m72178a();
    }

    /* JADX INFO: renamed from: a */
    public final void m72178a() {
        this.f60984d = getResources().getDisplayMetrics().scaledDensity;
        this.f60983c.setAntiAlias(true);
        this.f60983c.setDither(true);
        this.f60983c.setStyle(Paint.Style.STROKE);
        this.f60983c.setStrokeWidth(this.f60984d * 0.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f60981a.set(0.0f, 0.0f, getWidth(), getHeight());
        this.f60982b.reset();
        Path path = this.f60982b;
        RectF rectF = this.f60981a;
        float f = this.f60984d * 6.0f;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.f60982b);
        super.onDraw(canvas);
    }

    public MeishuImageView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60981a = new RectF();
        this.f60982b = new Path();
        this.f60983c = new Paint();
        m72178a();
    }

    public MeishuImageView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60981a = new RectF();
        this.f60982b = new Path();
        this.f60983c = new Paint();
        m72178a();
    }
}
