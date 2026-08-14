package com.anythink.core.common.p121h;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.az */
/* JADX INFO: loaded from: classes2.dex */
public final class C4627az extends AbstractC4681w<C4630bb> {

    /* JADX INFO: renamed from: a */
    public static final int f12656a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f12657b = 2;

    /* JADX INFO: renamed from: aA */
    private String f12658aA;

    /* JADX INFO: renamed from: ak */
    private String f12659ak;

    /* JADX INFO: renamed from: al */
    private String f12660al;

    /* JADX INFO: renamed from: am */
    private String f12661am;

    /* JADX INFO: renamed from: an */
    private String f12662an;

    /* JADX INFO: renamed from: ao */
    private String f12663ao;

    /* JADX INFO: renamed from: ap */
    private String f12664ap;

    /* JADX INFO: renamed from: aq */
    private String f12665aq;

    /* JADX INFO: renamed from: ar */
    private String f12666ar;

    /* JADX INFO: renamed from: as */
    private String f12667as;

    /* JADX INFO: renamed from: at */
    private String f12668at;

    /* JADX INFO: renamed from: au */
    private long f12669au;

    /* JADX INFO: renamed from: av */
    private int f12670av;

    /* JADX INFO: renamed from: aw */
    private String f12671aw;

    /* JADX INFO: renamed from: ax */
    private String f12672ax;

    /* JADX INFO: renamed from: ay */
    private String f12673ay;

    /* JADX INFO: renamed from: az */
    private String f12674az;

    /* JADX INFO: renamed from: c */
    public int f12675c;

    /* JADX INFO: renamed from: d */
    public long f12676d;

