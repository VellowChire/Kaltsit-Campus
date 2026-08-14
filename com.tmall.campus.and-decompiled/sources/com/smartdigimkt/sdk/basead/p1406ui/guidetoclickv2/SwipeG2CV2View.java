package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.C17661d1;
import com.smartdigimkt.p1310d2.ViewTreeObserverOnGlobalLayoutListenerC17658c1;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeG2CV2View extends BaseG2CV2View {
    public static final int SWIPE_TYPE_ALL = 3;
    public static final int SWIPE_TYPE_HORIZONTAL = 1;
    public static final int SWIPE_TYPE_VERTICAL = 2;

    /* JADX INFO: renamed from: h */
    public LinearLayout f69750h;

    /* JADX INFO: renamed from: i */
    public FrameLayout f69751i;

    /* JADX INFO: renamed from: j */
    public FrameLayout f69752j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f69753k;

    /* JADX INFO: renamed from: l */
    public ImageView f69754l;

    /* JADX INFO: renamed from: m */
    public ImageView f69755m;

    /* JADX INFO: renamed from: n */
    public ImageView f69756n;

    /* JADX INFO: renamed from: o */
    public ImageView f69757o;

    /* JADX INFO: renamed from: p */
    public ImageView f69758p;

    /* JADX INFO: renamed from: q */
    public ImageView f69759q;

    /* JADX INFO: renamed from: r */
    public ImageView f69760r;

    /* JADX INFO: renamed from: s */
    public ImageView f69761s;

    /* JADX INFO: renamed from: t */
    public int f69762t;

    /* JADX INFO: renamed from: u */
    public AnimatorSet f69763u;

    /* JADX INFO: renamed from: v */
    public boolean f69764v;

    public SwipeG2CV2View(Context context) {
        super(context);
        this.f69762t = 3;
    }

    /* JADX INFO: renamed from: a */
    public static void m77831a(SwipeG2CV2View swipeG2CV2View) {
        swipeG2CV2View.getClass();
        try {
            AnimatorSet animatorSet = swipeG2CV2View.f69763u;
            if (animatorSet != null) {
                animatorSet.start();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77833c() {
        LinearLayout linearLayout = this.f69750h;
        if (linearLayout == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = linearLayout.getViewTreeObserver();
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            this.f69750h.post(new Runnable() { // from class: com.smartdigimkt.sdk.basead.ui.guidetoclickv2.SwipeG2CV2View$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m77832b();
                }
            });
        } else {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC17658c1(this));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m77834d() {
        try {
            FrameLayout frameLayout = this.f69751i;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.f69752j;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
            FrameLayout frameLayout3 = this.f69753k;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            int i = this.f69762t;
            if (i == 1) {
                FrameLayout frameLayout4 = this.f69751i;
                if (frameLayout4 != null) {
                    frameLayout4.setVisibility(0);
                }
                this.f69757o = this.f69754l;
                return;
            }
            if (i != 2) {
                FrameLayout frameLayout5 = this.f69753k;
                if (frameLayout5 != null) {
                    frameLayout5.setVisibility(0);
                }
                this.f69757o = this.f69756n;
                return;
            }
            FrameLayout frameLayout6 = this.f69752j;
            if (frameLayout6 != null) {
                frameLayout6.setVisibility(0);
            }
            this.f69757o = this.f69755m;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void m77832b() {
        if (this.f69764v) {
            return;
        }
        try {
            if (this.f69757o == null) {
                return;
            }
            try {
                AnimatorSet animatorSet = this.f69763u;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f69763u = null;
                }
            } catch (Throwable unused) {
            }
            this.f69757o.setTranslationX(0.0f);
            this.f69757o.setTranslationY(0.0f);
            int i = this.f69762t;
            float fMax = 10.0f;
            if (i == 1) {
                ImageView imageView = this.f69758p;
                if (imageView == null) {
                    return;
                }
                int width = imageView.getWidth();
                int width2 = this.f69757o.getWidth();
                if (width > 0) {
                    fMax = Math.max(10.0f, (width - Math.max(0, width2)) / 2.0f);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69757o, "translationX", 0.0f, -fMax, 0.0f, fMax, 0.0f);
                objectAnimatorOfFloat.setDuration(6000L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f69763u = animatorSet2;
                animatorSet2.play(objectAnimatorOfFloat);
                this.f69763u.start();
                this.f69764v = true;
                return;
            }
            if (i == 2) {
                ImageView imageView2 = this.f69759q;
                if (imageView2 == null) {
                    return;
                }
                int height = imageView2.getHeight();
                int height2 = this.f69757o.getHeight();
                if (height > 0) {
                    fMax = Math.max(10.0f, (height - Math.max(0, height2)) / 2.0f);
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69757o, "translationY", 0.0f, -fMax, 0.0f);
                objectAnimatorOfFloat2.setDuration(4200L);
                objectAnimatorOfFloat2.setRepeatCount(-1);
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.f69763u = animatorSet3;
                animatorSet3.play(objectAnimatorOfFloat2);
                this.f69763u.start();
                this.f69764v = true;
                return;
            }
            ImageView imageView3 = this.f69760r;
            if (imageView3 != null && this.f69761s != null) {
                float fMax2 = imageView3.getWidth() <= 0 ? 10.0f : Math.max(10.0f, (r7 - Math.max(0, this.f69757o.getWidth())) / 2.0f);
                int height3 = this.f69761s.getHeight();
                int height4 = this.f69757o.getHeight();
                if (height3 > 0) {
                    fMax = Math.max(10.0f, (height3 - Math.max(0, height4)) / 2.0f);
                }
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f69757o, "translationX", 0.0f, -fMax2, 0.0f, fMax2, 0.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f69757o, "translationY", 0.0f, -fMax, 0.0f, fMax, 0.0f);
                objectAnimatorOfFloat3.setDuration(6000L);
                objectAnimatorOfFloat4.setDuration(6000L);
                AnimatorSet animatorSet4 = new AnimatorSet();
                this.f69763u = animatorSet4;
                animatorSet4.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                this.f69763u.addListener(new C17661d1(this));
                this.f69763u.start();
                this.f69764v = true;
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void initView(int i, int i2) {
        try {
            if (getContext() == null) {
                return;
            }
            setClickable(false);
            setFocusable(false);
            setBackgroundColor(0);
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "swipe_g2c_v2_guide", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false);
            this.f69750h = linearLayout;
            linearLayout.setClipChildren(false);
            this.f69750h.setBackgroundColor(0);
            int iM78322a = AbstractC19247k.m78322a(getContext(), "swipe_stack_horizontal", "id");
            int iM78322a2 = AbstractC19247k.m78322a(getContext(), "swipe_stack_vertical", "id");
            int iM78322a3 = AbstractC19247k.m78322a(getContext(), "swipe_stack_cross", "id");
            int iM78322a4 = AbstractC19247k.m78322a(getContext(), "swipe_finger_horizontal", "id");
            int iM78322a5 = AbstractC19247k.m78322a(getContext(), "swipe_finger_vertical", "id");
            int iM78322a6 = AbstractC19247k.m78322a(getContext(), "swipe_finger_cross", "id");
            int iM78322a7 = AbstractC19247k.m78322a(getContext(), "swipe_arrow_horizontal_full", "id");
            int iM78322a8 = AbstractC19247k.m78322a(getContext(), "swipe_arrow_vertical_full", "id");
            int iM78322a9 = AbstractC19247k.m78322a(getContext(), "swipe_cross_horizontal_full", "id");
            int iM78322a10 = AbstractC19247k.m78322a(getContext(), "swipe_cross_vertical_full", "id");
            int iM78322a11 = AbstractC19247k.m78322a(getContext(), "swipe_hint_text", "id");
            String string = getContext().getString(AbstractC19247k.m78322a(getContext(), "g2c_swipe_hint_text", "string"));
            this.f69751i = (FrameLayout) this.f69750h.findViewById(iM78322a);
            this.f69752j = (FrameLayout) this.f69750h.findViewById(iM78322a2);
            this.f69753k = (FrameLayout) this.f69750h.findViewById(iM78322a3);
            this.f69754l = (ImageView) this.f69750h.findViewById(iM78322a4);
            this.f69755m = (ImageView) this.f69750h.findViewById(iM78322a5);
            this.f69756n = (ImageView) this.f69750h.findViewById(iM78322a6);
            TextView textView = (TextView) this.f69750h.findViewById(iM78322a11);
            textView.setTextSize(2, 12.0f);
            textView.setText(string);
            this.f69758p = (ImageView) this.f69750h.findViewById(iM78322a7);
            this.f69759q = (ImageView) this.f69750h.findViewById(iM78322a8);
            this.f69760r = (ImageView) this.f69750h.findViewById(iM78322a9);
            this.f69761s = (ImageView) this.f69750h.findViewById(iM78322a10);
            m77834d();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            boolean z = i == 2;
            boolean zM78340f = AbstractC19247k.m78340f(getContext());
            if (!z && !zM78340f) {
                layoutParams.bottomMargin = AbstractC19247k.m78321a(getContext(), 195.0f);
            }
            addView(this.f69750h, layoutParams);
            m77833c();
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void pauseAnim() {
        try {
            AnimatorSet animatorSet = this.f69763u;
            if (animatorSet != null) {
                animatorSet.pause();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        try {
            AnimatorSet animatorSet = this.f69763u;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f69763u = null;
            }
        } catch (Throwable unused) {
        }
        try {
            LinearLayout linearLayout = this.f69750h;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            this.f69764v = false;
        } catch (Throwable unused2) {
        }
        super.release();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void resumeAnim() {
        try {
            AnimatorSet animatorSet = this.f69763u;
            if (animatorSet != null) {
                animatorSet.resume();
            }
        } catch (Throwable unused) {
        }
    }

    public void setSwipeType(int i) {
        if (i != 1 && i != 2 && i != 3) {
            i = 3;
        }
        this.f69762t = i;
    }

    public SwipeG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f69762t = 3;
    }

    public SwipeG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69762t = 3;
    }
}
