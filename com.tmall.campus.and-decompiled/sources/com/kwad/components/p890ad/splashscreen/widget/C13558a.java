package com.kwad.components.p890ad.splashscreen.widget;

import android.content.Context;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15558am;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13558a {

    /* JADX INFO: renamed from: Kg */
    private float f58374Kg;

    /* JADX INFO: renamed from: Lt */
    private int f58375Lt;

    /* JADX INFO: renamed from: Lu */
    private int f58376Lu;

    /* JADX INFO: renamed from: Lv */
    private int f58377Lv;

    /* JADX INFO: renamed from: Lw */
    private int f58378Lw;

    /* JADX INFO: renamed from: Lx */
    private int f58379Lx;

    /* JADX INFO: renamed from: Ly */
    private int f58380Ly;
    private Context mContext;

    /* JADX INFO: renamed from: ai */
    public static C13558a m62913ai(Context context) {
        return new C13558a(context);
    }

    /* JADX INFO: renamed from: aj */
    public static C13558a m62914aj(Context context) {
        return new C13558a(context, 17, 10, 12, 8, 4, 3);
    }

    private C13558a(Context context) {
        this.f58375Lt = 24;
        this.f58376Lu = 12;
        this.f58377Lv = 16;
        this.f58378Lw = 12;
        this.f58379Lx = 6;
        this.f58380Ly = 4;
        this.f58374Kg = 1.0f;
        this.mContext = context;
    }

    private C13558a(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        this.f58374Kg = 1.0f;
        this.mContext = context;
        this.f58375Lt = 17;
        this.f58376Lu = 10;
        this.f58377Lv = 12;
        this.f58378Lw = 8;
        this.f58379Lx = 4;
        this.f58380Ly = 3;
    }

    /* JADX INFO: renamed from: d */
    public final void m62915d(float f) {
        this.f58374Kg = f;
    }

    /* JADX INFO: renamed from: nU */
    public final int m62916nU() {
        return (int) (((this.f58375Lt - this.f58377Lv) / 2) * this.f58374Kg);
    }

    /* JADX INFO: renamed from: nV */
    public final int m62917nV() {
        return (int) (this.f58378Lw * this.f58374Kg);
    }

    /* JADX INFO: renamed from: nx */
    public final C15558am m62922nx() {
        return new C15558am(0, (int) (C14445a.m66635a(this.mContext, this.f58375Lt) * this.f58374Kg));
    }

    /* JADX INFO: renamed from: nW */
    public final C15558am m62918nW() {
        int iM66635a = (int) (C14445a.m66635a(this.mContext, this.f58379Lx) * this.f58374Kg);
        int iM66635a2 = (int) (C14445a.m66635a(this.mContext, this.f58380Ly) * this.f58374Kg);
        C15558am c15558am = new C15558am(0, 0);
        c15558am.m70981ga(iM66635a);
        c15558am.m70982gb(iM66635a2);
        return c15558am;
    }

    /* JADX INFO: renamed from: nX */
    public final int m62919nX() {
        return (int) (C14445a.m66640b(this.mContext, this.f58376Lu) * this.f58374Kg);
    }

    /* JADX INFO: renamed from: nY */
    public final float m62920nY() {
        return (C14445a.m66635a(this.mContext, this.f58375Lt) * this.f58374Kg) / 2.0f;
    }

    /* JADX INFO: renamed from: nZ */
    public final C15558am m62921nZ() {
        int iM66635a = (int) (C14445a.m66635a(this.mContext, this.f58377Lv) * this.f58374Kg);
        return new C15558am(iM66635a, iM66635a);
    }
}