    /* JADX INFO: renamed from: e */
    String f12677e = "";

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: a */
    public final int mo9201a() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0146 A[RETURN] */
    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ List mo9211b(AbstractC4683y abstractC4683y) {
        boolean z;
        C4630bb c4630bb = (C4630bb) abstractC4683y;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "0") && !TextUtils.isEmpty(this.f13634v)) {
            arrayList.add(this.f13634v);
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "2")) {
            String strM10777m = c4630bb.m10777m();
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            }
            String strMo9214d = mo9214d(c4630bb);
            if (!TextUtils.isEmpty(strMo9214d)) {
                arrayList.add(strMo9214d);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strM10777m);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "1")) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
                z = true;
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            } else {
                stringBuffer.append("video_u,");
                z = false;
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c4630bb.m10781n());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (this.f13573A == 1) {
                if (!TextUtils.isEmpty(this.f13634v)) {
                    arrayList.add(this.f13634v);
                } else {
                    stringBuffer.append("video_u,");
                    z = false;
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "4")) {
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
        this.f12677e = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List mo9213c(AbstractC4683y abstractC4683y) {
        C4630bb c4630bb = (C4630bb) abstractC4683y;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "2")) {
            String strMo9214d = mo9214d(c4630bb);
            if (!TextUtils.isEmpty(strMo9214d) && TextUtils.equals(strMo9214d, this.f13631s) && !TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    private String m9168P() {
        return this.f12658aA;
    }

    /* JADX INFO: renamed from: a */
    public final void m9204a(String str) {
        this.f12658aA = str;
    }

    /* JADX INFO: renamed from: Q */
    private String m9169Q() {
        return this.f12671aw;
    }

    /* JADX INFO: renamed from: b */
    public final void m9212b(String str) {
        this.f12671aw = str;
    }

    /* JADX INFO: renamed from: R */
    private String m9170R() {
        return this.f12672ax;
    }

    /* JADX INFO: renamed from: S */
    public final void m9193S(String str) {
        this.f12672ax = str;
    }

    /* JADX INFO: renamed from: S */
    private String m9171S() {
        return this.f12673ay;
    }

    /* JADX INFO: renamed from: T */
    public final void m9194T(String str) {
        this.f12673ay = str;
    }

    /* JADX INFO: renamed from: T */
    private String m9172T() {
        return this.f12674az;
    }

    /* JADX INFO: renamed from: U */
    public final void m9195U(String str) {
        this.f12674az = str;
    }

    /* JADX INFO: renamed from: U */
    private int m9173U() {
        return this.f12670av;
    }

    /* JADX INFO: renamed from: a */
    public final void m9202a(int i) {
        this.f12670av = i;
    }

    /* JADX INFO: renamed from: V */
    private String m9174V() {
        return this.f12659ak;
    }

    /* JADX INFO: renamed from: V */
    public final void m9196V(String str) {
        this.f12659ak = str;
    }

    /* JADX INFO: renamed from: W */
    private String m9175W() {
        return this.f12660al;
    }

    /* JADX INFO: renamed from: W */
    public final void m9197W(String str) {
        this.f12660al = str;
    }

    /* JADX INFO: renamed from: X */
    private String m9176X() {
        return this.f12661am;
    }

    /* JADX INFO: renamed from: X */
    public final void m9198X(String str) {
        this.f12661am = str;
    }

    /* JADX INFO: renamed from: Y */
    private String m9177Y() {
        return this.f12662an;
    }

    /* JADX INFO: renamed from: Y */
    public final void m9199Y(String str) {
        this.f12662an = str;
    }

    /* JADX INFO: renamed from: Z */
    private String m9178Z() {
        return this.f12663ao;
    }

    /* JADX INFO: renamed from: Z */
    public final void m9200Z(String str) {
        this.f12663ao = str;
    }

    /* JADX INFO: renamed from: aa */
    private String m9179aa() {
        return this.f12664ap;
    }

    /* JADX INFO: renamed from: aa */
    public final void m9206aa(String str) {
        this.f12664ap = str;
    }

    /* JADX INFO: renamed from: ab */
    private String m9180ab() {
        return this.f12665aq;
    }

    /* JADX INFO: renamed from: ab */
    public final void m9207ab(String str) {
        this.f12665aq = str;
    }

    /* JADX INFO: renamed from: ac */
    private String m9181ac() {
        return this.f12666ar;
    }

    /* JADX INFO: renamed from: ac */
    public final void m9208ac(String str) {
        this.f12666ar = str;
    }

    /* JADX INFO: renamed from: ad */
    private String m9182ad() {
        return this.f12667as;
    }

    /* JADX INFO: renamed from: ad */
    public final void m9209ad(String str) {
        this.f12667as = str;
    }

    /* JADX INFO: renamed from: ae */
    private String m9183ae() {
        return this.f12668at;
    }

    /* JADX INFO: renamed from: ae */
    public final void m9210ae(String str) {
        this.f12668at = str;
    }

    /* JADX INFO: renamed from: af */
    private int m9184af() {
        return this.f12675c;
    }

    /* JADX INFO: renamed from: b */
    private void m9189b(int i) {
        this.f12675c = i;
    }

    /* JADX INFO: renamed from: ag */
    private long m9186ag() {
        return this.f12676d;
    }

    /* JADX INFO: renamed from: b */
    private void m9190b(long j) {
        this.f12676d = j;
    }

    /* JADX INFO: renamed from: ah */
    private long m9187ah() {
        return this.f12669au;
    }

    /* JADX INFO: renamed from: a */
    public final void m9203a(long j) {
        this.f12669au = j;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9205a(C4630bb c4630bb) {
        return c4630bb == null || System.currentTimeMillis() - this.f12669au > c4630bb.m10805t();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0144 A[RETURN] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<String> m9188b(C4630bb c4630bb) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "0") && !TextUtils.isEmpty(this.f13634v)) {
            arrayList.add(this.f13634v);
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "2")) {
            String strM10777m = c4630bb.m10777m();
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            }
            String strMo9214d = mo9214d(c4630bb);
            if (!TextUtils.isEmpty(strMo9214d)) {
                arrayList.add(strMo9214d);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strM10777m);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "1")) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
                z = true;
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13634v)) {
                arrayList.add(this.f13634v);
            } else {
                stringBuffer.append("video_u,");
                z = false;
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c4630bb.m10781n());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (!TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.f13631s)) {
                arrayList.add(this.f13631s);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (this.f13573A == 1) {
                if (!TextUtils.isEmpty(this.f13634v)) {
                    arrayList.add(this.f13634v);
                } else {
                    stringBuffer.append("video_u,");
                    z = false;
                }
            }
        }
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "4")) {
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
        this.f12677e = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private List<String> m9191c(C4630bb c4630bb) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "2")) {
            String strMo9214d = mo9214d(c4630bb);
            if (!TextUtils.isEmpty(strMo9214d) && TextUtils.equals(strMo9214d, this.f13631s) && !TextUtils.isEmpty(this.f13629q)) {
                arrayList.add(this.f13629q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo9214d(C4630bb c4630bb) {
        byte b;
        if (TextUtils.equals(String.valueOf(c4630bb.m10781n()), "2")) {
            String strM10777m = c4630bb.m10777m();
            switch (strM10777m.hashCode()) {
                case -559799608:
                    b = !strM10777m.equals(AbstractC4683y.f13664c) ? (byte) -1 : (byte) 1;
                    break;
                case 1507809730:
                    if (strM10777m.equals(AbstractC4683y.f13662a)) {
                        b = 3;
                        break;
                    }
                    break;
                case 1507809854:
                    if (strM10777m.equals(AbstractC4683y.f13663b)) {
                        b = 0;
                        break;
                    }
                    break;
                case 1622564786:
                    if (strM10777m.equals(AbstractC4683y.f13665d)) {
                        b = 2;
                        break;
                    }
                    break;
            }
            if (b != 0) {
                if (b != 1) {
                    if (b == 2) {
                        if (!TextUtils.isEmpty(this.f12674az)) {
                            return this.f12674az;
                        }
                    } else if (!TextUtils.isEmpty(this.f12671aw)) {
                        return this.f12671aw;
                    }
                } else if (!TextUtils.isEmpty(this.f12673ay)) {
                    return this.f12673ay;
                }
            } else if (!TextUtils.isEmpty(this.f12672ax)) {
                return this.f12672ax;
            }
            return this.f13631s;
        }
        return "";
    }

    @Override // com.anythink.core.common.p121h.AbstractC4681w
    /* JADX INFO: renamed from: h */
    public final String mo9215h() {
        return this.f12677e;
    }

    /* JADX INFO: renamed from: af */
    private String m9185af(String str) {
        try {
            JSONObject jSONObject = new JSONObject(this.f12658aA);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll("\\{" + next + "\\}", jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return str;
    }
}
