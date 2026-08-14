package com.kwad.sdk.utils;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.sdk.utils.am */
/* JADX INFO: loaded from: classes5.dex */
public final class C15558am extends C15589bo {
    private int bpA;
    private int bpB;
    private int bpC;
    private int bpD;

    /* JADX INFO: renamed from: a */
    public static C15558am m70976a(int i, int i2, int i3, int i4, int i5, int i6) {
        C15558am c15558am = new C15558am(i, i2);
        c15558am.m70981ga(0);
        c15558am.m70982gb(0);
        c15558am.m70980fY(i4);
        c15558am.m70978fZ(0);
        return c15558am;
    }

    /* JADX INFO: renamed from: c */
    public final C15558am m70979c(Context context, float f) {
        C15558am c15558am = new C15558am(C14445a.m66635a(context, this.mWidth * f), C14445a.m66635a(context, this.mHeight * f));
        c15558am.bpC = C14445a.m66635a(context, this.bpC * f);
        c15558am.bpB = C14445a.m66635a(context, this.bpB * f);
        c15558am.bpD = C14445a.m66635a(context, this.bpD * f);
        c15558am.bpA = C14445a.m66635a(context, this.bpA * f);
        return c15558am;
    }

    public C15558am(int i, int i2) {
        super(i, i2);
    }

    /* JADX INFO: renamed from: VI */
    private int m70972VI() {
        return this.bpA;
    }

    /* JADX INFO: renamed from: fY */
    public final void m70980fY(int i) {
        this.bpA = i;
    }

    /* JADX INFO: renamed from: VJ */
    private int m70973VJ() {
        return this.bpB;
    }

    /* JADX INFO: renamed from: fZ */
    private void m70978fZ(int i) {
        this.bpB = i;
    }

    /* JADX INFO: renamed from: VK */
    private int m70974VK() {
        return this.bpC;
    }

    /* JADX INFO: renamed from: ga */
    public final void m70981ga(int i) {
        this.bpC = i;
    }

    /* JADX INFO: renamed from: VL */
    private int m70975VL() {
        return this.bpD;
    }

    /* JADX INFO: renamed from: gb */
    public final void m70982gb(int i) {
        this.bpD = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m70977a(View view, C15558am c15558am) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (c15558am.getHeight() > 0) {
            layoutParams.height = c15558am.getHeight();
        }
        if (c15558am.getWidth() > 0) {
            layoutParams.width = c15558am.getWidth();
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (c15558am.m70974VK() > 0) {
                marginLayoutParams.leftMargin = c15558am.m70974VK();
            }
            if (c15558am.m70973VJ() > 0) {
                marginLayoutParams.bottomMargin = c15558am.m70973VJ();
            }
            if (c15558am.m70975VL() > 0) {
                marginLayoutParams.rightMargin = c15558am.m70975VL();
            }
            if (c15558am.m70972VI() > 0) {
                marginLayoutParams.topMargin = c15558am.m70972VI();
            }
        }
        view.setLayoutParams(layoutParams);
    }
}
