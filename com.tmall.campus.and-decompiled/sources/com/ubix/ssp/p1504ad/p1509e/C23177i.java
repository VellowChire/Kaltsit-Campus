package com.ubix.ssp.p1504ad.p1509e;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.i */
/* JADX INFO: loaded from: classes7.dex */
public class C23177i extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private float f72141a;

    /* JADX INFO: renamed from: b */
    private Paint f72142b;

    /* JADX INFO: renamed from: c */
    private Paint f72143c;

    /* JADX INFO: renamed from: d */
    Path f72144d;

    /* JADX INFO: renamed from: e */
    Path f72145e;

    /* JADX INFO: renamed from: f */
    boolean f72146f;

    /* JADX INFO: renamed from: g */
    int f72147g;

    /* JADX INFO: renamed from: h */
    private AnimatorSet f72148h;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.i$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C23177i c23177i = C23177i.this;
            if (c23177i.f72146f || c23177i.f72148h == null) {
                return;
            }
            C23177i.this.f72148h.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public C23177i(Context context) {
        super(context);
        this.f72141a = 4.0f;
        this.f72142b = new Paint();
        this.f72143c = new Paint();
        this.f72144d = new Path();
        this.f72145e = new Path();
        this.f72146f = false;
        this.f72147g = 0;
        this.f72148h = new AnimatorSet();
        float fM80168a = C23326q.m80161a().m80168a(context);
        this.f72141a = fM80168a;
        this.f72142b.setStrokeWidth(fM80168a * 3.0f);
        Paint paint = this.f72142b;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f72142b.setColor(-1);
        this.f72142b.setAntiAlias(true);
        this.f72143c.setStrokeWidth(this.f72141a * 3.0f);
        this.f72143c.setStyle(style);
        this.f72143c.setColor(-7829368);
        this.f72143c.setAntiAlias(true);
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    private void m79230a() {
        if (getWidth() == 0) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setId(ErrorInfo.Code.WM_200023);
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_slide_hand.webp"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(90, 90);
        layoutParams.leftMargin = (int) (((((double) getWidth()) - (((double) getWidth()) * 0.6d)) / 2.0d) - ((double) (this.f72141a * 4.0f)));
        layoutParams.topMargin = (int) ((((double) getHeight()) * 1.1d) / 2.0d);
        addView(imageView, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    private void m79231b() {
        AnimatorSet animatorSet;
        if (getWidth() == 0 || (animatorSet = this.f72148h) == null || animatorSet.isRunning()) {
            return;
        }
        float width = (int) (((double) getWidth()) * 0.6d);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(findViewById(ErrorInfo.Code.WM_200023), "translationX", 0.0f, width);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(findViewById(ErrorInfo.Code.WM_200023), "translationX", width, 0.0f);
        objectAnimatorOfFloat.setDuration(1400L);
        objectAnimatorOfFloat2.setDuration(1400L);
        this.f72148h.play(objectAnimatorOfFloat2).after(objectAnimatorOfFloat);
        this.f72148h.addListener(new a());
        this.f72148h.start();
    }

    /* JADX INFO: renamed from: c */
    private void m79232c() {
        this.f72146f = true;
        View viewFindViewById = findViewById(ErrorInfo.Code.WM_200023);
        if (viewFindViewById != null) {
            removeView(viewFindViewById);
        }
        AnimatorSet animatorSet = this.f72148h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f72148h.removeAllListeners();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m79233d() {
        this.f72144d.moveTo((float) ((((double) getWidth()) - (((double) getWidth()) * 0.6d)) / 2.0d), (getHeight() - this.f72141a) / 2.0f);
        this.f72144d.lineTo((float) ((((double) getWidth()) + (((double) getWidth()) * 0.6d)) / 2.0d), (getHeight() + this.f72141a) / 2.0f);
        this.f72145e.moveTo(((float) ((((double) getWidth()) - (((double) getWidth()) * 0.6d)) / 2.0d)) + 2.0f, ((getHeight() - this.f72141a) / 2.0f) + 1.0f);
        this.f72145e.lineTo(((float) ((((double) getWidth()) + (((double) getWidth()) * 0.6d)) / 2.0d)) + 2.0f, ((getHeight() + this.f72141a) / 2.0f) + 1.0f);
        C23326q.m80161a().m80174h(getContext());
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{(float) ((((double) getWidth()) * 0.6d) / 24.0d), (float) ((((double) getWidth()) * 0.6d) / 48.0d)}, (float) ((((double) getWidth()) * 0.6d) / 12.0d));
        this.f72142b.setPathEffect(dashPathEffect);
        this.f72143c.setPathEffect(dashPathEffect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f72146f = false;
        postInvalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m79232c();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() > 0 && !this.f72144d.isEmpty()) {
            m79233d();
        }
        if (this.f72147g <= 0 || getWidth() <= 0) {
            postInvalidate();
            return;
        }
        Path path = this.f72145e;
        if (path != null) {
            canvas.drawPath(path, this.f72143c);
        }
        Path path2 = this.f72144d;
        if (path2 != null) {
            canvas.drawPath(path2, this.f72142b);
        }
        if (findViewById(ErrorInfo.Code.WM_200023) == null) {
            m79230a();
            m79231b();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f72147g = (int) ((((double) getWidth()) * 0.6d) / 90.0d);
        m79233d();
    }
}
