package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p549nr.BaseConstants;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bb */
/* JADX INFO: loaded from: classes2.dex */
public final class C4630bb extends AbstractC4683y {

    /* JADX INFO: renamed from: o */
    protected int f12682o;

    /* JADX INFO: renamed from: u */
    public static C4630bb m9219u(String str) {
        C4630bb c4630bb = new C4630bb();
        if (TextUtils.isEmpty(str)) {
            return c4630bb;
        }
        try {
            return m9216a(new JSONObject(str));
        } catch (Throwable unused) {
            return c4630bb;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4630bb m9216a(JSONObject jSONObject) {
        C4630bb c4630bb = new C4630bb();
        try {
            c4630bb.m10798r(jSONObject.optInt("f_t"));
            c4630bb.m10802s(jSONObject.optInt("v_c"));
            c4630bb.m10806t(jSONObject.optInt("s_b_t"));
            c4630bb.m10813v(jSONObject.optInt("e_c_a"));
            c4630bb.m10816w(jSONObject.optInt("v_m"));
            c4630bb.m10819x(jSONObject.optInt("s_c_t"));
            c4630bb.m10778m(jSONObject.optInt("m_t"));
            c4630bb.m10735c(jSONObject.optLong("o_c_t", 604800000L));
            c4630bb.m10782n(jSONObject.optInt("ak_cfm"));
            c4630bb.m10729b(jSONObject.optLong("ctdown_time"));
            c4630bb.m10786o(jSONObject.optInt("sk_able"));
            c4630bb.m10790p(jSONObject.optInt("orient"));
            c4630bb.m10746e(jSONObject.optString("size"));
            c4630bb.m10794q(jSONObject.optInt("cl_btn"));
            c4630bb.m10821y(jSONObject.optInt("ec_r"));
            c4630bb.m10823z(jSONObject.optInt("ec_s_t"));
            c4630bb.m10633A(jSONObject.optInt("ec_l_t"));
            c4630bb.m10751f(jSONObject.optString(C4813k.f14651aF));
            c4630bb.f12682o = jSONObject.optInt("spl_type");
            c4630bb.m10687a(jSONObject.optLong("or_t"));
            c4630bb.m10749f(jSONObject.optInt("rv_fail_reward"));
            c4630bb.m10754g(jSONObject.optInt("cl_sz"));
            c4630bb.m10766j(jSONObject.optInt("si_fit"));
            if (jSONObject.has("at_cl_sw")) {
                c4630bb.m10635B(jSONObject.optInt("at_cl_sw"));
            }
            if (jSONObject.has("at_ct_ti")) {
                c4630bb.m10636C(jSONObject.optInt("at_ct_ti"));
            }
            if (jSONObject.has("int_cl_sw")) {
                c4630bb.m10639D(jSONObject.optInt("int_cl_sw"));
            }
            if (jSONObject.has("int_cl_ti")) {
                c4630bb.m10640E(jSONObject.optInt("int_cl_ti"));
            }
            if (jSONObject.has("sh_ec")) {
                c4630bb.m10643F(jSONObject.optInt("sh_ec"));
            }
            if (jSONObject.has("ipua")) {
                c4630bb.m10739d(jSONObject.optInt("ipua"));
            }
            if (jSONObject.has("clua")) {
                c4630bb.m10744e(jSONObject.optInt("clua"));
            }
            if (jSONObject.has("ap_arpt")) {
                c4630bb.m10645G(jSONObject.optInt("ap_arpt"));
            }
            if (jSONObject.has("ap_pasbl")) {
                c4630bb.m10647H(jSONObject.optInt("ap_pasbl"));
            }
            if (jSONObject.has("shk_sw")) {
                c4630bb.m10649I(jSONObject.optInt("shk_sw"));
            }
            if (jSONObject.has("shk_strength_and")) {
                c4630bb.m10650J(jSONObject.optInt("shk_strength_and"));
            }
            if (jSONObject.has("shk_time")) {
                c4630bb.m10740d(jSONObject.optLong("shk_time"));
            }
            if (jSONObject.has("click_cache_time")) {
                c4630bb.m10653K(jSONObject.optInt("click_cache_time"));
            } else {
                c4630bb.m10653K(BaseConstants.Time.HOUR);
            }
            if (jSONObject.has("click_nt_sw")) {
                c4630bb.m10655L(jSONObject.optInt("click_nt_sw"));
            } else {
                c4630bb.m10655L(1);
            }
            if (jSONObject.has("ft_cl_sz")) {
                c4630bb.m10758h(jSONObject.optInt("ft_cl_sz"));
            } else {
                c4630bb.m10758h(1);
            }
            if (jSONObject.has("sh_cl_itp")) {
                c4630bb.m10762i(jSONObject.optInt("sh_cl_itp"));
            } else {
                c4630bb.m10762i(2);
            }
            c4630bb.m10657M(jSONObject.optInt("shm_t", -1));
            if (jSONObject.has(C4594s.a.f12187d)) {
                c4630bb.m10659N(jSONObject.optInt(C4594s.a.f12187d));
            } else {
                c4630bb.m10659N(100);
            }
            if (jSONObject.has("rsdl_rate")) {
                c4630bb.m10661O(jSONObject.optInt("rsdl_rate"));
            } else {
                c4630bb.m10661O(0);
            }
            if (jSONObject.has("video_ctn_type")) {
                c4630bb.m10663P(jSONObject.optInt("video_ctn_type"));
            } else {
                c4630bb.m10663P(2);
            }
            c4630bb.m10737c(jSONObject.optInt("at_cl_img", 2) == 1);
            c4630bb.m10742d(jSONObject.optInt("at_cl_video", 2) == 1);
            c4630bb.m10747e(jSONObject.optInt("at_cl_ec", 2) == 1);
            c4630bb.m10745e(jSONObject.optLong("at_cl_pt", 5000L));
            c4630bb.m10750f(jSONObject.optLong("at_cl_pct", 5000L));
            c4630bb.m10755g(jSONObject.optLong("at_cl_ec_pt", 5000L));
            c4630bb.m10759h(jSONObject.optLong("at_cl_ec_pct", 5000L));
            c4630bb.m10771k(jSONObject.optLong("sub_splash_time", 0L));
            c4630bb.m10775l(jSONObject.optLong("s_b_t_top", 2000L));
            c4630bb.m10779m(jSONObject.optLong("s_b_d_top", 5000L));
            c4630bb.m10677W(jSONObject.optInt(C4582g.a.f12058j, 1));
            c4630bb.m10679X(jSONObject.optInt("apk_redown", 2));
            c4630bb.m10681Y(jSONObject.optInt("install_bg", 1));
            c4630bb.m10698aa(jSONObject.optInt("click_close", 2));
            c4630bb.m10700ab(jSONObject.optInt("cta_type", 1));
            c4630bb.m10702ac(jSONObject.optInt("cd_play_sw", 2));
            c4630bb.m10704ad(2);
            c4630bb.m10706af(c4630bb.m10815w());
            c4630bb.m10705ae(800);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Double.valueOf(15.0d));
            arrayList.add(Double.valueOf(10.0d));
            c4630bb.m10689a(arrayList);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c4630bb;
    }

    /* JADX INFO: renamed from: ae */
    private int m9218ae() {
        return this.f12682o;
    }

    /* JADX INFO: renamed from: aG */
    private void m9217aG(int i) {
        this.f12682o = i;
    }
}
