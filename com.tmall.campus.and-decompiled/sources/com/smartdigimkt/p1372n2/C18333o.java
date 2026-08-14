package com.smartdigimkt.p1372n2;

import android.view.View;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1444z0.C19291a;
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.n2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18333o {

    /* JADX INFO: renamed from: a */
    public int f67941a;

    /* JADX INFO: renamed from: b */
    public int f67942b;

    /* JADX INFO: renamed from: c */
    public int f67943c;

    /* JADX INFO: renamed from: d */
    public int f67944d;

    /* JADX INFO: renamed from: e */
    public int f67945e;

    /* JADX INFO: renamed from: f */
    public int f67946f;

    /* JADX INFO: renamed from: g */
    public int f67947g;

    /* JADX INFO: renamed from: h */
    public int f67948h;

    /* JADX INFO: renamed from: i */
    public long f67949i;

    /* JADX INFO: renamed from: j */
    public long f67950j;

    /* JADX INFO: renamed from: k */
    public int f67951k;

    /* JADX INFO: renamed from: l */
    public int f67952l;

    /* JADX INFO: renamed from: m */
    public int f67953m;

    /* JADX INFO: renamed from: n */
    public long f67954n = -1;

    /* JADX INFO: renamed from: o */
    public long f67955o = -1;

    /* JADX INFO: renamed from: p */
    public int f67956p;

    /* JADX INFO: renamed from: q */
    public int f67957q;

    /* JADX INFO: renamed from: r */
    public int f67958r;

    /* JADX INFO: renamed from: s */
    public int f67959s;

    /* JADX INFO: renamed from: b */
    public static int m77346b(int i, int i2) {
        if (i == 4) {
            return 2;
        }
        if (i == 18) {
            return 1;
        }
        if (i == 19) {
            return 5;
        }
        switch (i) {
            case 11:
                if (i2 == 15 || i2 == 16 || i2 == 21 || i2 == 48 || i2 == 45 || i2 == 46) {
                    return 1;
                }
                break;
            case 12:
            case 13:
                return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m77349a(int i, int i2, int i3, int i4) {
        this.f67941a = i;
        this.f67942b = i2;
        this.f67945e = i3;
        this.f67946f = i4;
        this.f67949i = System.currentTimeMillis();
        if (this.f67943c == 0 && this.f67944d == 0 && this.f67947g == 0 && this.f67948h == 0 && this.f67950j == 0) {
            this.f67943c = i;
            this.f67944d = i2;
            this.f67947g = i3;
            this.f67948h = i4;
            this.f67950j = System.currentTimeMillis() + ((long) (new Random().nextInt(10) + 5));
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17628a m77347a(int i, int i2) {
        float[] fArr;
        C17628a c17628a = new C17628a();
        c17628a.f65360a = this.f67941a;
        c17628a.f65361b = this.f67942b;
        int i3 = this.f67943c;
        c17628a.f65362c = i3;
        int i4 = this.f67944d;
        c17628a.f65363d = i4;
        c17628a.f65364e = this.f67945e;
        c17628a.f65365f = this.f67946f;
        int i5 = this.f67947g;
        c17628a.f65366g = i5;
        int i6 = this.f67948h;
        c17628a.f65367h = i6;
        c17628a.f65370k = this.f67949i;
        c17628a.f65371l = this.f67950j;
        c17628a.f65378s = i;
        c17628a.f65379t = i2;
        if (i == 0) {
            c17628a.f65360a = i3;
            c17628a.f65361b = i4;
            c17628a.f65364e = i5;
            c17628a.f65365f = i6;
        }
        if (i == 2) {
            C19291a c19291aM78395a = C19291a.m78395a();
            synchronized (c19291aM78395a) {
                fArr = c19291aM78395a.f71112c;
            }
            c17628a.f65372m = fArr;
        }
        if (i == 5) {
            long j = this.f67954n;
            if (j >= 0) {
                c17628a.f65373n = this.f67951k;
                c17628a.f65374o = this.f67952l;
                c17628a.f65375p = this.f67953m;
                c17628a.f65376q = j;
                c17628a.f65377r = this.f67955o;
            }
        }
        return c17628a;
    }

    /* JADX INFO: renamed from: a */
    public final C17628a m77348a(int i, int i2, View view) {
        int iM77346b = m77346b(i, i2);
        if (i == 5 || i == 6 || i == 7) {
            m77350a(view);
            iM77346b = 0;
        }
        return m77347a(iM77346b, i2);
    }

    /* JADX INFO: renamed from: a */
    public final void m77350a(View view) {
        int iNextInt;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int iNextInt2 = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0) {
            width = AbstractC19244h.m78280j(C19229g.m78213f().m78225d());
            i = 0;
        }
        if (height == 0) {
            height = AbstractC19244h.m78278i(C19229g.m78213f().m78225d());
            i2 = 0;
        }
        Random random = new Random();
        if (width > 0) {
            double d = width;
            int i3 = (int) (d * 0.1d);
            iNextInt = random.nextInt((((int) (d * 0.9d)) - i3) + 1) + i3;
        } else {
            iNextInt = 0;
        }
        Random random2 = new Random();
        if (height > 0) {
            double d2 = height;
            int i4 = (int) (0.1d * d2);
            iNextInt2 = random2.nextInt((((int) (d2 * 0.9d)) - i4) + 1) + i4;
        }
        int i5 = i + iNextInt;
        int i6 = i2 + iNextInt2;
        int iRandom = ((int) (Math.random() * 15.0d)) + i5;
        int iRandom2 = ((int) (Math.random() * 15.0d)) + i6;
        m77349a(i5, i6, iNextInt, iNextInt2);
        this.f67943c = iRandom;
        this.f67944d = iRandom2;
        this.f67947g = iRandom - i;
        this.f67948h = iRandom2 - i2;
        this.f67950j = System.currentTimeMillis();
    }
}
