package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2630y0 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f4176a;

    /* JADX INFO: renamed from: b */
    public TextView f4177b;

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f4178c;

    /* JADX INFO: renamed from: d */
    public C2583e f4179d;

    /* JADX INFO: renamed from: e */
    public float f4180e;

    /* JADX INFO: renamed from: f */
    public float f4181f;

    public C2630y0(Context context) {
        this(context, (AttributeSet) null, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m1802a() {
        setVisibility(8);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ObjectAnimator objectAnimator = this.f4178c;
            if (objectAnimator != null && this.f4176a != null) {
                objectAnimator.cancel();
                this.f4176a.setLayerType(0, null);
            }
        } else {
            post(new RunnableC2626w0(this));
        }
        C2583e c2583e = this.f4179d;
        if (c2583e != null) {
            c2583e.stop();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1803b() {
        setOrientation(1);
        setGravity(17);
        setBackgroundResource(C1244R.drawable.jutui_shake_bg_80);
        this.f4176a = new ImageView(getContext());
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(C2325j1.m1518a(getContext(), this.f4180e), C2325j1.m1518a(getContext(), this.f4180e));
        this.f4176a.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_SHAKE));
        addView(this.f4176a, layoutParams);
        this.f4177b = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C2325j1.m1518a(getContext(), 2.0f);
        this.f4177b.setText("摇一摇\n查看详情");
        this.f4177b.setTextSize(this.f4181f);
        this.f4177b.setTypeface(Typeface.DEFAULT_BOLD);
        this.f4177b.setTextColor(-1);
        this.f4177b.setGravity(17);
        addView(this.f4177b, layoutParams2);
    }

    /* JADX INFO: renamed from: c */
    public final void m1804c() {
        C2583e c2583e = new C2583e(getContext());
        this.f4179d = c2583e;
        setBackground(c2583e);
        post(new RunnableC2624v0(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setVisibility(8);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ObjectAnimator objectAnimator = this.f4178c;
            if (objectAnimator != null && this.f4176a != null) {
                objectAnimator.cancel();
                this.f4176a.setLayerType(0, null);
            }
        } else {
            post(new RunnableC2626w0(this));
        }
        C2583e c2583e = this.f4179d;
        if (c2583e != null) {
            c2583e.stop();
        }
    }

    public C2630y0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, true);
    }

    public C2630y0(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public C2630y0(Context context, AttributeSet attributeSet, boolean z) {
        super(context, attributeSet);
        this.f4180e = 37.5f;
        this.f4181f = 14.0f;
        if (z) {
            m1803b();
        }
    }

    public C2630y0(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.f4180e = 37.5f;
        this.f4181f = 14.0f;
        m1803b();
    }
}
