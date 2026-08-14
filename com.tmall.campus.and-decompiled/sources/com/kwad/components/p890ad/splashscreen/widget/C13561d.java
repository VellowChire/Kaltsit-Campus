package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimationDrawable;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13561d extends AnimationDrawable {

    /* JADX INFO: renamed from: MA */
    private Paint f58385MA;

    /* JADX INFO: renamed from: MC */
    private int f58386MC;

    /* JADX INFO: renamed from: MD */
    private int f58387MD;

    /* JADX INFO: renamed from: ME */
    private ValueAnimator f58388ME;

    /* JADX INFO: renamed from: MF */
    private final float f58389MF = 6.0f;

    /* JADX INFO: renamed from: MG */
    private final float f58390MG = 11.0f;

    /* JADX INFO: renamed from: MH */
    private float f58391MH;

    /* JADX INFO: renamed from: MI */
    private float f58392MI;

    /* JADX INFO: renamed from: MJ */
    private int f58393MJ;

    /* JADX INFO: renamed from: Mk */
    private Bitmap f58394Mk;

    /* JADX INFO: renamed from: Ml */
    private Bitmap f58395Ml;

    /* JADX INFO: renamed from: Mm */
    private Bitmap f58396Mm;

    /* JADX INFO: renamed from: Mn */
    private Bitmap f58397Mn;

    /* JADX INFO: renamed from: Mo */
    private Bitmap f58398Mo;

    /* JADX INFO: renamed from: Mp */
    private Bitmap f58399Mp;

    /* JADX INFO: renamed from: Mq */
    private int f58400Mq;

    /* JADX INFO: renamed from: Mr */
    private RectF f58401Mr;

    /* JADX INFO: renamed from: Ms */
    private Paint f58402Ms;

    /* JADX INFO: renamed from: Mt */
    private Paint f58403Mt;

    /* JADX INFO: renamed from: Mu */
    private PorterDuffXfermode f58404Mu;

    /* JADX INFO: renamed from: Mv */
    private final int f58405Mv;

    /* JADX INFO: renamed from: Mw */
    private final int f58406Mw;

    /* JADX INFO: renamed from: Mx */
    private float f58407Mx;

    /* JADX INFO: renamed from: My */
    private float f58408My;

    /* JADX INFO: renamed from: Mz */
    private RectF f58409Mz;
    private Context mContext;

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public C13561d(Context context, int i) {
        this.mContext = context;
        this.f58405Mv = C14445a.m66635a(context, 51.0f);
        this.f58406Mw = C14445a.m66635a(context, 61.0f);
        this.f58393MJ = i;
        init();
    }

    private void init() {
        this.f58394Mk = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_hand);
        this.f58395Ml = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_hand_lt);
        this.f58396Mm = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_hand_lb);
        this.f58397Mn = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_hand_rt);
        this.f58398Mo = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_hand_rb);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), C14385R.drawable.ksad_splash_side_bg);
        int i = this.f58393MJ;
        if (i == 0) {
            this.f58399Mp = bitmapDecodeResource;
        } else if (i == 1) {
            Matrix matrix = new Matrix();
            matrix.postRotate(270.0f);
            this.f58399Mp = Bitmap.createBitmap(bitmapDecodeResource, 0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), matrix, true);
        } else if (i == 2) {
            Matrix matrix2 = new Matrix();
            matrix2.postRotate(90.0f);
            this.f58399Mp = Bitmap.createBitmap(bitmapDecodeResource, 0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), matrix2, true);
        }
        this.f58400Mq = C14445a.m66635a(this.mContext, 10.0f);
        this.f58385MA = new Paint(1);
        int i2 = this.f58393MJ;
        if (i2 == 0) {
            this.f58387MD = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgh);
            int dimension = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgw);
            this.f58386MC = dimension;
            this.f58407Mx = (-this.f58406Mw) * 0.22f;
            this.f58408My = dimension * 0.08f;
        } else if (i2 == 1) {
            this.f58387MD = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgw);
            this.f58386MC = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgh);
            this.f58407Mx = this.f58387MD * 0.09f;
            this.f58408My = (-this.f58405Mv) * 0.2f;
        } else if (i2 == 2) {
            this.f58387MD = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgw);
            this.f58386MC = (int) this.mContext.getResources().getDimension(C14385R.dimen.ksad_splash_hand_bgh);
            this.f58407Mx = this.f58387MD * 0.09f;
            this.f58408My = (-this.f58405Mv) * 0.5f;
        }
        this.f58409Mz = new RectF(0.0f, 0.0f, this.f58386MC, this.f58387MD);
        this.f58402Ms = new Paint(3);
        Paint paint = new Paint(3);
        this.f58403Mt = paint;
        paint.setDither(true);
        float f = this.f58409Mz.right;
        this.f58401Mr = new RectF(f - this.f58405Mv, 0.0f, f, this.f58406Mw);
        this.f58404Mu = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 6.0f, 11.0f);
        this.f58388ME = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1100L);
        this.f58388ME.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C13561d.this.f58391MH = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C13561d c13561d = C13561d.this;
                c13561d.m62930e(c13561d.f58391MH);
                C13561d.this.invalidateSelf();
            }
        });
        this.f58388ME.setRepeatCount(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m62930e(float f) {
        if (f <= 6.0f) {
            float f2 = f / 6.0f;
            int i = this.f58393MJ;
            if (i == 0) {
                RectF rectF = this.f58409Mz;
                float f3 = this.f58387MD * (1.0f - f2);
                rectF.top = f3;
                this.f58401Mr.offsetTo(rectF.left + this.f58408My, f3 + this.f58407Mx);
                this.f58392MI = (f2 * 30.0f) + 290.0f;
                return;
            }
            if (i == 1) {
                RectF rectF2 = this.f58409Mz;
                float f4 = 1.0f - f2;
                float f5 = this.f58386MC * f4;
                rectF2.left = f5;
                this.f58401Mr.offsetTo(f5 + this.f58408My, rectF2.top + this.f58407Mx);
                this.f58392MI = f4 * 30.0f;
                return;
            }
            if (i != 2) {
                return;
            }
            RectF rectF3 = this.f58409Mz;
            float f6 = this.f58386MC * f2;
            rectF3.right = f6;
            this.f58401Mr.offsetTo(f6 + this.f58408My, rectF3.top + this.f58407Mx);
            this.f58392MI = (f2 * 30.0f) + 330.0f;
        }
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f58386MC + this.f58405Mv;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f58387MD + this.f58406Mw + this.f58400Mq;
    }

    @Override // android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        if (this.f58409Mz == null) {
            return;
        }
        canvas.save();
        canvas.translate((getIntrinsicWidth() - this.f58386MC) / 2, (getIntrinsicHeight() - this.f58387MD) / 2);
        float f = this.f58391MH;
        if (f <= 6.0f) {
            this.f58385MA.setAlpha((int) ((f * 255.0f) / 6.0f));
            this.f58403Mt.setAlpha(255);
        } else {
            int i = (int) ((1.0f - ((f - 6.0f) / 5.0f)) * 255.0f);
            this.f58385MA.setAlpha(i);
            this.f58403Mt.setAlpha(i);
        }
        int iSave = canvas.save();
        int iSaveLayer = canvas.saveLayer(this.f58409Mz, this.f58385MA, 31);
        try {
            canvas.drawBitmap(this.f58399Mp, (Rect) null, this.f58409Mz, this.f58385MA);
        } catch (Throwable unused) {
        }
        canvas.rotate(this.f58392MI, this.f58401Mr.centerX(), this.f58401Mr.centerY());
        this.f58402Ms.setXfermode(this.f58404Mu);
        int i2 = this.f58393MJ;
        if (i2 == 0) {
            canvas.drawBitmap(this.f58397Mn, (Rect) null, this.f58401Mr, this.f58402Ms);
            canvas.drawBitmap(this.f58398Mo, (Rect) null, this.f58401Mr, this.f58402Ms);
        } else if (i2 == 1) {
            canvas.drawBitmap(this.f58395Ml, (Rect) null, this.f58401Mr, this.f58402Ms);
            canvas.drawBitmap(this.f58396Mm, (Rect) null, this.f58401Mr, this.f58402Ms);
        }
        canvas.drawBitmap(this.f58394Mk, (Rect) null, this.f58401Mr, this.f58402Ms);
        canvas.restoreToCount(iSaveLayer);
        canvas.rotate(this.f58392MI, this.f58401Mr.centerX(), this.f58401Mr.centerY());
        canvas.drawBitmap(this.f58394Mk, (Rect) null, this.f58401Mr, this.f58403Mt);
        canvas.restoreToCount(iSave);
        canvas.restore();
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.f58388ME;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final void stop() {
        ValueAnimator valueAnimator = this.f58388ME;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.f58388ME;
        if (valueAnimator != null) {
            return valueAnimator.isRunning();
        }
        return false;
    }
}
