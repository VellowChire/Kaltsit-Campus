package com.smartdigimkt.p1343i3;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.i3.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18074c implements Serializable {

    /* JADX INFO: renamed from: A */
    public String f66739A;

    /* JADX INFO: renamed from: B */
    public String f66740B;

    /* JADX INFO: renamed from: C */
    public String f66741C;

    /* JADX INFO: renamed from: D */
    public String f66742D;

    /* JADX INFO: renamed from: E */
    public int f66743E;

    /* JADX INFO: renamed from: F */
    public int f66744F;

    /* JADX INFO: renamed from: G */
    public boolean f66745G;

    /* JADX INFO: renamed from: I */
    public int f66747I;

    /* JADX INFO: renamed from: J */
    public int f66748J;

    /* JADX INFO: renamed from: K */
    public int f66749K;

    /* JADX INFO: renamed from: L */
    public int f66750L;

    /* JADX INFO: renamed from: M */
    public long f66751M;

    /* JADX INFO: renamed from: N */
    public int f66752N;

    /* JADX INFO: renamed from: O */
    public String f66753O;

    /* JADX INFO: renamed from: P */
    public String f66754P;

    /* JADX INFO: renamed from: Q */
    public String f66755Q;

    /* JADX INFO: renamed from: S */
    public String f66757S;

    /* JADX INFO: renamed from: W */
    public String f66761W;

    /* JADX INFO: renamed from: X */
    public String f66762X;

    /* JADX INFO: renamed from: Y */
    public String f66763Y;

    /* JADX INFO: renamed from: Z */
    public String f66764Z;

    /* JADX INFO: renamed from: a */
    public String f66765a;

    /* JADX INFO: renamed from: a0 */
    public String f66766a0;

    /* JADX INFO: renamed from: b */
    public String f66767b;

    /* JADX INFO: renamed from: b0 */
    public String f66768b0;

    /* JADX INFO: renamed from: c */
    public String f66769c;

    /* JADX INFO: renamed from: c0 */
    public String f66770c0;

    /* JADX INFO: renamed from: d */
    public String f66771d;

    /* JADX INFO: renamed from: d0 */
    public String f66772d0;

    /* JADX INFO: renamed from: e */
    public String f66773e;

    /* JADX INFO: renamed from: f */
    public String f66774f;

    /* JADX INFO: renamed from: g */
    public String f66775g;

    /* JADX INFO: renamed from: h */
    public String f66776h;

    /* JADX INFO: renamed from: i */
    public String f66777i;

    /* JADX INFO: renamed from: j */
    public String f66778j;

    /* JADX INFO: renamed from: k */
    public String f66779k;

    /* JADX INFO: renamed from: l */
    public String f66780l;

    /* JADX INFO: renamed from: m */
    public String f66781m;

    /* JADX INFO: renamed from: n */
    public int f66782n;

    /* JADX INFO: renamed from: o */
    public int f66783o;

    /* JADX INFO: renamed from: p */
    public int f66784p;

    /* JADX INFO: renamed from: q */
    public String f66785q;

    /* JADX INFO: renamed from: r */
    public String f66786r;

    /* JADX INFO: renamed from: s */
    public String f66787s;

    /* JADX INFO: renamed from: t */
    public String f66788t;

    /* JADX INFO: renamed from: u */
    public String f66789u;

    /* JADX INFO: renamed from: v */
    public String f66790v;

    /* JADX INFO: renamed from: w */
    public AbstractC18075d f66791w;

    /* JADX INFO: renamed from: x */
    public String f66792x;

    /* JADX INFO: renamed from: y */
    public String f66793y;

    /* JADX INFO: renamed from: z */
    public int f66794z;

    /* JADX INFO: renamed from: H */
    public int f66746H = -1;

    /* JADX INFO: renamed from: R */
    public boolean f66756R = false;

    /* JADX INFO: renamed from: T */
    public String f66758T = "";

    /* JADX INFO: renamed from: U */
    public String f66759U = "";

    /* JADX INFO: renamed from: V */
    public String f66760V = "";

    /* JADX INFO: renamed from: a */
    public abstract String mo76846a();

    /* JADX INFO: renamed from: a */
    public String mo77072a(AbstractC18075d abstractC18075d) {
        return this.f66774f;
    }

    /* JADX INFO: renamed from: a */
    public abstract ArrayList mo77073a(AbstractC18075d abstractC18075d, boolean z);

    /* JADX INFO: renamed from: b */
    public abstract ArrayList mo77077b(AbstractC18075d abstractC18075d);

    /* JADX INFO: renamed from: b */
    public final synchronized void m77078b(int i) {
        this.f66747I = i;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m77079c() {
        return this.f66747I;
    }

    /* JADX INFO: renamed from: d */
    public final int m77080d() {
        AbstractC18075d abstractC18075d = this.f66791w;
        if (abstractC18075d == null || abstractC18075d.f66942x1 != 1 || TextUtils.isEmpty(abstractC18075d.f66936v1) || (this.f66791w.f66871a == 1 && TextUtils.isEmpty(this.f66777i))) {
            return m77085j() ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo76847e();

    /* JADX INFO: renamed from: f */
    public final boolean m77081f() {
        return (TextUtils.isEmpty(this.f66787s) || TextUtils.isEmpty(this.f66786r) || TextUtils.isEmpty(this.f66788t) || TextUtils.isEmpty(this.f66789u)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m77082g() {
        return !TextUtils.isEmpty(this.f66777i);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m77083h() {
        return this.f66783o == 4;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m77084i() {
        AbstractC18075d abstractC18075d = this.f66791w;
        return abstractC18075d != null && abstractC18075d.f66830L1 == 1;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m77085j() {
        int i = this.f66794z;
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            String strValueOf = String.valueOf(this.f66791w.f66871a);
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    return TextUtils.isEmpty(this.f66777i) && !TextUtils.isEmpty(this.f66739A);
                case "1":
                case "3":
                    return !TextUtils.isEmpty(this.f66739A);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77075a(String str) {
        return TextUtils.equals(this.f66777i, str) && !TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m77076b() {
        return this.f66748J;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77074a(int i) {
        this.f66748J = i;
    }
}
