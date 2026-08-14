package com.byazt.han;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.Keep;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 184, 2140})
public class BrokenImage extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f35009a;

    /* JADX INFO: renamed from: dt */
    public int f35010dt;

    /* JADX INFO: renamed from: fo */
    public Rect f35011fo;

    /* JADX INFO: renamed from: g */
    public boolean f35012g;

    /* JADX INFO: renamed from: h */
    public final Random f35013h;

    /* JADX INFO: renamed from: i */
    public int f35014i;

    /* JADX INFO: renamed from: ju */
    public int f35015ju;

    /* JADX INFO: renamed from: l */
    public Rect f35016l;

    /* JADX INFO: renamed from: lg */
    public float f35017lg;

    /* JADX INFO: renamed from: mj */
    public Point[][] f35018mj;

    /* JADX INFO: renamed from: qa */
    public float f35019qa;

    /* JADX INFO: renamed from: t */
    public final Path f35020t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f35021vf;

    /* JADX INFO: renamed from: w */
    public Bitmap f35022w;

    /* JADX INFO: renamed from: y */
    public boolean f35023y;

    /* JADX INFO: renamed from: z */
    public Rect f35024z;

    public BrokenImage(Context context) {
        super(context);
        this.f35009a = new Paint();
        this.f35020t = new Path();
        this.f35023y = false;
        this.f35012g = true;
        this.f35015ju = 0;
        this.f35013h = new SecureRandom();
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f35022w = bitmap;
        this.f35011fo = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.f35024z = new Rect(0, 0, this.f35022w.getWidth(), this.f35022w.getHeight());
        invalidate();
    }

    /* JADX INFO: renamed from: vf */
    public void m36366vf(int i, int i2) {
        this.f35010dt = i;
        this.f35014i = i2;
        this.f35016l = new Rect(0, 0, getWidth(), getHeight());
        int width = getWidth() / i;
        int height = getHeight() / i2;
        this.f35018mj = (Point[][]) Array.newInstance((Class<?>) Point.class, i2 + 1, i + 1);
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 * width;
                int i6 = i3 * height;
                Rect rect = new Rect(i5, i6, i5 + width, i6 + height);
                if (i3 == 0 || i4 == 0) {
                    this.f35018mj[i3][i4] = new Point(rect.left, rect.top);
                }
                if (i3 == 0 || i4 == i - 1) {
                    this.f35018mj[i3][i4 + 1] = new Point(rect.right, rect.top);
                }
                int i7 = i2 - 1;
                if (i3 == i7 || i4 == 0) {
                    this.f35018mj[i3 + 1][i4] = new Point(rect.left, rect.bottom);
                }
                if (i3 == i7 || i4 == i - 1) {
                    this.f35018mj[i3 + 1][i4 + 1] = new Point(rect.right, rect.bottom);
                } else {
                    this.f35018mj[i3 + 1][i4 + 1] = new Point((int) (rect.right + ((this.f35013h.nextFloat() - 0.5f) * width)), (int) (rect.bottom + ((this.f35013h.nextFloat() - 0.5f) * height)));
                }
            }
        }
        this.f35023y = true;
        invalidate();
    }

    @Keep
    public void setBrokenProgress(int i) {
        this.f35015ju = i;
        try {
            invalidate();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36365vf(int i) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "brokenProgress", 0, getHeight());
        objectAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfInt.setDuration(i <= 0 ? 600L : i);
        objectAnimatorOfInt.start();
        this.f35012g = false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f35016l = new Rect(0, 0, i, i2);
        this.f35017lg = i / 2.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect;
        try {
            super.onDraw(canvas);
        } catch (Exception unused) {
        }
        Bitmap bitmap = this.f35022w;
        if (bitmap == null || this.f35016l == null || bitmap.isRecycled()) {
            return;
        }
        if (this.f35023y) {
            for (int i = 0; i < this.f35014i; i++) {
                int i2 = 0;
                while (i2 < this.f35010dt) {
                    canvas.save();
                    int i3 = this.f35015ju;
                    int i4 = i3 < 5 ? -i3 : i3 - 5;
                    Point[][] pointArr = this.f35018mj;
                    int i5 = i2 + 1;
                    int iMax = Math.max(pointArr[i][i5].x, pointArr[i + 1][i5].x);
                    Point[][] pointArr2 = this.f35018mj;
                    canvas.translate((((iMax + Math.min(pointArr2[i][i2].x, pointArr2[r7][i2].x)) / 2) - this.f35017lg) * 0.01f * this.f35015ju * 0.05f, r7 * i4);
                    canvas.save();
                    m36364a(i, i2);
                    canvas.clipPath(this.f35020t);
                    canvas.drawBitmap(this.f35022w, this.f35024z, this.f35016l, this.f35009a);
                    canvas.restore();
                    canvas.restore();
                    i2 = i5;
                }
            }
        }
        if (!this.f35012g || this.f35011fo == null || (rect = this.f35024z) == null) {
            return;
        }
        canvas.drawBitmap(this.f35022w, rect, this.f35016l, this.f35009a);
    }

    /* JADX INFO: renamed from: a */
    private void m36364a(int i, int i2) {
        this.f35020t.reset();
        Path path = this.f35020t;
        Point point = this.f35018mj[i][i2];
        path.moveTo(point.x, point.y);
        Path path2 = this.f35020t;
        int i3 = i2 + 1;
        Point point2 = this.f35018mj[i][i3];
        path2.lineTo(point2.x, point2.y);
        Path path3 = this.f35020t;
        int i4 = i + 1;
        Point point3 = this.f35018mj[i4][i3];
        path3.lineTo(point3.x, point3.y);
        Path path4 = this.f35020t;
        Point point4 = this.f35018mj[i4][i2];
        path4.lineTo(point4.x, point4.y);
        this.f35020t.close();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.f35017lg = motionEvent.getX();
            this.f35019qa = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m36367vf(InterfaceC7246dt interfaceC7246dt) {
        this.f35021vf = interfaceC7246dt;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35021vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35021vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }
}
