package p007cj.mobile.p013jt.core.p014ui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a;
import p007cj.mobile.p013jt.common.lifecycle.InterfaceC2166e;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2300b0;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2497p;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2590g0 extends AbstractC2595i implements InterfaceC2166e, InterfaceC2162a {

    /* JADX INFO: renamed from: r */
    public static final int f4054r = Color.parseColor("#80FFFFFF");

    /* JADX INFO: renamed from: s */
    public static final int f4055s = Color.parseColor("#80000000");

    /* JADX INFO: renamed from: t */
    public static final int f4056t = Color.parseColor("#262626");

    /* JADX INFO: renamed from: u */
    public static final int f4057u = Color.parseColor("#797979");

    /* JADX INFO: renamed from: v */
    public static final int f4058v = Color.parseColor("#BDBDBD");

    /* JADX INFO: renamed from: f */
    public TextView f4059f;

    /* JADX INFO: renamed from: g */
    public C2622u0 f4060g;

    /* JADX INFO: renamed from: h */
    public C2607n f4061h;

    /* JADX INFO: renamed from: i */
    public C2617s f4062i;

    /* JADX INFO: renamed from: j */
    public final C2458b0 f4063j;

    /* JADX INFO: renamed from: k */
    public final boolean f4064k;

    /* JADX INFO: renamed from: l */
    public int f4065l;

    /* JADX INFO: renamed from: m */
    public Activity f4066m;

    /* JADX INFO: renamed from: n */
    public long f4067n;

    /* JADX INFO: renamed from: o */
    public boolean f4068o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f4069p;

    /* JADX INFO: renamed from: q */
    public int f4070q;

    public C2590g0(Context context, C2468g0 c2468g0, JuTuiAdSlot juTuiAdSlot, C2458b0 c2458b0) {
        super(context, c2468g0, juTuiAdSlot, c2458b0);
        this.f4067n = 0L;
        this.f4068o = false;
        this.f4069p = false;
        this.f4070q = 1;
        this.f4063j = c2458b0;
        this.f4064k = c2458b0.m1685a();
        m1782a(c2468g0);
    }

    private void setupCountdownListener(C2468g0 c2468g0) {
        this.f4062i.setCountdownListener(new C2581d0(this, c2468g0));
    }

    /* JADX INFO: renamed from: a */
    public final void m1782a(C2468g0 c2468g0) {
        setClipChildren(false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundResource(C1244R.drawable.jutui_reward_bottom_bg_white);
        linearLayout.setOrientation(1);
        C2468g0 c2468g02 = this.f4075b;
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setOrientation(0);
        C2612p0 c2612p0 = new C2612p0(linearLayout2.getContext());
        c2612p0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c2612p0.setBackgroundColor(f4058v);
        c2612p0.setCornerParams(C2325j1.m1518a(linearLayout2.getContext(), 10.0f));
        String str = c2468g02.f3685b.f3648i;
        if (!TextUtils.isEmpty(str)) {
            C2324j0 c2324j0M1511a = C2324j0.m1511a();
            c2324j0M1511a.getClass();
            c2324j0M1511a.m1514a(str, c2612p0, new C2300b0(c2612p0));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C2325j1.m1518a(linearLayout2.getContext(), 53.0f), C2325j1.m1518a(linearLayout2.getContext(), 53.0f));
        layoutParams.gravity = 17;
        linearLayout2.addView(c2612p0, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(1);
        String str2 = c2468g02.f3685b.f3649j;
        if (!TextUtils.isEmpty(str2)) {
            Context context = linearLayout3.getContext();
            int i = f4056t;
            TextView textView = new TextView(context);
            textView.setText(str2);
            textView.setMaxLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setTextColor(i);
            textView.setTextSize(15);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = C2325j1.m1518a(linearLayout3.getContext(), 10);
            layoutParams2.topMargin = C2325j1.m1518a(linearLayout3.getContext(), 0);
            linearLayout3.addView(textView, layoutParams2);
        }
        String str3 = c2468g02.f3685b.f3644e;
        if (!TextUtils.isEmpty(str3)) {
            Context context2 = linearLayout3.getContext();
            int i2 = f4057u;
            TextView textView2 = new TextView(context2);
            textView2.setText(str3);
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTextColor(i2);
            textView2.setTextSize(12);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.leftMargin = C2325j1.m1518a(linearLayout3.getContext(), 10);
            layoutParams3.topMargin = C2325j1.m1518a(linearLayout3.getContext(), 0);
            linearLayout3.addView(textView2, layoutParams3);
        }
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout2.addView(linearLayout3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = C2325j1.m1518a(getContext(), 24.0f);
        layoutParams4.leftMargin = C2325j1.m1518a(getContext(), 30.0f);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView3 = new TextView(getContext());
        textView3.setId(1002);
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 11.0f);
        textView3.setGravity(17);
        textView3.setBackgroundResource(C1244R.drawable.jutui_region_bg_blue);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        int iM1518a = C2325j1.m1518a(getContext(), 10.0f);
        layoutParams5.setMargins(iM1518a, iM1518a, iM1518a, iM1518a);
        layoutParams5.addRule(13);
        textView3.setLayoutParams(layoutParams5);
        setupCtaContent(textView3);
        linearLayout.addView(textView3);
        this.f4059f = textView3;
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams6.gravity = 80;
        layoutParams6.bottomMargin = C2325j1.m1518a(getContext(), 33.0f);
        addView(linearLayout, layoutParams6);
        C2497p c2497p = this.f4075b.f3686c.f3772u;
        if (c2497p != null && c2497p.f3744a == 1) {
            C2607n c2607n = new C2607n(getContext(), this.f4075b, this.f4063j);
            this.f4061h = c2607n;
            c2607n.setVisibility(8);
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams7.gravity = 17;
            addView(this.f4061h, layoutParams7);
        }
        Context context3 = getContext();
        C2617s c2617s = new C2617s(context3);
        this.f4062i = c2617s;
        c2617s.setDuration(this.f4063j.f3657a);
        this.f4062i.setTextColor(f4054r);
        this.f4062i.setTextSize(12.0f);
        this.f4062i.setBgColor(f4055s);
        this.f4062i.setUseDefaultSize(false);
        this.f4062i.setTextAlign(2);
        this.f4062i.setTextPaddingHorizontal(8);
        this.f4062i.setTextFormatter(new C2575b0());
        this.f4062i.setOnClickListener(new ViewOnClickListenerC2578c0(this));
        setupCountdownListener(c2468g0);
        this.f4062i.m1798e();
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams8.gravity = 53;
        layoutParams8.rightMargin = C2325j1.m1518a(context3, 10.0f);
        layoutParams8.topMargin = (int) ((context3.getResources().getDisplayMetrics().density * 10.0f) + 0.5f);
        addView(this.f4062i, layoutParams8);
        String str4 = c2468g0.f3685b.f3642c;
        int iM1518a2 = C2325j1.m1518a(getContext(), 10.0f);
        int iM1518a3 = C2325j1.m1518a(getContext(), 14.0f);
        C2574b c2574b = new C2574b();
        c2574b.f4022d = "#80000000";
        c2574b.f4020b = "#80FFFFFF";
        c2574b.f4021c = str4;
        View c2577c = new C2577c(getContext(), c2574b);
        FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) c2577c.getLayoutParams();
        if (layoutParams9 == null) {
            layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams9.gravity = 51;
        layoutParams9.leftMargin = iM1518a2;
        layoutParams9.rightMargin = iM1518a2;
        layoutParams9.topMargin = iM1518a3;
        layoutParams9.bottomMargin = iM1518a3;
        c2577c.setLayoutParams(layoutParams9);
        addView(c2577c);
        C2622u0 c2622u0 = new C2622u0(getContext(), this.f4063j);
        this.f4060g = c2622u0;
        c2622u0.setVisibility(8);
        this.f4060g.setCallback(new C2587f0(this));
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams10.gravity = 17;
        addView(this.f4060g, layoutParams10);
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: b */
    public final void mo1326b() {
        C2617s c2617s = this.f4062i;
        if (c2617s != null) {
            c2617s.m1797d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1783d() {
        try {
            C2617s c2617s = this.f4062i;
            if (c2617s != null) {
                c2617s.m1799f();
                this.f4062i = null;
            }
            if (this.f4069p) {
                C2167f.m1329a().f3051e = null;
                this.f4069p = false;
            }
            C2167f.m1329a().f3050d.remove(this);
            C2622u0 c2622u0 = this.f4060g;
            if (c2622u0 != null) {
                c2622u0.setVisibility(8);
                this.f4060g = null;
            }
            C2607n c2607n = this.f4061h;
            if (c2607n != null) {
                c2607n.setVisibility(8);
                this.f4061h = null;
            }
            this.f4059f = null;
            this.f4066m = null;
            C2168a.m1335a("Resources released successfully");
        } catch (Exception e) {
            C2168a.m1338b("Error releasing resources: " + e.getMessage());
        }
    }

    public View getBiuBiuView() {
        C2607n c2607n = this.f4061h;
        if (c2607n != null) {
            return c2607n.getCtaView();
        }
        return null;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getHotRegionView() {
        return this.f4059f;
    }

    public View getRewardView() {
        C2622u0 c2622u0 = this.f4060g;
        if (c2622u0 != null) {
            return c2622u0.getRewardContainer();
        }
        return null;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2595i, p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2630y0 getShakeView() {
        return null;
    }

    public void setTargetActivity(Activity activity) {
        this.f4066m = activity;
        C2167f c2167fM1329a = C2167f.m1329a();
        if (c2167fM1329a.f3050d.contains(this)) {
            return;
        }
        c2167fM1329a.f3050d.add(this);
    }

    private void setupCtaContent(TextView textView) {
        if (this.f4064k) {
            C2600j1.m1786a(textView, JuTuiAssets.getImageDrawable(JuTuiAssets.IC_PHONE_SHAKE), new Pair(Float.valueOf(19.0f), Float.valueOf(15.0f)), "摇一摇或点击广告\n跳转三方应用或者打开落地页", 1, 0);
        } else {
            textView.setText("点击广告\n跳转三方应用或者打开落地页");
        }
    }

    @Override // p007cj.mobile.p013jt.common.lifecycle.InterfaceC2162a
    /* JADX INFO: renamed from: a */
    public final void mo1325a() {
        C2617s c2617s = this.f4062i;
        if (c2617s != null) {
            c2617s.m1796c();
        }
    }
}
