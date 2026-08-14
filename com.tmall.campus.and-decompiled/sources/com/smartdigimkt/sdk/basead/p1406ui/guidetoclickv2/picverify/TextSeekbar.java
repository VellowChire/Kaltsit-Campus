package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.picverify;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class TextSeekbar extends SeekBar {

    /* JADX INFO: renamed from: a */
    public Paint f69789a;

    /* JADX INFO: renamed from: b */
    public final String f69790b;

    /* JADX INFO: renamed from: c */
    public Paint f69791c;

    /* JADX INFO: renamed from: d */
    public RectF f69792d;

    /* JADX INFO: renamed from: e */
    public final float f69793e;

    /* JADX INFO: renamed from: f */
    public Paint.FontMetrics f69794f;

    public TextSeekbar(Context context) {
        super(context);
    }

    public void hideAll() {
        this.f69791c = null;
        this.f69789a = null;
        invalidate();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f69792d == null) {
            this.f69792d = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        Paint paint = this.f69791c;
        if (paint != null) {
            RectF rectF = this.f69792d;
            float f = this.f69793e;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
        Paint paint2 = this.f69789a;
        if (paint2 != null) {
            if (this.f69794f == null) {
                this.f69794f = paint2.getFontMetrics();
            }
            Paint.FontMetrics fontMetrics = this.f69794f;
            canvas.drawText(this.f69790b, getWidth() / 2, (int) (((getHeight() / 2) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)), this.f69789a);
        }
        super.onDraw(canvas);
    }

    public TextSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextSeekbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.f69789a = paint;
        paint.setTextAlign(Paint.Align.CENTER);
        this.f69789a.setTextSize(AbstractC19247k.m78321a(context, 12.0f));
        this.f69789a.setAntiAlias(true);
        this.f69789a.setColor(Color.parseColor("#FFFFFF"));
        this.f69790b = getContext().getString(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_g2c_seek_to_click", "string"));
        Paint paint2 = new Paint();
        this.f69791c = paint2;
        paint2.setColor(Color.parseColor("#80000000"));
        this.f69793e = AbstractC19247k.m78321a(getContext(), 12.0f);
    }
}
