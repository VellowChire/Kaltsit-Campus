package com.byazt.ykw;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.ivl.C8456i;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 81, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPENED_TIME})
public class CycleCountDownView extends View {

    /* JADX INFO: renamed from: a */
    public int f49736a;

    /* JADX INFO: renamed from: ab */
    public String f49737ab;

    /* JADX INFO: renamed from: c */
    public ValueAnimator f49738c;

    /* JADX INFO: renamed from: cp */
    public boolean f49739cp;

    /* JADX INFO: renamed from: cz */
    public AnimatorSet f49740cz;

    /* JADX INFO: renamed from: dt */
    public float f49741dt;

    /* JADX INFO: renamed from: e */
    public Bitmap f49742e;

    /* JADX INFO: renamed from: fj */
    public String f49743fj;

    /* JADX INFO: renamed from: fo */
    public int f49744fo;

    /* JADX INFO: renamed from: g */
    public float f49745g;

    /* JADX INFO: renamed from: gn */
    public final Rect f49746gn;

    /* JADX INFO: renamed from: h */
    public Paint f49747h;

    /* JADX INFO: renamed from: i */
    public float f49748i;

    /* JADX INFO: renamed from: jq */
    public ValueAnimator f49749jq;

    /* JADX INFO: renamed from: ju */
    public Paint f49750ju;

    /* JADX INFO: renamed from: l */
    public Paint f49751l;

    /* JADX INFO: renamed from: lg */
    public Paint f49752lg;

    /* JADX INFO: renamed from: mg */
    public final Rect f49753mg;

    /* JADX INFO: renamed from: mj */
    public boolean f49754mj;

    /* JADX INFO: renamed from: mp */
    public String f49755mp;

    /* JADX INFO: renamed from: n */
    public final Rect f49756n;

    /* JADX INFO: renamed from: ot */
    public boolean f49757ot;

    /* JADX INFO: renamed from: p */
    public Bitmap f49758p;

    /* JADX INFO: renamed from: po */
    public String f49759po;

    /* JADX INFO: renamed from: pw */
    public Bitmap f49760pw;

    /* JADX INFO: renamed from: qa */
    public float f49761qa;

    /* JADX INFO: renamed from: r */
    public final Rect f49762r;

    /* JADX INFO: renamed from: s */
    public final Rect f49763s;

    /* JADX INFO: renamed from: t */
    public int f49764t;

    /* JADX INFO: renamed from: td */
    public boolean f49765td;

    /* JADX INFO: renamed from: tn */
    public ValueAnimator f49766tn;

    /* JADX INFO: renamed from: vf */
    public int f49767vf;

    /* JADX INFO: renamed from: w */
    public int f49768w;

    /* JADX INFO: renamed from: ww */
    public boolean f49769ww;

    /* JADX INFO: renamed from: xj */
    public float f49770xj;

    /* JADX INFO: renamed from: y */
    public float f49771y;

    /* JADX INFO: renamed from: yz */
    public final RectF f49772yz;

    /* JADX INFO: renamed from: z */
    public boolean f49773z;

    public CycleCountDownView(Context context) {
        super(context);
        this.f49767vf = Color.parseColor("#FFDA7B");
        this.f49736a = Color.parseColor("#4D000000");
        this.f49764t = Color.parseColor("#ffffff");
        this.f49768w = 270;
        this.f49754mj = false;
        this.f49771y = 5.0f;
        this.f49745g = 0.0f;
        this.f49744fo = 0;
        this.f49773z = false;
        this.f49761qa = 0.0f;
        this.f49757ot = false;
        this.f49739cp = false;
        this.f49769ww = false;
        this.f49765td = false;
        this.f49772yz = new RectF();
        this.f49753mg = new Rect();
        this.f49746gn = new Rect();
        this.f49756n = new Rect();
        this.f49762r = new Rect();
        this.f49763s = new Rect();
        this.f49770xj = 1.0f;
        this.f49741dt = m53355vf(4.0f);
        this.f49748i = m53355vf(34.0f);
        this.f49768w %= 360;
        m53346a();
        m53353t();
        setBackgroundColor(-16711681);
    }

