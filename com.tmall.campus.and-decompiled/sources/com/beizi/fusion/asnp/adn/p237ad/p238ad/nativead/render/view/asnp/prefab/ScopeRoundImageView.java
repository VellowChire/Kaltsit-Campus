package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeRoundImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private final RectF f22977a;

    /* JADX INFO: renamed from: b */
    private float f22978b;

    /* JADX INFO: renamed from: c */
    private String f22979c;

    /* JADX INFO: renamed from: d */
    private int f22980d;

    /* JADX INFO: renamed from: e */
    private final Paint f22981e;

    /* JADX INFO: renamed from: f */
    private final Paint f22982f;

    public ScopeRoundImageView(@NonNull Context context) {
        super(context);
        this.f22977a = new RectF();
        this.f22978b = 0.0f;
        this.f22979c = null;
        this.f22980d = 0;
        this.f22981e = new Paint();
        this.f22982f = new Paint();
        m19786a();
    }

    /* JADX INFO: renamed from: a */
    private void m19786a() {
        this.f22981e.setAntiAlias(true);
        this.f22981e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f22982f.setAntiAlias(true);
        this.f22982f.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f22977a, this.f22982f, 31);
        RectF rectF = this.f22977a;
        float f = this.f22978b;
        canvas.drawRoundRect(rectF, f, f, this.f22982f);
        canvas.saveLayer(this.f22977a, this.f22981e, 31);
        super.draw(canvas);
        if (this.f22980d > 0 && !TextUtils.isEmpty(this.f22979c) && this.f22979c.startsWith("#")) {
            Paint paint = new Paint();
            paint.setColor(Color.parseColor(this.f22979c));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f22980d);
            paint.setAntiAlias(true);
            RectF rectF2 = this.f22977a;
            float f2 = this.f22978b;
            canvas.drawRoundRect(rectF2, f2, f2, paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f22977a.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setBorderColor(String str) {
        this.f22979c = str;
    }

    public void setBorderWidth(int i) {
        this.f22980d = i;
    }

    public void setRectRadius(float f) {
        this.f22978b = f;
    }

    public ScopeRoundImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22977a = new RectF();
        this.f22978b = 0.0f;
        this.f22979c = null;
        this.f22980d = 0;
        this.f22981e = new Paint();
        this.f22982f = new Paint();
        m19786a();
    }

    public ScopeRoundImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22977a = new RectF();
        this.f22978b = 0.0f;
        this.f22979c = null;
        this.f22980d = 0;
        this.f22981e = new Paint();
        this.f22982f = new Paint();
        m19786a();
    }
}
