package com.anythink.core.common.p121h;

import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4670l {

    /* JADX INFO: renamed from: a */
    private static final int f13269a = 10;

    /* JADX INFO: renamed from: b */
    private int f13270b;

    /* JADX INFO: renamed from: c */
    private int f13271c;

    /* JADX INFO: renamed from: d */
    private int f13272d;

    /* JADX INFO: renamed from: e */
    private long f13273e;

    /* JADX INFO: renamed from: f */
    private int f13274f;

    /* JADX INFO: renamed from: g */
    private int f13275g;

    /* JADX INFO: renamed from: h */
    private long f13276h;

    /* JADX INFO: renamed from: com.anythink.core.common.h.l$a */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final int f13277a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f13278b = 2;

        /* JADX INFO: renamed from: c */
        public static final int f13279c = 3;
    }

    private C4670l() {
    }

    /* JADX INFO: renamed from: a */
    public static C4670l m10045a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        long jOptLong = jSONObject.optLong("req_pacing");
        if (jOptLong <= 0) {
            return null;
        }
        C4670l c4670l = new C4670l();
        int iOptInt = jSONObject.optInt("id");
        if (iOptInt == 1) {
            c4670l.f13271c = jSONObject.optInt("req_no_fill_nc");
        } else if (iOptInt == 2) {
            c4670l.f13272d = jSONObject.optInt("req_no_fill_s");
            c4670l.f13273e = jSONObject.optLong("req_no_fill_sgt");
        } else {
            if (iOptInt != 3) {
                return null;
            }
            c4670l.f13274f = jSONObject.optInt("req_no_fill_sr");
            c4670l.f13273e = jSONObject.optLong("req_no_fill_sgt");
            c4670l.f13275g = jSONObject.optInt(C4576a.a.f12002n, 10);
        }
        c4670l.f13270b = iOptInt;
        c4670l.f13276h = jOptLong;
        if (c4670l.f13271c > 0 || c4670l.f13272d > 0 || c4670l.f13273e > 0 || c4670l.f13274f > 0 || jOptLong > 0) {
            return c4670l;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m10053a() {
        return this.f13270b;
    }

    /* JADX INFO: renamed from: a */
    private void m10046a(int i) {
        this.f13270b = i;
    }

    /* JADX INFO: renamed from: b */
    public final int m10054b() {
        return this.f13271c;
    }

    /* JADX INFO: renamed from: b */
    private void m10048b(int i) {
        this.f13271c = i;
    }

    /* JADX INFO: renamed from: c */
    public final int m10055c() {
        return this.f13272d;
    }

    /* JADX INFO: renamed from: c */
    private void m10050c(int i) {
        this.f13272d = i;
    }

    /* JADX INFO: renamed from: d */
    public final long m10056d() {
        return this.f13273e;
    }

    /* JADX INFO: renamed from: a */
    private void m10047a(long j) {
        this.f13273e = j;
    }

    /* JADX INFO: renamed from: e */
    public final int m10057e() {
        return this.f13274f;
    }

    /* JADX INFO: renamed from: d */
    private void m10051d(int i) {
        this.f13274f = i;
    }

    /* JADX INFO: renamed from: f */
    public final long m10058f() {
        return this.f13276h;
    }

    /* JADX INFO: renamed from: b */
    private void m10049b(long j) {
        this.f13276h = j;
    }

    /* JADX INFO: renamed from: g */
    public final int m10059g() {
        return this.f13275g;
    }

    /* JADX INFO: renamed from: e */
    private void m10052e(int i) {
        this.f13275g = i;
    }

    public final String toString() {
        return "AdSourceFltRuleEntity{id=" + this.f13270b + ", reqNoFillNc=" + this.f13271c + ", reqNoFillS=" + this.f13272d + ", reqNoFillSgtTime=" + this.f13273e + ", reqNoFillSr=" + this.f13274f + ", reqPacingTime=" + this.f13276h + DinamicTokenizer.TokenRBR;
    }
}
