package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.p202v.C5202p;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bm */
/* JADX INFO: loaded from: classes2.dex */
public final class C4641bm implements Serializable {

    /* JADX INFO: renamed from: A */
    String[] f12754A;

    /* JADX INFO: renamed from: B */
    String[] f12755B;

    /* JADX INFO: renamed from: C */
    String[] f12756C;

    /* JADX INFO: renamed from: D */
    String[] f12757D;

    /* JADX INFO: renamed from: E */
    String[] f12758E;

    /* JADX INFO: renamed from: F */
    String[] f12759F;

    /* JADX INFO: renamed from: G */
    String[] f12760G;

    /* JADX INFO: renamed from: H */
    Map<Integer, String[]> f12761H;

    /* JADX INFO: renamed from: I */
    String[] f12762I;

    /* JADX INFO: renamed from: J */
    String[] f12763J;

    /* JADX INFO: renamed from: K */
    String f12764K;

    /* JADX INFO: renamed from: L */
    String f12765L;

    /* JADX INFO: renamed from: M */
    String f12766M;

    /* JADX INFO: renamed from: N */
    String f12767N;

    /* JADX INFO: renamed from: O */
    String f12768O;

    /* JADX INFO: renamed from: P */
    String f12769P;

    /* JADX INFO: renamed from: Q */
    String f12770Q;

    /* JADX INFO: renamed from: R */
    String f12771R;

    /* JADX INFO: renamed from: S */
    String f12772S;

    /* JADX INFO: renamed from: T */
    String f12773T;

    /* JADX INFO: renamed from: U */
    String f12774U;

    /* JADX INFO: renamed from: V */
    String f12775V;

    /* JADX INFO: renamed from: W */
    String f12776W;

    /* JADX INFO: renamed from: X */
    String f12777X;

    /* JADX INFO: renamed from: Y */
    String f12778Y;

    /* JADX INFO: renamed from: Z */
    String f12779Z;

    /* JADX INFO: renamed from: a */
    String f12780a;

    /* JADX INFO: renamed from: aa */
    String f12781aa;

    /* JADX INFO: renamed from: ab */
    String f12782ab;

    /* JADX INFO: renamed from: ac */
    String f12783ac;

    /* JADX INFO: renamed from: ad */
    String f12784ad;

    /* JADX INFO: renamed from: ae */
    String f12785ae;

    /* JADX INFO: renamed from: af */
    String f12786af;

    /* JADX INFO: renamed from: ag */
    String f12787ag;

    /* JADX INFO: renamed from: ah */
    String f12788ah;

    /* JADX INFO: renamed from: ai */
    String f12789ai;

    /* JADX INFO: renamed from: aj */
    String f12790aj;

    /* JADX INFO: renamed from: ak */
    String f12791ak;

    /* JADX INFO: renamed from: al */
    String f12792al;

    /* JADX INFO: renamed from: am */
    String f12793am;

    /* JADX INFO: renamed from: an */
    String f12794an;

    /* JADX INFO: renamed from: ao */
    String f12795ao;

    /* JADX INFO: renamed from: ap */
    String f12796ap;

    /* JADX INFO: renamed from: aq */
    String[] f12797aq;

    /* JADX INFO: renamed from: ar */
    String f12798ar;

    /* JADX INFO: renamed from: b */
    String[] f12799b;

    /* JADX INFO: renamed from: c */
    String[] f12800c;

    /* JADX INFO: renamed from: d */
    String[] f12801d;

    /* JADX INFO: renamed from: e */
    String[] f12802e;

    /* JADX INFO: renamed from: f */
    String[] f12803f;

    /* JADX INFO: renamed from: g */
    String[] f12804g;

    /* JADX INFO: renamed from: h */
    String[] f12805h;

    /* JADX INFO: renamed from: i */
    String[] f12806i;

    /* JADX INFO: renamed from: j */
    String[] f12807j;

    /* JADX INFO: renamed from: k */
    String[] f12808k;