    /* JADX INFO: renamed from: a */
    private void m53346a() {
        Paint paint = new Paint(1);
        this.f49751l = paint;
        paint.setColor(this.f49767vf);
        this.f49751l.setStrokeWidth(this.f49741dt);
        this.f49751l.setAntiAlias(true);
        this.f49751l.setStrokeCap(Paint.Cap.ROUND);
        this.f49751l.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.f49750ju = paint2;
        paint2.setColor(this.f49736a);
        this.f49750ju.setAntiAlias(true);
        this.f49750ju.setStrokeWidth(this.f49741dt);
        this.f49750ju.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.f49747h = paint3;
        paint3.setColor(this.f49764t);
        this.f49747h.setTextAlign(Paint.Align.CENTER);
        Paint paint4 = new Paint(1);
        this.f49752lg = paint4;
        paint4.setFilterBitmap(true);
        this.f49752lg.setDither(true);
    }

    /* JADX INFO: renamed from: t */
    private void m53353t() {
        this.f49760pw = m53352mj();
        C8819lg.m41043vf(getContext(), "tt_reward_chest_gift2", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ykw.CycleCountDownView.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                CycleCountDownView.this.f49758p = bitmap;
                CycleCountDownView.this.m53350dt();
            }
        }, 320);
        C8819lg.m41043vf(getContext(), "tt_reward_chest_gift_open2", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.ykw.CycleCountDownView.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                CycleCountDownView.this.f49742e = bitmap;
                CycleCountDownView.this.m53350dt();
            }
        }, 320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m53350dt() {
        if (this.f49742e == null || this.f49758p == null) {
            return;
        }
        m53351i();
        post(new Runnable() { // from class: com.byazt.ykw.CycleCountDownView.3
            @Override // java.lang.Runnable
            public void run() {
                CycleCountDownView.this.invalidate();
            }
        });
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = m53362w();
        }
        if (mode2 != 1073741824) {
            size2 = m53362w();
        }
        m53358vf(size, size2);
        setMeasuredDimension(size, size2);
        m53351i();
    }

    /* JADX INFO: renamed from: i */
    private void m53351i() {
        RectF rectF = this.f49772yz;
        float f = this.f49748i;
        rectF.left = -f;
        rectF.right = f;
        rectF.top = -f;
        rectF.bottom = f;
        Rect rect = this.f49753mg;
        rect.left = 0;
        rect.top = 0;
        Bitmap bitmap = this.f49758p;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.f49753mg;
        Bitmap bitmap2 = this.f49758p;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
        Rect rect3 = this.f49746gn;
        rect3.left = 0;
        rect3.top = 0;
        Bitmap bitmap3 = this.f49742e;
        rect3.right = bitmap3 != null ? bitmap3.getWidth() : 0;
        Rect rect4 = this.f49746gn;
        Bitmap bitmap4 = this.f49742e;
        rect4.bottom = bitmap4 != null ? bitmap4.getHeight() : 0;
        int minLine = getMinLine();
        Rect rect5 = this.f49756n;
        int i = -minLine;
        int i2 = i / 2;
        rect5.left = i2;
        rect5.top = i2;
        int i3 = minLine / 2;
        rect5.right = i3;
        rect5.bottom = i3;
        Rect rect6 = this.f49762r;
        rect6.left = 0;
        rect6.top = 0;
        rect6.right = this.f49760pw.getWidth();
        this.f49762r.bottom = this.f49760pw.getHeight();
        Rect rect7 = this.f49763s;
        rect7.left = i / 3;
        rect7.top = minLine / 8;
        int i4 = minLine / 3;
        rect7.right = i4;
        rect7.bottom = i4;
        this.f49747h.setTextSize(((i4 - r2) / 2) - m53344a(2.0f));
    }

    /* JADX INFO: renamed from: w */
    private int m53362w() {
        return (int) ((((this.f49741dt / 2.0f) + this.f49748i) * 2.0f) + m53355vf(4.0f));
    }

    /* JADX INFO: renamed from: vf */
    private void m53358vf(int i, int i2) {
        this.f49748i = (Math.min(i, i2) / 2.0f) - this.f49741dt;
    }

    private int getMinLine() {
        return Math.min(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m53359vf(canvas);
        m53354t(canvas);
        m53347a(canvas);
    }

    /* JADX INFO: renamed from: vf */
    private void m53359vf(Canvas canvas) {
        Bitmap bitmap;
        canvas.save();
        boolean z = false;
        if (this.f49744fo <= 0 && (bitmap = this.f49742e) != null) {
            boolean z2 = this.f49769ww;
            if (!(z2 && this.f49765td) && (z2 || this.f49765td)) {
                bitmap = this.f49758p;
            } else {
                z = true;
            }
        } else {
            bitmap = this.f49758p;
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, z ? this.f49746gn : this.f49753mg, this.f49756n, this.f49752lg);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: a */
    private void m53347a(Canvas canvas) {
        String str;
        canvas.save();
        canvas.drawBitmap(this.f49760pw, this.f49762r, this.f49763s, this.f49752lg);
        Paint.FontMetrics fontMetrics = this.f49747h.getFontMetrics();
        float f = (fontMetrics.bottom - fontMetrics.top) / 2.0f;
        if (TextUtils.isEmpty(this.f49755mp)) {
            str = this.f49743fj + this.f49744fo + this.f49759po;
        } else if (this.f49744fo <= 0) {
            str = this.f49755mp;
        } else {
            str = this.f49743fj + this.f49744fo + this.f49759po;
        }
        if (this.f49773z) {
            str = str + "｜" + this.f49737ab;
        }
        canvas.drawText(str, 0.0f, ((getMinLine() / 3.0f) - (getMinLine() / 9.0f)) + (f / 2.0f), this.f49747h);
        canvas.restore();
    }

    /* JADX INFO: renamed from: t */
    private void m53354t(Canvas canvas) {
        float f;
        canvas.save();
        float f2 = this.f49761qa * 360.0f;
        if (this.f49754mj) {
            f = this.f49768w - f2;
        } else {
            f = this.f49768w;
        }
        float f3 = f;
        canvas.drawCircle(0.0f, 0.0f, this.f49748i, this.f49750ju);
        canvas.drawArc(this.f49772yz, f3, f2, false, this.f49751l);
        canvas.restore();
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.f49766tn;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f49766tn = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f49761qa, this.f49770xj);
        this.f49766tn = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f49766tn.setDuration(1000L);
        this.f49766tn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.ykw.CycleCountDownView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CycleCountDownView.this.f49761qa = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                CycleCountDownView.this.postInvalidate();
            }
        });
        return this.f49766tn;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            AnimatorSet animatorSet = this.f49740cz;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f49740cz = null;
            }
            ValueAnimator valueAnimator = this.f49738c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f49738c = null;
            }
            ValueAnimator valueAnimator2 = this.f49749jq;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f49749jq = null;
            }
            ValueAnimator valueAnimator3 = this.f49766tn;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f49766tn = null;
            }
            this.f49761qa = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: vf */
    private float m53355vf(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    private float m53344a(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: vf */
    public void m53363vf() {
        AnimatorSet animatorSet = this.f49740cz;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f49740cz.cancel();
            this.f49740cz = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f49740cz = animatorSet2;
        animatorSet2.playTogether(getArcAnim());
        this.f49740cz.setInterpolator(new LinearInterpolator());
        this.f49740cz.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.ykw.CycleCountDownView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CycleCountDownView.this.f49757ot = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (CycleCountDownView.this.f49757ot) {
                    CycleCountDownView.this.f49757ot = false;
                } else {
                    CycleCountDownView.this.f49739cp = true;
                }
            }
        });
        this.f49740cz.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m53364vf(int i, int i2, int i3) {
        float f = i;
        this.f49771y = f;
        float f2 = i2;
        this.f49745g = f2;
        this.f49744fo = i3;
        this.f49770xj = f2 / f;
        m53363vf();
    }

    /* JADX INFO: renamed from: mj */
    private Bitmap m53352mj() {
        LayerDrawable layerDrawableM38668vf = C8456i.m38668vf(getContext());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(layerDrawableM38668vf.getIntrinsicWidth(), layerDrawableM38668vf.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        layerDrawableM38668vf.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        layerDrawableM38668vf.draw(canvas);
        return bitmapCreateBitmap;
    }

    public void setCanSkip(boolean z) {
        this.f49773z = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m53365vf(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.f49743fj = str;
        this.f49759po = TextUtils.isEmpty(str2) ? "" : str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = "跳过";
        }
        this.f49737ab = str3;
        if (TextUtils.isEmpty(str2)) {
            str4 = "";
        }
        this.f49755mp = str4;
    }

    public void setBoxImage(Bitmap bitmap) {
        this.f49758p = bitmap;
        this.f49769ww = true;
        Rect rect = this.f49753mg;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.f49753mg;
        Bitmap bitmap2 = this.f49758p;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }

    public void setBoxFinish(Bitmap bitmap) {
        this.f49742e = bitmap;
        this.f49765td = true;
        Rect rect = this.f49746gn;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.f49746gn;
        Bitmap bitmap2 = this.f49742e;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }
}
