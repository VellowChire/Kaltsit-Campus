package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.motion.widget.Key;
import com.smartdigimkt.p1310d2.C17667f1;
import com.smartdigimkt.p1310d2.C17670g1;
import com.smartdigimkt.p1310d2.InterfaceC17673h1;
import com.smartdigimkt.p1310d2.RunnableC17664e1;
import com.smartdigimkt.p1372n2.C18340v;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: loaded from: classes6.dex */
public class TwistG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f69765s = 0;

    /* JADX INFO: renamed from: h */
    public RelativeLayout f69766h;

    /* JADX INFO: renamed from: i */
    public ImageView f69767i;

    /* JADX INFO: renamed from: j */
    public AnimatorSet f69768j;

    /* JADX INFO: renamed from: k */
    public SensorManager f69769k;

    /* JADX INFO: renamed from: l */
    public Sensor f69770l;

    /* JADX INFO: renamed from: m */
    public C18340v f69771m;

    /* JADX INFO: renamed from: n */
    public float f69772n;

    /* JADX INFO: renamed from: o */
    public float f69773o;

    /* JADX INFO: renamed from: p */
    public float f69774p;

    /* JADX INFO: renamed from: q */
    public InterfaceC17673h1 f69775q;

    /* JADX INFO: renamed from: r */
    public boolean f69776r;

    public TwistG2CV2View(Context context) {
        super(context);
        this.f69772n = 30.0f;
        this.f69773o = 30.0f;
        this.f69774p = 30.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m77836a(int i) {
        try {
            if (getContext() == null) {
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "twist_g2c_v2_guide", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false);
            this.f69766h = relativeLayout;
            if (relativeLayout == null) {
                return;
            }
            relativeLayout.setClipChildren(false);
            this.f69766h.setBackgroundColor(0);
            this.f69767i = (ImageView) this.f69766h.findViewById(AbstractC19247k.m78322a(getContext(), "twist_phone_icon", "id"));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            if (i == 2) {
                layoutParams.addRule(13);
            } else {
                layoutParams.addRule(12);
                layoutParams.bottomMargin = AbstractC19247k.m78321a(getContext(), 190.0f);
            }
            addView(this.f69766h, layoutParams);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77837b() {
        try {
            if (this.f69767i == null) {
                return;
            }
            AnimatorSet animatorSet = this.f69768j;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f69768j.removeAllListeners();
                this.f69768j = null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69767i, Key.ROTATION, 0.0f, 30.0f);
            objectAnimatorOfFloat.setDuration(750L);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69767i, Key.ROTATION, 30.0f, -30.0f);
            objectAnimatorOfFloat2.setDuration(750L);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt2.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f69767i, Key.ROTATION, -30.0f, 0.0f);
            objectAnimatorOfFloat3.setDuration(750L);
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt3.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f69767i, "rotationY", 0.0f, 60.0f);
            objectAnimatorOfFloat4.setDuration(1500L);
            ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt4.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f69767i, "rotationY", 60.0f, -60.0f);
            objectAnimatorOfFloat5.setDuration(1500L);
            ValueAnimator valueAnimatorOfInt5 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt5.setDuration(100L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f69767i, "rotationY", -60.0f, -30.0f);
            objectAnimatorOfFloat6.setDuration(1500L);
            ValueAnimator valueAnimatorOfInt6 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt6.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f69768j = animatorSet2;
            animatorSet2.playSequentially(objectAnimatorOfFloat, valueAnimatorOfInt, objectAnimatorOfFloat2, valueAnimatorOfInt2, objectAnimatorOfFloat3, valueAnimatorOfInt3, objectAnimatorOfFloat4, valueAnimatorOfInt4, objectAnimatorOfFloat5, valueAnimatorOfInt5, objectAnimatorOfFloat6, valueAnimatorOfInt6);
            this.f69768j.addListener(new C17667f1(this));
            this.f69768j.start();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77838c() {
        if (this.f69771m != null) {
            return;
        }
        if (this.f69769k == null) {
            this.f69769k = (SensorManager) getContext().getSystemService(o0O0o.o00OoO0o);
        }
        SensorManager sensorManager = this.f69769k;
        if (sensorManager == null) {
            return;
        }
        if (this.f69770l == null) {
            this.f69770l = sensorManager.getDefaultSensor(4);
        }
        Sensor sensor = this.f69770l;
        if (sensor == null) {
            return;
        }
        C18340v c18340v = new C18340v(this.f69772n, this.f69773o, this.f69774p, new C17670g1(this));
        this.f69771m = c18340v;
        this.f69769k.registerListener(c18340v, sensor, 100000);
    }

    /* JADX INFO: renamed from: d */
    public final void m77839d() {
        try {
            ImageView imageView = this.f69767i;
            if (imageView == null) {
                return;
            }
            int width = imageView.getWidth();
            int height = this.f69767i.getHeight();
            if (width <= 0) {
                post(new Runnable() { // from class: com.smartdigimkt.sdk.basead.ui.guidetoclickv2.TwistG2CV2View$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m77839d();
                    }
                });
                return;
            }
            this.f69767i.setPivotX(width / 2.0f);
            this.f69767i.setPivotY(height / 2.0f);
            this.f69767i.setRotation(0.0f);
            this.f69767i.setRotationX(0.0f);
            m77837b();
        } catch (Throwable unused) {
        }
    }

    public C18340v getTwistSensorEventListener() {
        return this.f69771m;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void initView(int i, int i2) {
        try {
            if (getContext() == null) {
                return;
            }
            m77836a(i);
            post(new RunnableC17664e1(this));
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C18340v c18340v;
        super.onDetachedFromWindow();
        SensorManager sensorManager = this.f69769k;
        if (sensorManager != null && (c18340v = this.f69771m) != null) {
            sensorManager.unregisterListener(c18340v);
            this.f69771m = null;
        }
        try {
            AnimatorSet animatorSet = this.f69768j;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.f69768j.cancel();
                this.f69768j = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        C18340v c18340v;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.f69776r) {
                m77838c();
            }
            resumeAnim();
        } else {
            SensorManager sensorManager = this.f69769k;
            if (sensorManager != null && (c18340v = this.f69771m) != null) {
                sensorManager.unregisterListener(c18340v);
                this.f69771m = null;
            }
            pauseAnim();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void pauseAnim() {
        try {
            AnimatorSet animatorSet = this.f69768j;
            if (animatorSet == null || !animatorSet.isRunning()) {
                return;
            }
            this.f69768j.pause();
        } catch (Throwable unused) {
        }
    }

    public void registerGyroscopeAfterShowNotified() {
        this.f69776r = true;
        m77838c();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        C18340v c18340v;
        try {
            this.f69776r = false;
            SensorManager sensorManager = this.f69769k;
            if (sensorManager != null && (c18340v = this.f69771m) != null) {
                sensorManager.unregisterListener(c18340v);
                this.f69771m = null;
            }
            try {
                AnimatorSet animatorSet = this.f69768j;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.f69768j.cancel();
                    this.f69768j = null;
                }
            } catch (Throwable unused) {
            }
            this.f69769k = null;
            this.f69770l = null;
            this.f69775q = null;
            super.release();
        } catch (Throwable unused2) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void resumeAnim() {
        try {
            AnimatorSet animatorSet = this.f69768j;
            if (animatorSet != null) {
                animatorSet.resume();
            }
        } catch (Throwable unused) {
        }
    }

    public void setTwistConfig(float f, float f2, float f3, InterfaceC17673h1 interfaceC17673h1) {
        this.f69772n = f;
        this.f69773o = f2;
        this.f69774p = f3;
        this.f69775q = interfaceC17673h1;
    }

    public TwistG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f69772n = 30.0f;
        this.f69773o = 30.0f;
        this.f69774p = 30.0f;
    }

    public TwistG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69772n = 30.0f;
        this.f69773o = 30.0f;
        this.f69774p = 30.0f;
    }
}
