package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.p890ad.splashscreen.widget.SkipView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class CircleSkipView extends KSFrameLayout implements InterfaceC13559b {

    /* JADX INFO: renamed from: La */
    private float f58279La;

    /* JADX INFO: renamed from: Lb */
    private float f58280Lb;

    /* JADX INFO: renamed from: Lc */
    private int f58281Lc;

    /* JADX INFO: renamed from: Ld */
    private ValueAnimator f58282Ld;

    /* JADX INFO: renamed from: Le */
    private boolean f58283Le;

    /* JADX INFO: renamed from: Lf */
    private SkipView.InterfaceC13556a f58284Lf;

    /* JADX INFO: renamed from: Lg */
    private long f58285Lg;

    /* JADX INFO: renamed from: Lh */
    private float f58286Lh;
    private Paint mPaint;
    private RectF mRectF;
    private int padding;
    private int radius;

    /* JADX INFO: renamed from: wV */
    private boolean f58287wV;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62834a(CircleSkipView circleSkipView, boolean z) {
        circleSkipView.f58283Le = true;
        return true;
    }

    public CircleSkipView(@NonNull Context context) {
        this(context, null, 0);
    }

    public CircleSkipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleSkipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.f58279La = 270.0f;
        this.f58280Lb = 360.0f;
        this.radius = 0;
        this.f58281Lc = 0;
        this.f58283Le = false;
        this.f58285Lg = 0L;
        this.f58286Lh = 0.0f;
        this.padding = 0;
        this.f58287wV = true;
        m62830O(context);
    }

    /* JADX INFO: renamed from: O */
    private void m62830O(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        m62835af(context);
        addView(m62836ag(context), layoutParams);
        setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (CircleSkipView.this.f58284Lf != null) {
                    CircleSkipView.this.f58284Lf.mo62452mA();
                }
            }
        });
    }

    /* JADX INFO: renamed from: af */
    private void m62835af(Context context) {
        this.f58281Lc = C14445a.m66635a(context, 2.0f);
        int iM66635a = C14445a.m66635a(context, 32.0f);
        int i = this.f58281Lc;
        this.radius = iM66635a - i;
        this.padding = i / 2;
        int i2 = this.padding;
        int i3 = this.radius;
        this.mRectF = new RectF(i2, i2, i3 + i2, i3 + i2);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        setBgCirclePaint(this.mPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (Math.min(getWidth(), getHeight()) / 2.0f) - this.f58281Lc, this.mPaint);
        setOuterCirclePaint(this.mPaint);
        canvas.drawArc(this.mRectF, 0.0f, 360.0f, false, this.mPaint);
        if (this.f58283Le) {
            setAnimationPaint(this.mPaint);
            canvas.drawArc(this.mRectF, this.f58279La, -this.f58280Lb, false, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    private void setOuterCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f58281Lc);
        paint.setColor(Color.parseColor("#33FFFFFF"));
        paint.setAntiAlias(true);
    }

    private void setBgCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#4D000000"));
        paint.setAntiAlias(true);
    }

    private void setAnimationPaint(Paint paint) {
        paint.reset();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f58281Lc);
        paint.setColor(-1);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: B */
    public final void mo62845B(AdInfo adInfo) {
        C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.2
            @Override // java.lang.Runnable
            public final void run() {
                CircleSkipView.this.m62844nS();
            }
        });
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: C */
    public final void mo62846C(AdInfo adInfo) {
        m62843nR();
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    public void setOnViewListener(SkipView.InterfaceC13556a interfaceC13556a) {
        this.f58284Lf = interfaceC13556a;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: a */
    public final void mo62847a(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        this.f58287wV = C15132a.m68908cK(adInfo);
        boolean zM68909cL = C15132a.m68909cL(adInfo);
        if (this.f58287wV) {
            setVisibility(0);
        }
        m62842c(splashSkipViewModel.skipSecond * 1000, zM68909cL);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: cw */
    public final void mo62849cw() {
        m62844nS();
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: aA */
    public final int mo62848aA(int i) {
        getLayoutParams().height = C14445a.m66635a(getContext(), 35.0f);
        return getWidth();
    }

    /* JADX INFO: renamed from: ag */
    private static TextView m62836ag(Context context) {
        TextView textView = new TextView(context);
        textView.setText(context.getString(C14385R.string.ksad_skip_text));
        textView.setTextColor(-1);
        textView.setTextSize(12.0f);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ax */
    public void m62837ax(int i) {
        SkipView.InterfaceC13556a interfaceC13556a = this.f58284Lf;
        if (interfaceC13556a != null) {
            interfaceC13556a.mo62451ay(i);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m62842c(final int i, final boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f58282Ld = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i);
        this.f58282Ld.setInterpolator(new LinearInterpolator());
        this.f58282Ld.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (CircleSkipView.this.f58286Lh != 1.0f || CircleSkipView.this.f58284Lf == null) {
                    return;
                }
                CircleSkipView.this.f58284Lf.mo62453mB();
            }
        });
        this.f58282Ld.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.splashscreen.widget.CircleSkipView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircleSkipView.this.f58286Lh = fFloatValue;
                CircleSkipView circleSkipView = CircleSkipView.this;
                circleSkipView.m62837ax((int) ((i / 1000) * circleSkipView.f58286Lh));
                if (z) {
                    CircleSkipView.m62834a(CircleSkipView.this, true);
                    float f = fFloatValue * 360.0f;
                    CircleSkipView.this.f58279La = 270.0f - f;
                    CircleSkipView.this.f58280Lb = 360.0f - f;
                    CircleSkipView.this.invalidate();
                }
            }
        });
    }

    /* JADX INFO: renamed from: nR */
    private void m62843nR() {
        this.f58283Le = true;
        ValueAnimator valueAnimator = this.f58282Ld;
        if (valueAnimator != null) {
            valueAnimator.setCurrentPlayTime(this.f58285Lg);
            this.f58282Ld.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nS */
    public void m62844nS() {
        this.f58283Le = false;
        ValueAnimator valueAnimator = this.f58282Ld;
        if (valueAnimator != null) {
            this.f58285Lg = valueAnimator.getCurrentPlayTime();
            this.f58282Ld.cancel();
        }
    }
}
