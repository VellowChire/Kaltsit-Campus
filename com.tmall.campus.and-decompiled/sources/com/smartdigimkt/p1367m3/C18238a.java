package com.smartdigimkt.p1367m3;

import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.smartdigimkt.p1417u3.C19023b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18238a implements Cloneable {

    /* JADX INFO: renamed from: C */
    public int f67681C;

    /* JADX INFO: renamed from: D */
    public int f67682D;

    /* JADX INFO: renamed from: E */
    public int f67683E;

    /* JADX INFO: renamed from: F */
    public int f67684F;

    /* JADX INFO: renamed from: G */
    public int f67685G;

    /* JADX INFO: renamed from: H */
    public int f67686H;

    /* JADX INFO: renamed from: J */
    public String f67688J;

    /* JADX INFO: renamed from: K */
    public String f67689K;

    /* JADX INFO: renamed from: M */
    public int f67691M;

    /* JADX INFO: renamed from: N */
    public String f67692N;

    /* JADX INFO: renamed from: P */
    public String f67694P;

    /* JADX INFO: renamed from: Q */
    public double f67695Q;

    /* JADX INFO: renamed from: R */
    public double f67696R;

    /* JADX INFO: renamed from: S */
    public double f67697S;

    /* JADX INFO: renamed from: T */
    public String f67698T;

    /* JADX INFO: renamed from: U */
    public String f67699U;

    /* JADX INFO: renamed from: V */
    public int f67700V;

    /* JADX INFO: renamed from: W */
    public String f67701W;

    /* JADX INFO: renamed from: X */
    public int f67702X;

    /* JADX INFO: renamed from: Y */
    public int f67703Y;

    /* JADX INFO: renamed from: Z */
    public String f67704Z;

    /* JADX INFO: renamed from: a */
    public String f67705a;

    /* JADX INFO: renamed from: a0 */
    public double f67706a0;

    /* JADX INFO: renamed from: b */
    public String f67707b;

    /* JADX INFO: renamed from: b0 */
    public double f67708b0;

    /* JADX INFO: renamed from: c */
    public String f67709c;

    /* JADX INFO: renamed from: c0 */
    public long f67710c0;

    /* JADX INFO: renamed from: d */
    public String f67711d;

    /* JADX INFO: renamed from: d0 */
    public long f67712d0;

    /* JADX INFO: renamed from: e */
    public int f67713e;

    /* JADX INFO: renamed from: e0 */
    public long f67714e0;

    /* JADX INFO: renamed from: f */
    public int f67715f;

    /* JADX INFO: renamed from: f0 */
    public long f67716f0;

    /* JADX INFO: renamed from: h0 */
    public long f67720h0;

    /* JADX INFO: renamed from: i0 */
    public long f67722i0;

    /* JADX INFO: renamed from: k */
    public int f67724k;

    /* JADX INFO: renamed from: l */
    public JSONObject f67725l;

    /* JADX INFO: renamed from: m */
    public String f67726m;

    /* JADX INFO: renamed from: n */
    public long f67727n;

    /* JADX INFO: renamed from: o */
    public long f67728o;

    /* JADX INFO: renamed from: p */
    public String f67729p;

    /* JADX INFO: renamed from: q */
    public String f67730q;

    /* JADX INFO: renamed from: r */
    public long f67731r;

    /* JADX INFO: renamed from: s */
    public long f67732s;

    /* JADX INFO: renamed from: t */
    public long f67733t;

    /* JADX INFO: renamed from: u */
    public int f67734u;

    /* JADX INFO: renamed from: x */
    public int f67737x;

    /* JADX INFO: renamed from: g */
    public int f67717g = -1;

    /* JADX INFO: renamed from: h */
    public int f67719h = 0;

    /* JADX INFO: renamed from: i */
    public int f67721i = 0;

    /* JADX INFO: renamed from: j */
    public int f67723j = 0;

    /* JADX INFO: renamed from: v */
    public boolean f67735v = false;

    /* JADX INFO: renamed from: w */
    public int f67736w = 0;

    /* JADX INFO: renamed from: y */
    public int f67738y = 1;

    /* JADX INFO: renamed from: z */
    public int f67739z = 13;

    /* JADX INFO: renamed from: A */
    public boolean f67679A = false;

    /* JADX INFO: renamed from: B */
    public boolean f67680B = false;

    /* JADX INFO: renamed from: I */
    public String f67687I = "";

    /* JADX INFO: renamed from: L */
    public String f67690L = "Adx";

    /* JADX INFO: renamed from: O */
    public int f67693O = 66;

    /* JADX INFO: renamed from: g0 */
    public int f67718g0 = 0;

    /* JADX INFO: renamed from: a */
    public final C18238a m77290a() {
        try {
            return (C18238a) clone();
        } catch (Throwable unused) {
            return this;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77293b(JSONObject jSONObject) {
        try {
            jSONObject.put("dd_ori_price", String.valueOf(this.f67708b0));
            jSONObject.put(C4813k.f14660aO, String.valueOf(this.f67706a0));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77291a(JSONObject jSONObject) {
        try {
            if (!TextUtils.isEmpty(this.f67687I)) {
                jSONObject.put("deal_type", this.f67687I);
            }
            if (TextUtils.isEmpty(this.f67688J)) {
                return;
            }
            jSONObject.put("deal_id", this.f67688J);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77294b(JSONObject jSONObject, int i) {
        if (i != 6) {
            return;
        }
        try {
            if (this.f67679A) {
                this.f67680B = true;
                jSONObject.put("type", 28);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:7:0x000d, B:9:0x0013, B:11:0x001f, B:14:0x0028, B:16:0x0032, B:30:0x0064, B:19:0x003e, B:21:0x004c, B:26:0x0059), top: B:34:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77292a(JSONObject jSONObject, int i) {
        long jLongValue;
        C19023b c19023bM77905a = C19023b.m77905a();
        try {
            if (i != 4) {
                if (i == 6 && this.f67693O == 66) {
                    c19023bM77905a.getClass();
                    long j = this.f67722i0 - this.f67720h0;
                    if (j > 0) {
                        jSONObject.put("s_c_interval", j);
                        return;
                    }
                    return;
                }
                return;
            }
            if ("0".equals(this.f67709c)) {
                return;
            }
            c19023bM77905a.getClass();
            if (!TextUtils.isEmpty(this.f67705a)) {
                long j2 = this.f67720h0;
                Long l = (Long) c19023bM77905a.f70173a.get(this.f67705a);
                if (l != null && l.longValue() != 0 && j2 != 0) {
                    jLongValue = j2 - l.longValue();
                }
                if (jLongValue <= 0) {
                    jSONObject.put("pl_show_interval", jLongValue);
                    return;
                }
                return;
            }
            jLongValue = 0;
            if (jLongValue <= 0) {
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
