package com.anythink.core.common.p121h;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.bk */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4639bk extends AbstractC4681w<C4640bl> {

    /* JADX INFO: renamed from: ao */
    public static final int f12720ao = 1;

    /* JADX INFO: renamed from: ap */
    public static final int f12721ap = 2;

    /* JADX INFO: renamed from: aq */
    public static final int f12722aq = 3;

    /* JADX INFO: renamed from: ar */
    public static final int f12723ar = 4;

    /* JADX INFO: renamed from: as */
    public static final int f12724as = 5;

    /* JADX INFO: renamed from: at */
    public static final int f12725at = 6;

    /* JADX INFO: renamed from: aA */
    long f12727aA;

    /* JADX INFO: renamed from: aB */
    long f12728aB;

    /* JADX INFO: renamed from: aD */
    private String f12730aD;

    /* JADX INFO: renamed from: aE */
    private String f12731aE;

    /* JADX INFO: renamed from: aF */
    private String f12732aF;

    /* JADX INFO: renamed from: aG */
    private String f12733aG;

    /* JADX INFO: renamed from: aH */
    private String f12734aH;

    /* JADX INFO: renamed from: aI */
    private int f12735aI;

    /* JADX INFO: renamed from: aJ */
    private int f12736aJ;

    /* JADX INFO: renamed from: ak */
    long f12737ak;

    /* JADX INFO: renamed from: al */
    String f12738al;

    /* JADX INFO: renamed from: am */
    String f12739am;

    /* JADX INFO: renamed from: an */
    int f12740an;

    /* JADX INFO: renamed from: au */
    String f12741au;

    /* JADX INFO: renamed from: av */
    String f12742av;

    /* JADX INFO: renamed from: aw */
    C4641bm f12743aw;

    /* JADX INFO: renamed from: ax */
    int f12744ax;

    /* JADX INFO: renamed from: ay */
    String f12745ay;

    /* JADX INFO: renamed from: az */
    long f12746az;

    /* JADX INFO: renamed from: b */
    private int f12747b;

    /* JADX INFO: renamed from: c */
    private int f12748c;

    /* JADX INFO: renamed from: d */
    private int f12749d;

    /* JADX INFO: renamed from: e */
    private int f12750e;

    /* JADX INFO: renamed from: a */
    private final String f12726a = getClass().getSimpleName();

    /* JADX INFO: renamed from: aC */
    String f12729aC = "";

    /* JADX WARN: Removed duplicated region for block: B:101:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0146  */
    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ List mo9211b(AbstractC4683y abstractC4683y) {
        boolean z;
        C4640bl c4640bl = (C4640bl) abstractC4683y;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "0") && !TextUtils.isEmpty(this.f13634v)) {
            arrayList.add(this.f13634v);
        }
        if (!TextUtils.equals(String.valueOf(c4640bl.m10781n()), "1")) {
            z = true;
        } else if (!m10486e()) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
                z = true;
                if (!TextUtils.isEmpty(this.f13634v)) {
                }
            } else {
                stringBuffer.append("full_u,");
                z = false;
                if (!TextUtils.isEmpty(this.f13634v)) {
                }
            }
        } else {
            z = true;
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            } else {
                if (c4640bl.m10822z() == 1 || c4640bl.m10632A() > 0) {
                    if (c4640bl.m10632A() != 1) {
                        if (!TextUtils.isEmpty(this.f13631s)) {
                            if (!arrayList.contains(this.f13631s)) {
                                arrayList.add(this.f13631s);
                            }
                        } else {
                            stringBuffer.append("full_u,");
                        }
                    }
                } else {
                    stringBuffer.append("video_u,");
                }
                z = false;
            }
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "3")) {
            if (!m10486e()) {
                if (!TextUtils.isEmpty(this.f13629q)) {
                    arrayList.add(this.f13629q);
                }
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            }
            if (m10532w() && (this.f13573A == 1 || c4640bl.m10641E())) {
                arrayList.add(this.f13634v);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c4640bl.m10781n());
        if (TextUtils.equals(sb.toString(), "2")) {
            int i = this.f12740an;
            if (i != 1) {
                if (i == 2) {
                    if (TextUtils.isEmpty(this.f12741au)) {
                        stringBuffer.append("img_list,");
                        z = false;
                    }
                } else if (i != 3) {
                    if (i == 4) {
                    }
                } else if (TextUtils.isEmpty(this.f13634v)) {
                    if (!TextUtils.isEmpty(this.f13631s)) {
                        arrayList.add(this.f13631s);
                    } else {
                        stringBuffer.append("full_u,");
                        z = false;
                    }
                } else {
                    arrayList.add(this.f13634v);
                    if (!TextUtils.isEmpty(this.f13631s)) {
                        arrayList.add(this.f13631s);
                    }
                }
            } else if (TextUtils.isEmpty(this.f13634v)) {
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            } else {
                arrayList.add(this.f13634v);
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "4")) {
            if (TextUtils.isEmpty(this.f13634v)) {
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                }
            } else {
                arrayList.add(this.f13634v);
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                }
            }
            if (z) {
            }
        } else if (z) {
            return arrayList;
        }
        this.f12729aC = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List mo9213c(AbstractC4683y abstractC4683y) {
        C4640bl c4640bl = (C4640bl) abstractC4683y;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(c4640bl.m10781n());
        if (TextUtils.equals(sb.toString(), "2") && this.f12740an == 3 && !TextUtils.isEmpty(this.f13629q)) {
            arrayList.add(this.f13629q);
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "4") && 1 != this.f12740an && !TextUtils.isEmpty(this.f13629q)) {
            arrayList.add(this.f13629q);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private void m9268b(long j) {
        this.f12746az = j;
        this.f12728aB = this.f12727aA + j;
    }

    /* JADX INFO: renamed from: c */
    private void m9269c(long j) {
        this.f12727aA = j;
    }

    /* JADX INFO: renamed from: W */
    private boolean m9248W() {
        return System.currentTimeMillis() >= this.f12728aB;
    }

    /* JADX INFO: renamed from: d */
    private void m9270d(long j) {
        this.f12728aB = j;
    }

    /* JADX INFO: renamed from: P */
    public final long m9271P() {
        return this.f12728aB;
    }

    /* JADX INFO: renamed from: X */
    private long m9249X() {
        return this.f12746az;
    }

    /* JADX INFO: renamed from: Y */
    private String m9250Y() {
        return this.f12730aD;
    }

    /* JADX INFO: renamed from: S */
    public final void m9275S(String str) {
        this.f12730aD = str;
    }

    /* JADX INFO: renamed from: Z */
    private String m9251Z() {
        return this.f12731aE;
    }

    /* JADX INFO: renamed from: T */
    public final void m9277T(String str) {
        this.f12731aE = str;
    }

    /* JADX INFO: renamed from: aa */
    private String m9255aa() {
        return this.f12732aF;
    }

    /* JADX INFO: renamed from: U */
    public final void m9279U(String str) {
        this.f12732aF = str;
    }

    /* JADX INFO: renamed from: Q */
    public final String m9272Q() {
        return this.f12733aG;
    }

    /* JADX INFO: renamed from: V */
    public final void m9281V(String str) {
        this.f12733aG = str;
    }

    /* JADX INFO: renamed from: R */
    public final String m9273R() {
        return this.f12734aH;
    }

    /* JADX INFO: renamed from: W */
    public final void m9282W(String str) {
        this.f12734aH = str;
    }

    /* JADX INFO: renamed from: S */
    public final int m9274S() {
        return this.f12735aI;
    }

    /* JADX INFO: renamed from: q */
    public final void m9290q(int i) {
        this.f12735aI = i;
    }

    /* JADX INFO: renamed from: T */
    public final int m9276T() {
        return this.f12736aJ;
    }

    /* JADX INFO: renamed from: r */
    public final void m9291r(int i) {
        this.f12736aJ = i;
    }

    /* JADX INFO: renamed from: ab */
    private int m9256ab() {
        return this.f12744ax;
    }

    /* JADX INFO: renamed from: a */
    private void m9253a(int i) {
        this.f12744ax = i;
    }

    /* JADX INFO: renamed from: ac */
    private C4641bm m9257ac() {
        return this.f12743aw;
    }

    /* JADX INFO: renamed from: a */
    public final void m9287a(C4641bm c4641bm) {
        this.f12743aw = c4641bm;
    }

    /* JADX INFO: renamed from: ad */
    private long m9258ad() {
        return this.f12737ak;
    }

    /* JADX INFO: renamed from: a */
    public final void m9286a(long j) {
        this.f12737ak = j;
    }

    /* JADX INFO: renamed from: ae */
    private String m9259ae() {
        return this.f12738al;
    }

    /* JADX INFO: renamed from: X */
    public final void m9283X(String str) {
        this.f12738al = str;
    }

    /* JADX INFO: renamed from: af */
    private String m9260af() {
        return this.f12739am;
    }

    /* JADX INFO: renamed from: Y */
    public final void m9284Y(String str) {
        this.f12739am = str;
    }

    /* JADX INFO: renamed from: U */
    public final int m9278U() {
        return this.f12740an;
    }

    /* JADX INFO: renamed from: s */
    public final void m9292s(int i) {
        this.f12740an = i;
    }

    /* JADX INFO: renamed from: V */
    public final String m9280V() {
        return this.f12741au;
    }

    /* JADX INFO: renamed from: Z */
    public final void m9285Z(String str) {
        this.f12741au = str;
    }

    /* JADX INFO: renamed from: ag */
    private String m9261ag() {
        return this.f12742av;
    }

    /* JADX INFO: renamed from: aa */
    public final void m9288aa(String str) {
        this.f12742av = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0144  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> m9252a(C4640bl c4640bl) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "0") && !TextUtils.isEmpty(this.f13634v)) {
            arrayList.add(this.f13634v);
        }
        if (!TextUtils.equals(String.valueOf(c4640bl.m10781n()), "1")) {
            z = true;
        } else if (!m10486e()) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
                z = true;
                if (!TextUtils.isEmpty(this.f13634v)) {
                }
            } else {
                stringBuffer.append("full_u,");
                z = false;
                if (!TextUtils.isEmpty(this.f13634v)) {
                }
            }
        } else {
            z = true;
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            } else {
                if (c4640bl.m10822z() == 1 || c4640bl.m10632A() > 0) {
                    if (c4640bl.m10632A() != 1) {
                        if (!TextUtils.isEmpty(this.f13631s)) {
                            if (!arrayList.contains(this.f13631s)) {
                                arrayList.add(this.f13631s);
                            }
                        } else {
                            stringBuffer.append("full_u,");
                        }
                    }
                } else {
                    stringBuffer.append("video_u,");
                }
                z = false;
            }
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "3")) {
            if (!m10486e()) {
                if (!TextUtils.isEmpty(this.f13629q)) {
                    arrayList.add(this.f13629q);
                }
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            }
            if (m10532w() && (this.f13573A == 1 || c4640bl.m10641E())) {
                arrayList.add(this.f13634v);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c4640bl.m10781n());
        if (TextUtils.equals(sb.toString(), "2")) {
            int i = this.f12740an;
            if (i != 1) {
                if (i == 2) {
                    if (TextUtils.isEmpty(this.f12741au)) {
                        stringBuffer.append("img_list,");
                        z = false;
                    }
                } else if (i != 3) {
                    if (i == 4) {
                    }
                } else if (TextUtils.isEmpty(this.f13634v)) {
                    if (!TextUtils.isEmpty(this.f13631s)) {
                        arrayList.add(this.f13631s);
                    } else {
                        stringBuffer.append("full_u,");
                        z = false;
                    }
                } else {
                    arrayList.add(this.f13634v);
                    if (!TextUtils.isEmpty(this.f13631s)) {
                        arrayList.add(this.f13631s);
                    }
                }
            } else if (TextUtils.isEmpty(this.f13634v)) {
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            } else {
                arrayList.add(this.f13634v);
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "4")) {
            if (TextUtils.isEmpty(this.f13634v)) {
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                } else {
                    stringBuffer.append("full_u,");
                }
            } else {
                arrayList.add(this.f13634v);
                if (!TextUtils.isEmpty(this.f13631s)) {
                    arrayList.add(this.f13631s);
                }
            }
            if (z) {
            }
        } else if (z) {
            return arrayList;
        }
        this.f12729aC = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    /* JADX INFO: renamed from: b */
    private List<String> m9267b(C4640bl c4640bl) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(c4640bl.m10781n());
        if (TextUtils.equals(sb.toString(), "2") && this.f12740an == 3 && !TextUtils.isEmpty(this.f13629q)) {
            arrayList.add(this.f13629q);
        }
        if (TextUtils.equals(String.valueOf(c4640bl.m10781n()), "4") && 1 != this.f12740an && !TextUtils.isEmpty(this.f13629q)) {
            arrayList.add(this.f13629q);
        }
        return arrayList;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: h */
    public final String mo9215h() {
        return this.f12729aC;
    }

    /* JADX INFO: renamed from: ah */
    private String m9262ah() {
        return this.f12745ay;
    }

    /* JADX INFO: renamed from: ab */
    public final void m9289ab(String str) {
        this.f12745ay = str;
    }

    /* JADX INFO: renamed from: ai */
    private int m9263ai() {
        return this.f12747b;
    }

    /* JADX INFO: renamed from: t */
    public final void m9293t(int i) {
        this.f12747b = i;
    }

    /* JADX INFO: renamed from: aj */
    private int m9264aj() {
        return this.f12748c;
    }

    /* JADX INFO: renamed from: u */
    public final void m9294u(int i) {
        this.f12748c = i;
    }

    /* JADX INFO: renamed from: ak */
    private int m9265ak() {
        return this.f12749d;
    }

    /* JADX INFO: renamed from: v */
    public final void m9295v(int i) {
        this.f12749d = i;
    }

    /* JADX INFO: renamed from: al */
    private int m9266al() {
        return this.f12750e;
    }

    /* JADX INFO: renamed from: w */
    public final void m9296w(int i) {
        this.f12750e = i;
    }

    /* JADX INFO: renamed from: a */
    private boolean m9254a(boolean z, boolean z2) {
        return z ? z2 ? this.f12747b == 1 : this.f12748c == 1 : z2 ? this.f12749d == 1 : this.f12750e == 1;
    }
}
