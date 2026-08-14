package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2572a0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f4013a;

    /* JADX INFO: renamed from: b */
    public ObjectAnimator f4014b;

    /* JADX INFO: renamed from: c */
    public final float f4015c;

    /* JADX INFO: renamed from: d */
    public final float f4016d;

    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver f4017e;

    public C2572a0(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m1768a() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            post(new RunnableC2631z(this));
            return;
        }
        ObjectAnimator objectAnimator = this.f4014b;
        if (objectAnimator == null || this.f4013a == null) {
            return;
        }
        objectAnimator.cancel();
        this.f4013a.setLayerType(0, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m1769b() {
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 82.0f), C2325j1.m1518a(getContext(), 25.0f));
        layoutParams.gravity = 17;
        textView.setPadding(0, 0, C2325j1.m1518a(getContext(), 7.0f), 0);
        textView.setBackgroundResource(C1244R.drawable.jutui_native_shake_bg_75);
        textView.setText("摇一摇");
        textView.setTextSize(this.f4016d);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setGravity(21);
        textView.setLayoutParams(layoutParams);
        addView(textView);
        this.f4013a = new ImageView(getContext());
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), this.f4015c), C2325j1.m1518a(getContext(), this.f4015c));
        this.f4013a.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_RED_SHAKE));
        addView(this.f4013a, layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisibility(0);
        post(new RunnableC2629y(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setVisibility(8);
        m1768a();
    }

    public C2572a0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2572a0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4015c = 35.0f;
        this.f4016d = 12.0f;
        m1769b();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.f4017e = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC2627x(this));
    }
}
