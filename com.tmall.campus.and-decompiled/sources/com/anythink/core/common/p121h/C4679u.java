package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p217mg.api.MgAdInfo;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import com.anythink.core.p217mg.api.MgPreLoadCallbackRegister;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C4679u extends AbstractC4624aw {

    /* JADX INFO: renamed from: a */
    public static final String f13498a = "send_count";

    /* JADX INFO: renamed from: b */
    public static final int f13499b = 5;

    /* JADX INFO: renamed from: A */
    public String f13500A;

    /* JADX INFO: renamed from: B */
    public String f13501B;

    /* JADX INFO: renamed from: C */
    public String f13502C;

    /* JADX INFO: renamed from: D */
    public String f13503D;

    /* JADX INFO: renamed from: E */
    public String f13504E;

    /* JADX INFO: renamed from: F */
    public String f13505F;

    /* JADX INFO: renamed from: G */
    public String f13506G;

    /* JADX INFO: renamed from: H */
    public String f13507H;

    /* JADX INFO: renamed from: I */
    public String f13508I;

    /* JADX INFO: renamed from: J */
    public String f13509J;

    /* JADX INFO: renamed from: K */
    public String f13510K;

    /* JADX INFO: renamed from: L */
    public String f13511L;

    /* JADX INFO: renamed from: M */
    public String f13512M;

    /* JADX INFO: renamed from: N */
    public String f13513N;

    /* JADX INFO: renamed from: O */
    public String f13514O;

    /* JADX INFO: renamed from: P */
    public String f13515P;

    /* JADX INFO: renamed from: Q */
    public String f13516Q;

    /* JADX INFO: renamed from: R */
    public String f13517R;

    /* JADX INFO: renamed from: S */
    public String f13518S;

    /* JADX INFO: renamed from: T */
    public String f13519T;

    /* JADX INFO: renamed from: U */
    public String f13520U;

    /* JADX INFO: renamed from: V */
    public String f13521V;

    /* JADX INFO: renamed from: W */
    public JSONObject f13522W;

    /* JADX INFO: renamed from: X */
    public String f13523X;

    /* JADX INFO: renamed from: ab */
    public JSONObject f13527ab;

    /* JADX INFO: renamed from: ac */
    public String f13528ac;

    /* JADX INFO: renamed from: ad */
    public String f13529ad;

    /* JADX INFO: renamed from: af */
    public int f13531af;

    /* JADX INFO: renamed from: ag */
    private ATAdRequest f13532ag;

    /* JADX INFO: renamed from: c */
    public String f13533c;

    /* JADX INFO: renamed from: d */
    public String f13534d;

    /* JADX INFO: renamed from: e */
    public String f13535e;

    /* JADX INFO: renamed from: f */
    public String f13536f;

    /* JADX INFO: renamed from: g */
    public String f13537g;

    /* JADX INFO: renamed from: h */
    public String f13538h;

    /* JADX INFO: renamed from: i */
    public String f13539i;

    /* JADX INFO: renamed from: j */
    public String f13540j;

    /* JADX INFO: renamed from: k */
    public String f13541k;

    /* JADX INFO: renamed from: l */
    public String f13542l;

    /* JADX INFO: renamed from: o */
    public String f13545o;

    /* JADX INFO: renamed from: p */
    public String f13546p;

    /* JADX INFO: renamed from: q */
    public String f13547q;

    /* JADX INFO: renamed from: r */
    public String f13548r;

    /* JADX INFO: renamed from: s */
    public String f13549s;

    /* JADX INFO: renamed from: t */
    public String f13550t;

    /* JADX INFO: renamed from: u */
    public String f13551u;

    /* JADX INFO: renamed from: v */
    public String f13552v;

    /* JADX INFO: renamed from: w */
    public String f13553w;

    /* JADX INFO: renamed from: x */
    public String f13554x;

    /* JADX INFO: renamed from: y */
    public String f13555y;

    /* JADX INFO: renamed from: z */
    public String f13556z;

    /* JADX INFO: renamed from: m */
    public int f13543m = -1;

    /* JADX INFO: renamed from: n */
    public int f13544n = -1;

    /* JADX INFO: renamed from: Y */
    public int f13524Y = -1;

    /* JADX INFO: renamed from: Z */
    public int f13525Z = -1;

    /* JADX INFO: renamed from: aa */
    public int f13526aa = -1;

    /* JADX INFO: renamed from: ae */
    public int f13530ae = C4569s.m8182b().m8230G();

    private C4679u() {
    }

    public C4679u(String str, String str2) {
        this.f13518S = str;
        this.f13519T = str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m10386a(C4672n c4672n) {
        if (c4672n != null) {
            this.f13534d = c4672n.m9533aP();
            this.f13535e = c4672n.m9532aO();
            this.f13518S = c4672n.m9534aQ();
            this.f13545o = String.valueOf(c4672n.m9530aM());
            this.f13538h = String.valueOf(c4672n.m10175Z());
            this.f13542l = String.valueOf(c4672n.m10165U());
            this.f13543m = c4672n.m10167V();
            this.f13544n = c4672n.m10169W();
            this.f13541k = c4672n.m9531aN();
            this.f13520U = c4672n.m9525aH();
            this.f13521V = c4672n.m9526aI();
            this.f13528ac = c4672n.m9523aF();
            this.f13529ad = c4672n.m9536aS();
            m10383a(c4672n.m10177a());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10387a(C4682x c4682x) {
        if (c4682x != null) {
            this.f13534d = c4682x.f13647f;
            this.f13535e = c4682x.f13642a;
            this.f13538h = String.valueOf(c4682x.f13645d);
            this.f13545o = String.valueOf(c4682x.f13644c);
            this.f13528ac = c4682x.f13649h;
            this.f13529ad = c4682x.f13648g;
            this.f13530ae = c4682x.f13654m;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10388a(C5273l c5273l) {
        if (c5273l != null) {
            m10383a(c5273l.m15735s());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10383a(ATAdRequest aTAdRequest) {
        if (aTAdRequest != null) {
            this.f13530ae = aTAdRequest.getChannelSource();
        } else {
            this.f13530ae = C4569s.m8182b().m8230G();
        }
        this.f13532ag = aTAdRequest;
    }

    @Override // com.anythink.core.common.p121h.AbstractC4624aw
    /* JADX INFO: renamed from: a */
    public final JSONObject mo9112a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.f13533c);
            jSONObject.put("requestid", this.f13534d);
            jSONObject.put("unitid", this.f13535e);
            jSONObject.put(C4556f.f11235c, this.f13536f);
            jSONObject.put("sessionid", this.f13537g);
            jSONObject.put("groupid", this.f13538h);
            jSONObject.put("unitgroupid", this.f13539i);
            jSONObject.put("timestamp", this.f13540j);
            jSONObject.put(C4902f.f15221br, this.f13540j);
            jSONObject.put("asid", this.f13541k);
            jSONObject.put("refresh", this.f13542l);
            int i = this.f13543m;
            if (i != -1) {
                jSONObject.put("refresh_v2", i);
            }
            int i2 = this.f13544n;
            if (i2 != -1) {
                jSONObject.put("load_mode", i2);
            }
            int i3 = this.f13526aa;
            if (i3 != -1) {
                jSONObject.put(C4902f.f15211bh, i3);
            }
            jSONObject.put("traffic_group_id", this.f13545o);
            jSONObject.put("msg", this.f13546p);
            jSONObject.put("msg1", this.f13547q);
            jSONObject.put("msg2", this.f13548r);
            jSONObject.put("msg3", this.f13549s);
            jSONObject.put("msg4", this.f13550t);
            jSONObject.put("msg5", this.f13551u);
            jSONObject.put("msg6", this.f13552v);
            jSONObject.put("msg7", this.f13553w);
            jSONObject.put("msg8", this.f13554x);
            jSONObject.put("msg9", this.f13555y);
            jSONObject.put("msg10", this.f13556z);
            jSONObject.put("msg11", this.f13500A);
            jSONObject.put("msg12", this.f13501B);
            jSONObject.put("msg13", this.f13502C);
            jSONObject.put("msg14", this.f13503D);
            jSONObject.put("msg15", this.f13504E);
            jSONObject.put("msg16", this.f13505F);
            jSONObject.put("msg17", this.f13506G);
            jSONObject.put("msg18", this.f13507H);
            jSONObject.put("msg19", this.f13508I);
            jSONObject.put("msg20", this.f13509J);
            jSONObject.put("msg21", this.f13510K);
            jSONObject.put("msg22", this.f13511L);
            jSONObject.put("msg23", this.f13512M);
            jSONObject.put("msg24", this.f13513N);
            jSONObject.put("msg25", this.f13514O);
            jSONObject.put("msg26", this.f13515P);
            jSONObject.put("msg27", this.f13516Q);
            jSONObject.put("msg28", this.f13517R);
            jSONObject.put(C5273l.a.f18651T, this.f13520U);
            jSONObject.put(C4902f.f15160aj, this.f13521V);
            JSONObject jSONObject2 = this.f13522W;
            if (jSONObject2 != null) {
                jSONObject.put(C5273l.a.f18685aa, jSONObject2);
            }
            jSONObject.put("real_p", this.f13523X);
            int i4 = this.f13524Y;
            if (i4 != -1) {
                jSONObject.put("real_g", i4);
            }
            int i5 = this.f13525Z;
            if (i5 != -1) {
                jSONObject.put("real_t", i5);
            }
            JSONObject jSONObject3 = this.f13527ab;
            if (jSONObject3 != null) {
                jSONObject.put("adap_c", jSONObject3);
            }
            if (!TextUtils.isEmpty(this.f13528ac)) {
                jSONObject.put("x_c", new JSONArray(this.f13528ac));
            }
            if (!TextUtils.isEmpty(this.f13529ad)) {
                jSONObject.put("o_r", this.f13529ad);
            }
            jSONObject.put(C4902f.f15179bB, this.f13530ae);
            ATAdRequest aTAdRequest = this.f13532ag;
            MgPreLoadAdRequest preLoadInfo = (aTAdRequest == null || aTAdRequest.getPreLoadInfo() == null) ? null : this.f13532ag.getPreLoadInfo();
            if (preLoadInfo != null) {
                String placementId = preLoadInfo.getPlacementId();
                String psId = preLoadInfo.getPsId();
                String requestId = preLoadInfo.getRequestId();
                if (!TextUtils.isEmpty(placementId)) {
                    jSONObject.put("mmed_pl_id", placementId);
                }
                if (!TextUtils.isEmpty(psId)) {
                    jSONObject.put("mmed_psid", psId);
                }
                if (!TextUtils.isEmpty(requestId)) {
                    jSONObject.put("mmed_req_id", requestId);
                }
                jSONObject.put("mmed_wait_price_sw", preLoadInfo.getCpEcpmSwitch());
                jSONObject.put("mmed_wait_price_t", preLoadInfo.getCpEcpmTimeout());
                MgPreLoadCallbackRegister preLoadCallbackRegister = preLoadInfo.getPreLoadCallbackRegister();
                MgAdInfo mgAdInfo = preLoadCallbackRegister != null ? preLoadCallbackRegister.getMgAdInfo() : null;
                double uSDEcpm = mgAdInfo != null ? mgAdInfo.getUSDEcpm() : 0.0d;
                if (uSDEcpm > 0.0d) {
                    jSONObject.put("mmed_price", String.valueOf(uSDEcpm));
                }
            }
            int i6 = this.f13531af;
            if (i6 > 0) {
                jSONObject.put("smp_rate", i6);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static C4679u m10382a(String str) {
        C4679u c4679u = new C4679u();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("key")) {
                    c4679u.f13533c = jSONObject.optString("key", "");
                }
                if (jSONObject.has("requestid")) {
                    c4679u.f13534d = jSONObject.optString("requestid", "");
                }
                if (jSONObject.has("unitid")) {
                    c4679u.f13535e = jSONObject.optString("unitid", "");
                }
                if (jSONObject.has(C4556f.f11235c)) {
                    c4679u.f13536f = jSONObject.optString(C4556f.f11235c, "");
                }
                if (jSONObject.has("sessionid")) {
                    c4679u.f13537g = jSONObject.optString("sessionid", "");
                }
                if (jSONObject.has("groupid")) {
                    c4679u.f13538h = jSONObject.optString("groupid", "");
                }
                if (jSONObject.has("unitgroupid")) {
                    c4679u.f13539i = jSONObject.optString("unitgroupid", "");
                }
                if (jSONObject.has("timestamp")) {
                    c4679u.f13540j = jSONObject.optString("timestamp", "");
                }
                if (jSONObject.has("asid")) {
                    c4679u.f13541k = jSONObject.optString("asid", "");
                }
                if (jSONObject.has("refresh")) {
                    c4679u.f13542l = jSONObject.optString("refresh", "");
                }
                if (jSONObject.has(C4902f.f15211bh)) {
                    c4679u.f13526aa = jSONObject.optInt(C4902f.f15211bh, 0);
                }
                if (jSONObject.has("traffic_group_id")) {
                    c4679u.f13545o = jSONObject.optString("traffic_group_id", "");
                }
                if (jSONObject.has("msg")) {
                    c4679u.f13546p = jSONObject.optString("msg", "");
                }
                if (jSONObject.has("msg1")) {
                    c4679u.f13547q = jSONObject.optString("msg1", "");
                }
                if (jSONObject.has("msg2")) {
                    c4679u.f13548r = jSONObject.optString("msg2", "");
                }
                if (jSONObject.has("msg3")) {
                    c4679u.f13549s = jSONObject.optString("msg3", "");
                }
                if (jSONObject.has("msg4")) {
                    c4679u.f13550t = jSONObject.optString("msg4", "");
                }
                if (jSONObject.has("msg5")) {
                    c4679u.f13551u = jSONObject.optString("msg5", "");
                }
                if (jSONObject.has("msg6")) {
                    c4679u.f13552v = jSONObject.optString("msg6", "");
                }
                if (jSONObject.has("msg7")) {
                    c4679u.f13553w = jSONObject.optString("msg7", "");
                }
                if (jSONObject.has("msg8")) {
                    c4679u.f13554x = jSONObject.optString("msg8", "");
                }
                if (jSONObject.has("msg9")) {
                    c4679u.f13555y = jSONObject.optString("msg9", "");
                }
                if (jSONObject.has("msg10")) {
                    c4679u.f13556z = jSONObject.optString("msg10", "");
                }
                if (jSONObject.has("msg11")) {
                    c4679u.f13500A = jSONObject.optString("msg11", "");
                }
                if (jSONObject.has("msg12")) {
                    c4679u.f13501B = jSONObject.optString("msg12", "");
                }
                if (jSONObject.has("msg13")) {
                    c4679u.f13502C = jSONObject.optString("msg13", "");
                }
                if (jSONObject.has("msg14")) {
                    c4679u.f13503D = jSONObject.optString("msg14", "");
                }
                if (jSONObject.has("msg15")) {
                    c4679u.f13504E = jSONObject.optString("msg15", "");
                }
                if (jSONObject.has(C5273l.a.f18651T)) {
                    c4679u.f13520U = jSONObject.optString(C5273l.a.f18651T, "");
                }
                if (jSONObject.has(C4902f.f15160aj)) {
                    c4679u.f13521V = jSONObject.optString(C4902f.f15160aj, "");
                }
                if (jSONObject.has(C5273l.a.f18685aa)) {
                    c4679u.f13522W = jSONObject.optJSONObject(C5273l.a.f18685aa);
                }
                if (jSONObject.has("adap_c")) {
                    c4679u.f13527ab = jSONObject.optJSONObject("adap_c");
                }
                c4679u.f13523X = jSONObject.optString("real_p", "");
                c4679u.f13524Y = jSONObject.optInt("real_g", -1);
                c4679u.f13525Z = jSONObject.optInt("real_t", -1);
                if (jSONObject.has("x_c")) {
                    c4679u.f13528ac = jSONObject.optString("x_c");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return c4679u;
    }

    /* JADX INFO: renamed from: a */
    public final void m10385a(C4652bx c4652bx) {
        if (c4652bx != null) {
            m10383a(c4652bx.f13106z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10384a(C4606ae c4606ae) {
        if (c4606ae != null) {
            m10383a(c4606ae.f12476c);
        }
    }
}
