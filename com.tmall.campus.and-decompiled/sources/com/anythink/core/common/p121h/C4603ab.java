package com.anythink.core.common.p121h;

import com.anythink.core.p212d.p214b.C5255e;
import com.anythink.core.p217mg.api.MgComparedResult;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.ab */
/* JADX INFO: loaded from: classes2.dex */
public final class C4603ab {

    /* JADX INFO: renamed from: a */
    private int f12388a;

    /* JADX INFO: renamed from: b */
    private int f12389b;

    /* JADX INFO: renamed from: c */
    private int f12390c;

    /* JADX INFO: renamed from: d */
    private double f12391d;

    /* JADX INFO: renamed from: e */
    private double f12392e;

    /* JADX INFO: renamed from: f */
    private String f12393f;

    /* JADX INFO: renamed from: g */
    private int f12394g;

    /* JADX INFO: renamed from: h */
    private long f12395h;

    /* JADX INFO: renamed from: i */
    private int f12396i;

    /* JADX INFO: renamed from: j */
    private String f12397j;

    private C4603ab() {
    }

    /* JADX INFO: renamed from: a */
    public static C4603ab m8823a(C4661cf c4661cf) {
        C4603ab c4603ab = new C4603ab();
        c4603ab.f12388a = 1;
        c4603ab.f12389b = c4661cf.m9969x();
        c4603ab.f12390c = c4661cf.m9929A();
        c4603ab.f12391d = c4661cf.m9961p();
        c4603ab.f12397j = c4661cf.m9952g();
        m8824a(c4603ab, c4661cf.m9931C());
        return c4603ab;
    }

    /* JADX INFO: renamed from: a */
    public static C4603ab m8822a(C4625ax c4625ax) {
        C4603ab c4603ab = new C4603ab();
        c4603ab.f12388a = 2;
        c4603ab.f12389b = c4625ax.m9164x();
        c4603ab.f12390c = c4625ax.m9159s();
        c4603ab.f12391d = c4625ax.m9165y();
        c4603ab.f12393f = c4625ax.m9166z();
        c4603ab.f12394g = c4625ax.m9122F();
        c4603ab.f12392e = c4625ax.m9126J();
        m8824a(c4603ab, c4625ax.m9123G());
        return c4603ab;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m8825a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f12388a);
            jSONObject.put("post_t", this.f12389b);
            jSONObject.put(C5255e.a.f18114h, String.valueOf(this.f12391d));
            long j = this.f12395h;
            if (j > 0) {
                jSONObject.put("real_wait_price_t", j);
            }
            int i = this.f12396i;
            if (i > 0) {
                jSONObject.put("bp_from", i);
            }
            if (this.f12388a == 2) {
                jSONObject.put("reason", this.f12393f);
                jSONObject.put("winner_firm_id", this.f12394g);
                double d = this.f12392e;
                if (d > 0.0d) {
                    jSONObject.put("custom_f_price", String.valueOf(d));
                }
            }
            if (this.f12388a == 1) {
                jSONObject.put("h_code", this.f12397j);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static void m8824a(C4603ab c4603ab, MgComparedResult mgComparedResult) {
        c4603ab.f12395h = mgComparedResult != null ? mgComparedResult.getCpCostTime() : 0L;
        int i = 0;
        if (mgComparedResult != null && mgComparedResult.isCompared()) {
            i = mgComparedResult.isMgWin() ? 2 : 1;
        }
        c4603ab.f12396i = i;
    }
}
