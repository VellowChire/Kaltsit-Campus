package com.byazt.p797yu;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2196})
public class WriggleGuideView extends View {

    /* JADX INFO: renamed from: a */
    public int f50383a;

    /* JADX INFO: renamed from: dt */
    public Bitmap f50384dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC11002vf f50385fo;

    /* JADX INFO: renamed from: g */
    public boolean f50386g;

    /* JADX INFO: renamed from: i */
    public Paint f50387i;

    /* JADX INFO: renamed from: mj */
    public boolean f50388mj;

    /* JADX INFO: renamed from: t */
    public Bitmap f50389t;

    /* JADX INFO: renamed from: vf */
    public int f50390vf;

    /* JADX INFO: renamed from: w */
    public int f50391w;

    /* JADX INFO: renamed from: y */
    public boolean f50392y;

    /* JADX INFO: renamed from: com.byazt.yu.WriggleGuideView$vf */
    public interface InterfaceC11002vf {
    }

    /* JADX INFO: renamed from: vf */
    private void m53720vf(final int i, final int i2) {
        C8819lg.m41043vf(getContext(), "tt_wriggle_union", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.yu.WriggleGuideView.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, i, i2), WriggleGuideView.this.f50387i);
                }
                WriggleGuideView.this.f50389t = bitmapCreateBitmap;
                WriggleGuideView.this.m53719vf();
            }
        }, 320);
    }

    /* JADX INFO: renamed from: a */
    private void m53714a(final int i, final int i2) {
        C8819lg.m41043vf(getContext(), "tt_wriggle_union_white", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.yu.WriggleGuideView.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, i, i2), paint);
                }
                WriggleGuideView.this.f50384dt = bitmapCreateBitmap;
                WriggleGuideView.this.m53719vf();
            }
        }, 320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53719vf() {
        if (this.f50389t == null || this.f50384dt == null || this.f50386g) {
            return;
        }
        this.f50386g = true;
        post(new Runnable() { // from class: com.byazt.yu.WriggleGuideView.3
            @Override // java.lang.Runnable
            public void run() {
                WriggleGuideView.this.invalidate();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private Bitmap m53716t(int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        canvas.drawCircle(i / 2, 10.0f, this.f50391w, paint);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f50388mj) {
            this.f50390vf = getWidth();
            int height = getHeight();
            this.f50383a = height;
            m53720vf(this.f50390vf, height);
            m53714a(this.f50390vf, this.f50383a);
            this.f50388mj = false;
        }
        Bitmap bitmap = this.f50389t;
        if (bitmap == null || this.f50384dt == null) {
            return;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f50387i);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        canvas.drawBitmap(this.f50384dt, 0.0f, 0.0f, this.f50387i);
        this.f50387i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(m53716t(this.f50390vf, this.f50383a), 0.0f, 0.0f, this.f50387i);
        this.f50387i.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        if (this.f50392y) {
            this.f50391w += 5;
            invalidate();
            if (this.f50391w >= this.f50390vf) {
                this.f50392y = false;
            }
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f50385fo != null) {
            this.f50385fo = null;
        }
    }
}
