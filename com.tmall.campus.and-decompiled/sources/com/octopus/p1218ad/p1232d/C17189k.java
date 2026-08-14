package com.octopus.p1218ad.p1232d;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.beizi.fusion.widget.ScrollClickView;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1257e.C17192a;

/* JADX INFO: renamed from: com.octopus.ad.d.k */
/* JADX INFO: compiled from: ScrollClickUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17189k {

    /* JADX INFO: renamed from: a */
    int f63104a;

    /* JADX INFO: renamed from: b */
    int f63105b;

    /* JADX INFO: renamed from: c */
    private Context f63106c;

    /* JADX INFO: renamed from: d */
    private int f63107d;

    /* JADX INFO: renamed from: e */
    private int f63108e;

    /* JADX INFO: renamed from: f */
    private a f63109f = null;

    /* JADX INFO: renamed from: g */
    private boolean f63110g = false;

    /* JADX INFO: renamed from: h */
    private int f63111h = 200;

    /* JADX INFO: renamed from: i */
    private C17192a f63112i;

    /* JADX INFO: renamed from: com.octopus.ad.d.k$a */
    /* JADX INFO: compiled from: ScrollClickUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74552a(C17088d c17088d);
    }

    public C17189k(Context context) {
        this.f63106c = context;
    }

    /* JADX INFO: renamed from: a */
    public void m74547a() {
        m74548a(1000);
        m74551b(0);
    }

    /* JADX INFO: renamed from: a */
    public void m74548a(int i) {
        this.f63107d = i;
    }

    /* JADX INFO: renamed from: b */
    public void m74551b(int i) {
        this.f63108e = i;
    }

    /* JADX INFO: renamed from: a */
    public void m74549a(a aVar) {
        this.f63109f = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m74550b() {
        this.f63110g = false;
        C17192a c17192a = this.f63112i;
        if (c17192a != null) {
            c17192a.m74622b();
        }
        this.f63109f = null;
        this.f63106c = null;
        this.f63112i = null;
        this.f63111h = 200;
    }

    /* JADX INFO: renamed from: a */
    public View m74546a(final int i, final int i2, String str) {
        C17177f.m74449a("ScrollClickUtil", "enter getScrollClick");
        if (this.f63106c == null) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = "向上滑动跳转至\n第三方应用或详情页";
            }
            C17192a c17192a = new C17192a(this.f63106c);
            this.f63112i = c17192a;
            c17192a.setScrollDirection(ScrollClickView.DIR_UP);
            this.f63112i.setTitleText(str);
            int i3 = Integer.parseInt("35");
            int i4 = Integer.parseInt("56");
            float f = i / 360.0f;
            this.f63112i.setTitleFont((int) (10.0f * f));
            this.f63112i.setHandWidth((int) (i3 * f));
            this.f63112i.setScrollbarHeight((int) (i4 * f));
            this.f63112i.m74623c();
            String str2 = "77%";
            TextUtils.isEmpty("50%");
            if (TextUtils.isEmpty("77%")) {
                str2 = "50%";
            }
            if ("50%".endsWith("%")) {
                this.f63104a = (Integer.parseInt("50%".substring(0, "50%".indexOf("%"))) * i) / 100;
            } else {
                this.f63104a = Integer.parseInt("50%");
            }
            if (str2.endsWith("%")) {
                this.f63105b = (Integer.parseInt(str2.substring(0, str2.indexOf("%"))) * i2) / 100;
            } else {
                this.f63105b = Integer.parseInt(str2);
            }
            this.f63104a = ViewUtil.dip2px(this.f63106c, this.f63104a);
            this.f63105b = ViewUtil.dip2px(this.f63106c, this.f63105b);
            final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            C17177f.m74449a("ScrollClickUtil", "topInt = " + this.f63105b + ",centerXInt = " + this.f63104a + ",adWidthDp = " + i + ",adHeightDp = " + i2);
            this.f63112i.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.octopus.ad.d.k.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (C17189k.this.f63112i == null) {
                        return;
                    }
                    C17189k.this.f63112i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = C17189k.this.f63112i.getMeasuredWidth();
                    int measuredHeight = C17189k.this.f63112i.getMeasuredHeight();
                    C17189k c17189k = C17189k.this;
                    if (c17189k.f63105b == 0) {
                        c17189k.f63105b = ViewUtil.dip2px(c17189k.f63106c, i2) / 2;
                    }
                    C17189k c17189k2 = C17189k.this;
                    if (c17189k2.f63104a == 0) {
                        c17189k2.f63104a = ViewUtil.dip2px(c17189k2.f63106c, i) / 2;
                    }
                    FrameLayout.LayoutParams layoutParams2 = layoutParams;
                    C17189k c17189k3 = C17189k.this;
                    layoutParams2.topMargin = c17189k3.f63105b - (measuredHeight / 2);
                    layoutParams2.leftMargin = c17189k3.f63104a - (measuredWidth / 2);
                    c17189k3.f63112i.setLayoutParams(layoutParams);
                    C17177f.m74449a("ScrollClickUtil", "topMargin = " + layoutParams.topMargin + ",leftMargin = " + layoutParams.leftMargin + ",scrollViewWidthInt = " + measuredWidth);
                }
            });
            this.f63112i.setLayoutParams(layoutParams);
            this.f63112i.postDelayed(new Runnable() { // from class: com.octopus.ad.d.k.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C17189k.this.f63112i != null) {
                        C17189k.this.f63112i.m74620a();
                    }
                }
            }, 10L);
            return this.f63112i;
        } catch (Throwable unused) {
            return null;
        }
    }
}
