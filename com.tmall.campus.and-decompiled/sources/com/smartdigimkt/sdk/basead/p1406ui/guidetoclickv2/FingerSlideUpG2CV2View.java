package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class FingerSlideUpG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public int f69669h;

    /* JADX INFO: renamed from: i */
    public int f69670i;

    /* JADX INFO: renamed from: j */
    public ImageView f69671j;

    /* JADX INFO: renamed from: k */
    public ImageView f69672k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f69673l;

    /* JADX INFO: renamed from: m */
    public ObjectAnimator f69674m;

    /* JADX INFO: renamed from: n */
    public ObjectAnimator f69675n;

    /* JADX INFO: renamed from: o */
    public float f69676o;

    /* JADX INFO: renamed from: p */
    public float f69677p;

    /* JADX INFO: renamed from: q */
    public int f69678q;

    /* JADX INFO: renamed from: r */
    public float f69679r;

    public FingerSlideUpG2CV2View(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77823a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (motionEvent.getY() > this.f69679r) {
                return false;
            }
            this.f69676o = motionEvent.getY();
            return true;
        }
        if (action == 1) {
            if (this.f69677p <= this.f69669h) {
                return false;
            }
            InterfaceC17953e interfaceC17953e = this.f69657e;
            if (interfaceC17953e != null) {
                interfaceC17953e.mo76567a(11, 48);
            }
            return true;
        }
        if (action != 2) {
            return false;
        }
        this.f69677p = Math.abs(motionEvent.getY() - this.f69676o) + this.f69677p;
        this.f69676o = motionEvent.getY();
        return false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        this.f69669h = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (i == 2) {
            LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_finger_slide_up_s", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
            this.f69670i = AbstractC19247k.m78321a(getContext(), 44.0f);
            int i3 = this.f69678q;
            if (i3 > 0) {
                setPadding(0, 0, 0, i3);
            }
        } else {
            LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_finger_slide_up", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
            this.f69670i = AbstractC19247k.m78321a(getContext(), 178.0f);
            int iM78321a = AbstractC19247k.m78321a(getContext(), 192.0f);
            this.f69678q = iM78321a;
            setPadding(0, 0, 0, iM78321a);
        }
        this.f69672k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_finger", "id"));
        this.f69671j = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_point", "id"));
        startAnim();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (m77823a(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > 0) {
            this.f69679r = r1 - this.f69678q;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m77823a(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        AnimatorSet animatorSet = this.f69673l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ObjectAnimator objectAnimator = this.f69674m;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f69674m.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f69675n;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            this.f69675n.cancel();
        }
        AnimatorSet animatorSet = this.f69673l;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f69673l.cancel();
            this.f69673l = null;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        AnimatorSet animatorSet = this.f69673l;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void startAnim() {
        if (this.f69673l == null) {
            ImageView imageView = this.f69672k;
            float f = -this.f69670i;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, f, f);
            this.f69674m = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f69674m.setRepeatCount(-1);
            ImageView imageView2 = this.f69671j;
            float f2 = -this.f69670i;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "translationY", 0.0f, f2, f2);
            this.f69675n = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f69675n.setRepeatCount(-1);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f69673l = animatorSet;
            animatorSet.playTogether(this.f69674m, this.f69675n);
            this.f69673l.start();
        }
    }

    public void updateIsEmptyHalfInterLayout() {
        this.f69678q = AbstractC19247k.m78321a(getContext(), 80.0f);
    }

    public FingerSlideUpG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public FingerSlideUpG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
