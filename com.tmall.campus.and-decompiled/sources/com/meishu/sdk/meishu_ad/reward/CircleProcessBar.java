package com.meishu.sdk.meishu_ad.reward;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.BeiZiBiddingConstant;

/* JADX INFO: loaded from: classes5.dex */
public class CircleProcessBar extends View {

    /* JADX INFO: renamed from: a */
    public Paint f60741a;

    /* JADX INFO: renamed from: b */
    public Paint f60742b;

    /* JADX INFO: renamed from: c */
    public Paint f60743c;

    /* JADX INFO: renamed from: d */
    public float f60744d;

    /* JADX INFO: renamed from: e */
    public float f60745e;

    /* JADX INFO: renamed from: f */
    public float f60746f;

    /* JADX INFO: renamed from: g */
    public float f60747g;

    /* JADX INFO: renamed from: h */
    public float f60748h;

    /* JADX INFO: renamed from: i */
    public RectF f60749i;

    /* JADX INFO: renamed from: j */
    public int f60750j;

    /* JADX INFO: renamed from: k */
    public int f60751k;

    /* JADX INFO: renamed from: l */
    public InterfaceC16248a f60752l;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.CircleProcessBar$a */
    public interface InterfaceC16248a {
        void onSkip();
    }

    public CircleProcessBar(Context context) {
        super(context);
        this.f60744d = 2.2f;
        this.f60745e = 12.1f;
        this.f60746f = 10.0f;
        this.f60747g = 15.5f;
        this.f60750j = 0;
        this.f60751k = 5000;
        m72107a();
    }

    /* JADX INFO: renamed from: a */
    public final void m72107a() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = this.f60744d;
        float f2 = displayMetrics.density;
        this.f60744d = f * f2;
        this.f60745e *= f2;
        this.f60746f *= f2;
        this.f60747g *= f2;
        Paint paint = new Paint();
        this.f60741a = paint;
        paint.setTextSize(this.f60745e);
        this.f60741a.setColor(-1);
        this.f60741a.setAntiAlias(true);
        this.f60741a.setShadowLayer(displayMetrics.density * 3.0f, 0.0f, 0.0f, -7829368);
        Paint paint2 = new Paint();
        this.f60742b = paint2;
        paint2.setColor(Color.parseColor("#b7ffffff"));
        this.f60742b.setAntiAlias(true);
        this.f60742b.setStrokeWidth(this.f60744d);
        Paint paint3 = this.f60742b;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f60743c = paint4;
        paint4.setColor(Color.parseColor("#42c1f0"));
        this.f60743c.setAntiAlias(true);
        this.f60743c.setStrokeWidth(this.f60744d);
        this.f60743c.setStyle(style);
        this.f60741a.measureText(BeiZiBiddingConstant.LossReason.OTHER);
        this.f60748h = this.f60747g;
        float f3 = this.f60744d / 2.0f;
        float f4 = 0.0f + f3 + 1.0f;
        float f5 = ((this.f60748h * 2.0f) - f3) - 1.0f;
        this.f60749i = new RectF(f4, f4, f5, f5);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f60749i, 0.0f, 360.0f, false, this.f60742b);
        canvas.save();
        canvas.rotate(-90.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.drawArc(this.f60749i, 0.0f, ((this.f60750j * 1.0f) / this.f60751k) * 360.0f, false, this.f60743c);
        canvas.restore();
        Paint.FontMetrics fontMetrics = this.f60741a.getFontMetrics();
        int measuredHeight = (int) ((getMeasuredHeight() / 2) - ((fontMetrics.top + fontMetrics.bottom) / 2.0f));
        int iMax = Math.max(0, ((this.f60751k - this.f60750j) + 999) / 1000);
        if (iMax == 0) {
            setVisibility(8);
            InterfaceC16248a interfaceC16248a = this.f60752l;
            if (interfaceC16248a != null) {
                interfaceC16248a.onSkip();
                return;
            }
            return;
        }
        canvas.drawText("" + iMax, (getMeasuredWidth() / 2) - (this.f60741a.measureText(iMax + "") / 2.0f), measuredHeight, this.f60741a);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = (int) (this.f60748h * 2.0f);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (int) (this.f60748h * 2.0f);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setAlpha(0.5f);
        } else if (action == 1) {
            setAlpha(1.0f);
        }
        return true;
    }

    public void setOnSkipListener(InterfaceC16248a interfaceC16248a) {
        this.f60752l = interfaceC16248a;
    }

    public void setmTotalTime(int i) {
        this.f60751k = i;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m72108a(int i) {
        InterfaceC16248a interfaceC16248a;
        this.f60750j = i;
        invalidate();
        if (this.f60750j >= this.f60751k && (interfaceC16248a = this.f60752l) != null) {
            interfaceC16248a.onSkip();
        }
    }

    public CircleProcessBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60744d = 2.2f;
        this.f60745e = 12.1f;
        this.f60746f = 10.0f;
        this.f60747g = 15.5f;
        this.f60750j = 0;
        this.f60751k = 5000;
        m72107a();
    }

    public CircleProcessBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60744d = 2.2f;
        this.f60745e = 12.1f;
        this.f60746f = 10.0f;
        this.f60747g = 15.5f;
        this.f60750j = 0;
        this.f60751k = 5000;
        m72107a();
    }
}