    /* JADX INFO: renamed from: l */
    String[] f12809l;

    /* JADX INFO: renamed from: m */
    String[] f12810m;

    /* JADX INFO: renamed from: n */
    String[] f12811n;

    /* JADX INFO: renamed from: o */
    String[] f12812o;

    /* JADX INFO: renamed from: p */
    String[] f12813p;

    /* JADX INFO: renamed from: q */
    String[] f12814q;

    /* JADX INFO: renamed from: r */
    String[] f12815r;

    /* JADX INFO: renamed from: s */
    String[] f12816s;

    /* JADX INFO: renamed from: t */
    String[] f12817t;

    /* JADX INFO: renamed from: u */
    String[] f12818u;

    /* JADX INFO: renamed from: v */
    String[] f12819v;

    /* JADX INFO: renamed from: w */
    String[] f12820w;

    /* JADX INFO: renamed from: x */
    String[] f12821x;

    /* JADX INFO: renamed from: y */
    String[] f12822y;

    /* JADX INFO: renamed from: z */
    String[] f12823z;

    /* JADX INFO: renamed from: a */
    public static final C4641bm m9338a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            C4641bm c4641bm = new C4641bm();
            c4641bm.f12780a = jSONObject.optString("ks");
            c4641bm.f12799b = C5202p.m14657a(jSONObject.optJSONArray("nurl"));
            c4641bm.f12800c = C5202p.m14657a(jSONObject.optJSONArray("lurl"));
            c4641bm.f12801d = C5202p.m14657a(jSONObject.optJSONArray("imp"));
            c4641bm.f12802e = C5202p.m14657a(jSONObject.optJSONArray("click"));
            c4641bm.f12804g = C5202p.m14657a(jSONObject.optJSONArray("vstart"));
            c4641bm.f12805h = C5202p.m14657a(jSONObject.optJSONArray("v25"));
            c4641bm.f12806i = C5202p.m14657a(jSONObject.optJSONArray("v50"));
            c4641bm.f12807j = C5202p.m14657a(jSONObject.optJSONArray("v75"));
            c4641bm.f12808k = C5202p.m14657a(jSONObject.optJSONArray("v100"));
            c4641bm.f12809l = C5202p.m14657a(jSONObject.optJSONArray("vpaused"));
            c4641bm.f12810m = C5202p.m14657a(jSONObject.optJSONArray("vclick"));
            c4641bm.f12811n = C5202p.m14657a(jSONObject.optJSONArray("vmute"));
            c4641bm.f12812o = C5202p.m14657a(jSONObject.optJSONArray("vunmute"));
            c4641bm.f12813p = C5202p.m14657a(jSONObject.optJSONArray("ec_show"));
            c4641bm.f12814q = C5202p.m14657a(jSONObject.optJSONArray("ec_close"));
            c4641bm.f12815r = C5202p.m14657a(jSONObject.optJSONArray("apk_dl_star"));
            c4641bm.f12816s = C5202p.m14657a(jSONObject.optJSONArray("apk_dl_end"));
            c4641bm.f12817t = C5202p.m14657a(jSONObject.optJSONArray("apk_install"));
            c4641bm.f12818u = C5202p.m14657a(jSONObject.optJSONArray("vresumed"));
            c4641bm.f12819v = C5202p.m14657a(jSONObject.optJSONArray("vskip"));
            c4641bm.f12820w = C5202p.m14657a(jSONObject.optJSONArray("vfail"));
            c4641bm.f12821x = C5202p.m14657a(jSONObject.optJSONArray("apk_start_install"));
            c4641bm.f12822y = C5202p.m14657a(jSONObject.optJSONArray(MeishuOpenDeepLinkActivity.KEY_DEEP_START));
            c4641bm.f12823z = C5202p.m14657a(jSONObject.optJSONArray("dp_succ"));
            c4641bm.f12754A = C5202p.m14657a(jSONObject.optJSONArray("app_install"));
            c4641bm.f12755B = C5202p.m14657a(jSONObject.optJSONArray("app_uninstall"));
            c4641bm.f12756C = C5202p.m14657a(jSONObject.optJSONArray("app_unknow"));
            c4641bm.f12758E = C5202p.m14657a(jSONObject.optJSONArray("dp_inst_fail"));
            c4641bm.f12757D = C5202p.m14657a(jSONObject.optJSONArray("dp_uninst_fail"));
            c4641bm.f12759F = C5202p.m14657a(jSONObject.optJSONArray("vd_succ"));
            c4641bm.f12760G = C5202p.m14657a(jSONObject.optJSONArray("vrewarded"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("v_p_tracking");
            if (jSONArrayOptJSONArray != null) {
                c4641bm.f12761H = new HashMap();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("play_sec");
                    c4641bm.f12761H.put(Integer.valueOf(iOptInt), C5202p.m14657a(jSONObjectOptJSONObject.optJSONArray("list")));
                }
            }
            c4641bm.f12762I = C5202p.m14657a(jSONObject.optJSONArray("load_success"));
            c4641bm.f12763J = C5202p.m14657a(jSONObject.optJSONArray("load_fail"));
            c4641bm.f12764K = jSONObject.optString("tp_nurl");
            c4641bm.f12765L = jSONObject.optString("tp_imp");
            c4641bm.f12766M = jSONObject.optString("tp_click");
            c4641bm.f12767N = jSONObject.optString("tp_vstart");
            c4641bm.f12768O = jSONObject.optString("tp_v25");
            c4641bm.f12769P = jSONObject.optString("tp_v50");
            c4641bm.f12770Q = jSONObject.optString("tp_v75");
            c4641bm.f12771R = jSONObject.optString("tp_v100");
            c4641bm.f12772S = jSONObject.optString("tp_vpaused");
            c4641bm.f12773T = jSONObject.optString("tp_vclick");
            c4641bm.f12774U = jSONObject.optString("tp_vmute");
            c4641bm.f12775V = jSONObject.optString("tp_vunmute");
            c4641bm.f12776W = jSONObject.optString("tp_ec_show");
            c4641bm.f12777X = jSONObject.optString("tp_ec_close");
            c4641bm.f12778Y = jSONObject.optString("tp_apk_dl_star");
            c4641bm.f12779Z = jSONObject.optString("tp_apk_dl_end");
            c4641bm.f12781aa = jSONObject.optString("tp_apk_install");
            c4641bm.f12782ab = jSONObject.optString("tp_vresumed");
            c4641bm.f12783ac = jSONObject.optString("tp_vskip");
            c4641bm.f12784ad = jSONObject.optString("tp_vfail");
            c4641bm.f12785ae = jSONObject.optString("tp_apk_start_install");
            c4641bm.f12786af = jSONObject.optString("tp_dp_start");
            c4641bm.f12787ag = jSONObject.optString("tp_dp_succ");
            c4641bm.f12788ah = jSONObject.optString("tp_app_install");
            c4641bm.f12789ai = jSONObject.optString("tp_app_uninstall");
            c4641bm.f12790aj = jSONObject.optString("tp_app_unknow");
            c4641bm.f12792al = jSONObject.optString("tp_dp_inst_fail");
            c4641bm.f12791ak = jSONObject.optString("tp_dp_uninst_fail");
            c4641bm.f12793am = jSONObject.optString("tp_vd_succ");
            c4641bm.f12794an = jSONObject.optString("tp_vrewarded");
            c4641bm.f12795ao = jSONObject.optString("tp_load_success");
            c4641bm.f12796ap = jSONObject.optString("tp_load_fail");
            c4641bm.f12797aq = C5202p.m14657a(jSONObject.optJSONArray("vready"));
            c4641bm.f12798ar = jSONObject.optString("tp_ready");
            return c4641bm;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m9340a(String[] strArr) {
        this.f12803f = strArr;
    }

    /* JADX INFO: renamed from: b */
    private void m9360b(String[] strArr) {
        this.f12815r = strArr;
    }

    /* JADX INFO: renamed from: c */
    private void m9363c(String[] strArr) {
        this.f12816s = strArr;
    }

    /* JADX INFO: renamed from: d */
    private void m9364d(String[] strArr) {
        this.f12817t = strArr;
    }

    /* JADX INFO: renamed from: a */
    private String[] m9341a() {
        return this.f12762I;
    }

    /* JADX INFO: renamed from: b */
    private String[] m9361b() {
        return this.f12763J;
    }

    /* JADX INFO: renamed from: c */
    private String m9362c() {
        return this.f12780a;
    }

    /* JADX INFO: renamed from: d */
    private String[] m9365d() {
        return this.f12799b;
    }

    /* JADX INFO: renamed from: e */
    private String[] m9367e() {
        return this.f12800c;
    }

    /* JADX INFO: renamed from: f */
    private String[] m9369f() {
        return this.f12801d;
    }

    /* JADX INFO: renamed from: g */
    private String[] m9371g() {
        String[] strArr = this.f12802e;
        String[] strArr2 = this.f12803f;
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    /* JADX INFO: renamed from: h */
    private String[] m9373h() {
        return this.f12804g;
    }

    /* JADX INFO: renamed from: i */
    private String[] m9375i() {
        return this.f12805h;
    }

    /* JADX INFO: renamed from: j */
    private String[] m9377j() {
        return this.f12806i;
    }

    /* JADX INFO: renamed from: k */
    private String[] m9379k() {
        return this.f12807j;
    }

    /* JADX INFO: renamed from: l */
    private String[] m9381l() {
        return this.f12808k;
    }

    /* JADX INFO: renamed from: m */
    private String[] m9383m() {
        return this.f12809l;
    }

    /* JADX INFO: renamed from: n */
    private String[] m9385n() {
        return this.f12810m;
    }

    /* JADX INFO: renamed from: o */
    private String[] m9387o() {
        return this.f12811n;
    }

    /* JADX INFO: renamed from: p */
    private String[] m9389p() {
        return this.f12812o;
    }

    /* JADX INFO: renamed from: q */
    private String[] m9391q() {
        return this.f12813p;
    }

    /* JADX INFO: renamed from: r */
    private String[] m9393r() {
        return this.f12814q;
    }

    /* JADX INFO: renamed from: s */
    private String[] m9395s() {
        return this.f12815r;
    }

    /* JADX INFO: renamed from: t */
    private String[] m9397t() {
        return this.f12816s;
    }

    /* JADX INFO: renamed from: u */
    private String[] m9399u() {
        return this.f12817t;
    }

    /* JADX INFO: renamed from: v */
    private String[] m9401v() {
        return this.f12757D;
    }

    /* JADX INFO: renamed from: w */
    private String[] m9403w() {
        return this.f12758E;
    }

    /* JADX INFO: renamed from: x */
    private String[] m9405x() {
        return this.f12759F;
    }

    /* JADX INFO: renamed from: y */
    private String[] m9407y() {
        return this.f12760G;
    }

    /* JADX INFO: renamed from: z */
    private Map<Integer, String[]> m9408z() {
        return this.f12761H;
    }

    /* JADX INFO: renamed from: A */
    private String m9304A() {
        return this.f12764K;
    }

    /* JADX INFO: renamed from: B */
    private String m9306B() {
        return this.f12765L;
    }

    /* JADX INFO: renamed from: C */
    private String m9308C() {
        return this.f12766M;
    }

    /* JADX INFO: renamed from: D */
    private String m9310D() {
        return this.f12767N;
    }

    /* JADX INFO: renamed from: E */
    private String m9312E() {
        return this.f12768O;
    }

    /* JADX INFO: renamed from: F */
    private String m9314F() {
        return this.f12769P;
    }

    /* JADX INFO: renamed from: G */
    private String m9316G() {
        return this.f12770Q;
    }

    /* JADX INFO: renamed from: H */
    private String m9318H() {
        return this.f12771R;
    }

    /* JADX INFO: renamed from: I */
    private String m9320I() {
        return this.f12772S;
    }

    /* JADX INFO: renamed from: J */
    private String m9321J() {
        return this.f12773T;
    }

    /* JADX INFO: renamed from: K */
    private String m9322K() {
        return this.f12774U;
    }

    /* JADX INFO: renamed from: L */
    private String m9323L() {
        return this.f12775V;
    }

    /* JADX INFO: renamed from: M */
    private String m9324M() {
        return this.f12776W;
    }

    /* JADX INFO: renamed from: N */
    private String m9325N() {
        return this.f12777X;
    }

    /* JADX INFO: renamed from: O */
    private String m9326O() {
        return this.f12778Y;
    }

    /* JADX INFO: renamed from: P */
    private String m9327P() {
        return this.f12779Z;
    }

    /* JADX INFO: renamed from: Q */
    private String m9328Q() {
        return this.f12781aa;
    }

    /* JADX INFO: renamed from: R */
    private String[] m9329R() {
        return this.f12818u;
    }

    /* JADX INFO: renamed from: S */
    private String[] m9330S() {
        return this.f12819v;
    }

    /* JADX INFO: renamed from: T */
    private String[] m9331T() {
        return this.f12820w;
    }

    /* JADX INFO: renamed from: U */
    private String[] m9332U() {
        return this.f12821x;
    }

    /* JADX INFO: renamed from: V */
    private String[] m9333V() {
        return this.f12822y;
    }

    /* JADX INFO: renamed from: W */
    private String[] m9334W() {
        return this.f12823z;
    }

    /* JADX INFO: renamed from: X */
    private String[] m9335X() {
        return this.f12754A;
    }

    /* JADX INFO: renamed from: Y */
    private String[] m9336Y() {
        return this.f12755B;
    }

    /* JADX INFO: renamed from: Z */
    private String[] m9337Z() {
        return this.f12756C;
    }

    /* JADX INFO: renamed from: aa */
    private String m9343aa() {
        return this.f12782ab;
    }

    /* JADX INFO: renamed from: ab */
    private String m9344ab() {
        return this.f12783ac;
    }

    /* JADX INFO: renamed from: ac */
    private String m9345ac() {
        return this.f12784ad;
    }

    /* JADX INFO: renamed from: ad */
    private String m9346ad() {
        return this.f12785ae;
    }

    /* JADX INFO: renamed from: ae */
    private String m9347ae() {
        return this.f12786af;
    }

    /* JADX INFO: renamed from: af */
    private String m9348af() {
        return this.f12787ag;
    }

    /* JADX INFO: renamed from: ag */
    private String m9349ag() {
        return this.f12788ah;
    }

    /* JADX INFO: renamed from: ah */
    private String m9350ah() {
        return this.f12789ai;
    }

    /* JADX INFO: renamed from: ai */
    private String m9351ai() {
        return this.f12790aj;
    }

    /* JADX INFO: renamed from: aj */
    private String m9352aj() {
        return this.f12791ak;
    }

    /* JADX INFO: renamed from: ak */
    private String m9353ak() {
        return this.f12792al;
    }

    /* JADX INFO: renamed from: al */
    private String m9354al() {
        return this.f12793am;
    }

    /* JADX INFO: renamed from: am */
    private String m9355am() {
        return this.f12794an;
    }

    /* JADX INFO: renamed from: an */
    private String m9356an() {
        return this.f12795ao;
    }

    /* JADX INFO: renamed from: ao */
    private String m9357ao() {
        return this.f12796ap;
    }

    /* JADX INFO: renamed from: ap */
    private String[] m9358ap() {
        return this.f12797aq;
    }

    /* JADX INFO: renamed from: aq */
    private String m9359aq() {
        return this.f12798ar;
    }

    /* JADX INFO: renamed from: e */
    private void m9366e(String[] strArr) {
        this.f12799b = strArr;
    }

    /* JADX INFO: renamed from: f */
    private void m9368f(String[] strArr) {
        this.f12800c = strArr;
    }

    /* JADX INFO: renamed from: g */
    private void m9370g(String[] strArr) {
        this.f12801d = strArr;
    }

    /* JADX INFO: renamed from: h */
    private void m9372h(String[] strArr) {
        this.f12802e = strArr;
    }

    /* JADX INFO: renamed from: i */
    private void m9374i(String[] strArr) {
        this.f12804g = strArr;
    }

    /* JADX INFO: renamed from: j */
    private void m9376j(String[] strArr) {
        this.f12805h = strArr;
    }

    /* JADX INFO: renamed from: k */
    private void m9378k(String[] strArr) {
        this.f12806i = strArr;
    }

    /* JADX INFO: renamed from: l */
    private void m9380l(String[] strArr) {
        this.f12807j = strArr;
    }

    /* JADX INFO: renamed from: m */
    private void m9382m(String[] strArr) {
        this.f12808k = strArr;
    }

    /* JADX INFO: renamed from: n */
    private void m9384n(String[] strArr) {
        this.f12809l = strArr;
    }

    /* JADX INFO: renamed from: o */
    private void m9386o(String[] strArr) {
        this.f12810m = strArr;
    }

    /* JADX INFO: renamed from: p */
    private void m9388p(String[] strArr) {
        this.f12811n = strArr;
    }

    /* JADX INFO: renamed from: q */
    private void m9390q(String[] strArr) {
        this.f12812o = strArr;
    }

    /* JADX INFO: renamed from: r */
    private void m9392r(String[] strArr) {
        this.f12813p = strArr;
    }

    /* JADX INFO: renamed from: s */
    private void m9394s(String[] strArr) {
        this.f12814q = strArr;
    }

    /* JADX INFO: renamed from: t */
    private void m9396t(String[] strArr) {
        this.f12818u = strArr;
    }

    /* JADX INFO: renamed from: u */
    private void m9398u(String[] strArr) {
        this.f12819v = strArr;
    }

    /* JADX INFO: renamed from: v */
    private void m9400v(String[] strArr) {
        this.f12820w = strArr;
    }

    /* JADX INFO: renamed from: w */
    private void m9402w(String[] strArr) {
        this.f12821x = strArr;
    }

    /* JADX INFO: renamed from: x */
    private void m9404x(String[] strArr) {
        this.f12822y = strArr;
    }

    /* JADX INFO: renamed from: y */
    private void m9406y(String[] strArr) {
        this.f12823z = strArr;
    }

    /* JADX INFO: renamed from: z */
    private void m9409z(String[] strArr) {
        this.f12754A = strArr;
    }

    /* JADX INFO: renamed from: A */
    private void m9305A(String[] strArr) {
        this.f12755B = strArr;
    }

    /* JADX INFO: renamed from: B */
    private void m9307B(String[] strArr) {
        this.f12756C = strArr;
    }

    /* JADX INFO: renamed from: C */
    private void m9309C(String[] strArr) {
        this.f12757D = strArr;
    }

    /* JADX INFO: renamed from: D */
    private void m9311D(String[] strArr) {
        this.f12758E = strArr;
    }

    /* JADX INFO: renamed from: E */
    private void m9313E(String[] strArr) {
        this.f12759F = strArr;
    }

    /* JADX INFO: renamed from: F */
    private void m9315F(String[] strArr) {
        this.f12760G = strArr;
    }

    /* JADX INFO: renamed from: a */
    private void m9339a(Map<Integer, String[]> map) {
        this.f12761H = map;
    }

    /* JADX INFO: renamed from: G */
    private void m9317G(String[] strArr) {
        this.f12762I = strArr;
    }

    /* JADX INFO: renamed from: H */
    private void m9319H(String[] strArr) {
        this.f12763J = strArr;
    }

    /* JADX INFO: renamed from: a */
    private static String[] m9342a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }
}
