package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.reward.AbstractC2533f;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2622u0 extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f4163a;

    /* JADX INFO: renamed from: b */
    public FrameLayout f4164b;

    /* JADX INFO: renamed from: c */
    public final C2458b0 f4165c;

    /* JADX INFO: renamed from: d */
    public InterfaceC2620t0 f4166d;

    public C2622u0(Context context, C2458b0 c2458b0) {
        super(context);
        this.f4165c = c2458b0;
        setBackgroundColor(Color.parseColor("#80000000"));
        setOrientation(1);
        setGravity(17);
        m1801b();
        m1800a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1800a() {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = C2325j1.m1518a(getContext(), 18.0f);
        textView.setTextColor(Color.parseColor("#80FFFFFF"));
        textView.setTextSize(2, 11.0f);
        textView.setGravity(17);
        if (this.f4165c.f3658b) {
            C2600j1.m1786a(textView, JuTuiAssets.getImageDrawable(JuTuiAssets.IC_PHONE_SHAKE), new Pair(Float.valueOf(19.0f), Float.valueOf(15.0f)), "摇一摇或点击查看详情", 0, 1);
        } else {
            textView.setText("点击查看详情");
        }
        addView(textView, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m1801b() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        String str = AbstractC2533f.f3884b;
        C2324j0.m1511a().m1515a(str, new C2616r0(this, frameLayout, str));
        frameLayout.setPadding(C2325j1.m1518a(getContext(), 20.0f), 0, C2325j1.m1518a(getContext(), 20.0f), C2325j1.m1518a(getContext(), 18.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C2325j1.m1518a(getContext(), 260.0f), C2325j1.m1518a(getContext(), 282.0f));
        layoutParams.gravity = 17;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(getContext(), 53.0f));
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = C2325j1.m1518a(getContext(), 18.0f);
        String str2 = AbstractC2533f.f3891i;
        C2324j0.m1511a().m1515a(str2, new C2616r0(this, frameLayout2, str2));
        TextView textView = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 1;
        layoutParams3.topMargin = C2325j1.m1518a(getContext(), 13.0f);
        textView.setText("继续观看");
        textView.setTextColor(-1);
        textView.setTextSize(2, 16.0f);
        frameLayout2.addView(textView, layoutParams3);
        frameLayout2.setClickable(true);
        frameLayout.addView(frameLayout2, layoutParams2);
        this.f4163a = textView;
        this.f4164b = frameLayout2;
        TextView textView2 = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        textView2.setText("残忍拒绝");
        textView2.setTextColor(Color.parseColor("#797979"));
        textView2.setTextSize(2, 11.0f);
        textView2.setGravity(17);
        textView2.setOnClickListener(new ViewOnClickListenerC2618s0(this));
        frameLayout.addView(textView2, layoutParams4);
        addView(frameLayout, layoutParams);
    }

    public View getRewardContainer() {
        return this.f4164b;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setCallback(InterfaceC2620t0 interfaceC2620t0) {
        this.f4166d = interfaceC2620t0;
    }
}
