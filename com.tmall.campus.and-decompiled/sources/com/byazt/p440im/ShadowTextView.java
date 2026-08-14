package com.byazt.p440im;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, SecExceptionCode.SEC_ERROR_GENERIC_AVMP_INVLIAD_MWUA_DATA_FILE})
public class ShadowTextView extends TextView {

    /* JADX INFO: renamed from: a */
    public RectF f36842a;

    /* JADX INFO: renamed from: t */
    public int f36843t;

    /* JADX INFO: renamed from: vf */
    public Paint f36844vf;

    public ShadowTextView(Context context) {
        this(context, null);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f36843t = 0;
        m38328vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m38328vf() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.f36844vf = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f36844vf.setColor(Color.parseColor("#99333333"));
        this.f36844vf.setAntiAlias(true);
        this.f36844vf.setStrokeWidth(0.0f);
        this.f36842a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int iMeasureText = (int) getPaint().measureText("00");
            this.f36843t = iMeasureText;
            if (measuredWidth < iMeasureText) {
                measuredWidth = iMeasureText;
            }
            int i3 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i3, measuredHeight);
            this.f36842a.set(0.0f, 0.0f, i3, measuredHeight);
            return;
        }
        this.f36842a.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f36842a;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.f36844vf);
        canvas.translate((this.f36842a.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }
}
