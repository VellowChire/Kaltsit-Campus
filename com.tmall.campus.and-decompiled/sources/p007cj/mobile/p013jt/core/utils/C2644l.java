package p007cj.mobile.p013jt.core.utils;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import p007cj.mobile.p013jt.common.utils.C2300b0;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.common.video.C2396n;
import p007cj.mobile.p013jt.core.JuTuiAssets;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;
import p007cj.mobile.p013jt.core.p014ui.widget.C2574b;
import p007cj.mobile.p013jt.core.p014ui.widget.C2577c;
import p007cj.mobile.p013jt.core.p014ui.widget.C2592h;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2644l {

    /* JADX INFO: renamed from: a */
    public float f4219a = 1.0f;

    /* JADX INFO: renamed from: b */
    public final C2458b0 f4220b;

    /* JADX INFO: renamed from: c */
    public C2592h f4221c;

    public C2644l(C2458b0 c2458b0) {
        this.f4220b = c2458b0;
    }

    /* JADX INFO: renamed from: a */
    public final void m1817a(C2592h c2592h) {
        this.f4221c = c2592h;
    }

    /* JADX INFO: renamed from: a */
    public final void m1815a(FrameLayout frameLayout, C2468g0 c2468g0, int i) {
        if (!c2468g0.f3686c.f3757f) {
            m1814a(frameLayout, i);
            return;
        }
        C2617s c2617s = new C2617s(frameLayout.getContext());
        c2617s.setDuration(this.f4220b.f3657a);
        c2617s.setTextColor(Color.parseColor("#ffffff"));
        c2617s.setTextSize(12.0f / this.f4219a);
        c2617s.setBgColor(Color.parseColor("#80000000"));
        c2617s.setOnClickListener(new ViewOnClickListenerC2642j(this, c2468g0, frameLayout, c2617s));
        c2617s.setCountdownListener(new C2643k(this, c2468g0, frameLayout, c2617s));
        c2617s.m1798e();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 53;
        layoutParams.rightMargin = C2325j1.m1518a(frameLayout.getContext(), 10.0f / this.f4219a);
        layoutParams.topMargin = C2325j1.m1518a(frameLayout.getContext(), 10.0f / this.f4219a);
        frameLayout.addView(c2617s, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public final void m1814a(ViewGroup viewGroup, int i) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        float f = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2325j1.m1518a(viewGroup.getContext(), f / this.f4219a), C2325j1.m1518a(viewGroup.getContext(), f / this.f4219a));
        layoutParams.rightMargin = C2325j1.m1518a(viewGroup.getContext(), 6.0f / this.f4219a);
        layoutParams.topMargin = C2325j1.m1518a(viewGroup.getContext(), 6.0f / this.f4219a);
        layoutParams.gravity = 53;
        imageView.setImageBitmap(JuTuiAssets.getAsset2Bitmap(viewGroup.getContext(), JuTuiAssets.IC_EXPRESS_CLOSE));
        imageView.setOnClickListener(new ViewOnClickListenerC2641i(this));
        viewGroup.addView(imageView, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d A[PHI: r4 r10 r12
  0x007d: PHI (r4v1 float) = (r4v0 float), (r4v2 float) binds: [B:29:0x00da, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r10v21 int) = (r10v7 int), (r10v25 int) binds: [B:29:0x00da, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r12v12 float) = (r12v2 float), (r12v18 float) binds: [B:29:0x00da, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2390k m1812a(ViewGroup viewGroup, String str, String str2, float f, float f2, int i) {
        int iM1488e;
        int iM1487d;
        float f3;
        float f4;
        int i2;
        int i3;
        int i4;
        C2390k c2390kM1601a = C2396n.m1601a(viewGroup.getContext(), this.f4220b.f3659c);
        c2390kM1601a.setBackgroundColor(Color.parseColor("#88000000"));
        c2390kM1601a.m1592a(str, ImageView.ScaleType.FIT_CENTER);
        c2390kM1601a.setDataSource(str2);
        c2390kM1601a.setScaleType(1);
        C2592h c2592h = this.f4221c;
        if (c2592h != null) {
            c2592h.f4071a.f4078e = c2390kM1601a;
        }
        if (f != 0.0f && f2 != 0.0f) {
            int iM1518a = C2325j1.m1518a(viewGroup.getContext(), f / this.f4219a);
            int iM1518a2 = C2325j1.m1518a(viewGroup.getContext(), f2 / this.f4219a);
            iM1488e = iM1518a - C2325j1.m1518a(viewGroup.getContext(), i * 2);
            iM1487d = iM1518a2 - C2325j1.m1518a(viewGroup.getContext(), 0);
            float f5 = iM1488e;
            f3 = iM1487d;
            f4 = 1.7777778f;
            if (f5 / f3 > 1.7777778f) {
                i4 = (int) (f3 * 1.7777778f);
                i3 = iM1487d;
            } else {
                i3 = (int) (f5 / 1.7777778f);
                i4 = iM1488e;
            }
            if (i4 > iM1488e) {
                i3 = (int) (f5 / 1.7777778f);
            } else {
                iM1488e = i4;
            }
            if (i3 <= iM1487d) {
                iM1487d = i3;
            }
        } else {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null && (i2 = layoutParams.width) > 0 && layoutParams.height > 0) {
                int iM1518a3 = i2 - C2325j1.m1518a(viewGroup.getContext(), i * 2);
                iM1487d = layoutParams.height - C2325j1.m1518a(viewGroup.getContext(), 0);
                iM1488e = iM1518a3;
            } else {
                iM1488e = C2313f1.m1488e(viewGroup.getContext()) - C2325j1.m1518a(viewGroup.getContext(), i * 2);
                iM1487d = C2313f1.m1487d(viewGroup.getContext()) - C2325j1.m1518a(viewGroup.getContext(), 0);
            }
            float f6 = iM1488e;
            f3 = iM1487d;
            f4 = 0.5625f;
            if (f6 / f3 > 0.5625f) {
                iM1488e = (int) (f3 * f4);
            } else {
                iM1487d = (int) (f6 / 0.5625f);
            }
        }
        Pair pair = new Pair(Integer.valueOf(iM1488e), Integer.valueOf(iM1487d));
        int iIntValue = ((Integer) pair.first).intValue();
        int iIntValue2 = ((Integer) pair.second).intValue();
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setBackgroundColor(Color.parseColor("#88000000"));
        frameLayout.addView(c2390kM1601a, new FrameLayout.LayoutParams(-1, -1));
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iIntValue, iIntValue2);
            layoutParams2.gravity = 17;
            float f7 = i;
            layoutParams2.rightMargin = C2325j1.m1518a(viewGroup.getContext(), f7);
            layoutParams2.leftMargin = C2325j1.m1518a(viewGroup.getContext(), f7);
            layoutParams2.topMargin = C2325j1.m1518a(viewGroup.getContext(), 0);
            viewGroup.addView(frameLayout, layoutParams2);
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue, iIntValue2);
            layoutParams3.gravity = 17;
            float f8 = i;
            layoutParams3.leftMargin = C2325j1.m1518a(viewGroup.getContext(), f8);
            layoutParams3.rightMargin = C2325j1.m1518a(viewGroup.getContext(), f8);
            layoutParams3.topMargin = C2325j1.m1518a(viewGroup.getContext(), 0);
            viewGroup.addView(frameLayout, layoutParams3);
        }
        return c2390kM1601a;
    }

    /* JADX INFO: renamed from: a */
    public final RunnableC2567k m1813a(ViewGroup viewGroup, String str, float f, float f2, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        RunnableC2567k runnableC2567k = new RunnableC2567k(viewGroup.getContext());
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(f == 0.0f ? -2 : C2325j1.m1518a(viewGroup.getContext(), f / this.f4219a), f2 != 0.0f ? C2325j1.m1518a(viewGroup.getContext(), f2 / this.f4219a) : -2);
            layoutParams.gravity = 17;
            float f3 = i;
            layoutParams.rightMargin = C2325j1.m1518a(runnableC2567k.getContext(), f3);
            layoutParams.leftMargin = C2325j1.m1518a(runnableC2567k.getContext(), f3);
            layoutParams.topMargin = C2325j1.m1518a(runnableC2567k.getContext(), 0);
            viewGroup.addView(runnableC2567k, layoutParams);
        } else {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(f == 0.0f ? -2 : C2325j1.m1518a(viewGroup.getContext(), f / this.f4219a), f2 != 0.0f ? C2325j1.m1518a(viewGroup.getContext(), f2 / this.f4219a) : -2);
            layoutParams2.gravity = 17;
            float f4 = i;
            layoutParams2.leftMargin = C2325j1.m1518a(runnableC2567k.getContext(), f4);
            layoutParams2.rightMargin = C2325j1.m1518a(runnableC2567k.getContext(), f4);
            layoutParams2.topMargin = C2325j1.m1518a(runnableC2567k.getContext(), 0);
            viewGroup.addView(runnableC2567k, layoutParams2);
        }
        C2324j0 c2324j0M1511a = C2324j0.m1511a();
        c2324j0M1511a.getClass();
        c2324j0M1511a.m1514a(str, runnableC2567k, new C2300b0(runnableC2567k));
        return runnableC2567k;
    }

    /* JADX INFO: renamed from: a */
    public final void m1816a(FrameLayout frameLayout, String str, int i, int i2) {
        C2574b c2574b = new C2574b();
        c2574b.f4022d = "#80000000";
        c2574b.f4021c = str;
        View c2577c = new C2577c(frameLayout.getContext(), c2574b);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c2577c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 51;
        float f = this.f4219a;
        int i3 = (int) (i / f);
        int i4 = (int) (i2 / f);
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i3;
        layoutParams.topMargin = i4;
        layoutParams.bottomMargin = i4;
        c2577c.setLayoutParams(layoutParams);
        frameLayout.addView(c2577c);
    }
}
