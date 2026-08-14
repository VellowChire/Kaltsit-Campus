package com.smartdigimkt.p1361l3;

import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p549nr.BaseConstants;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1442y4.AbstractC19251o;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.l3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18191b extends AbstractC18075d {

    /* JADX INFO: renamed from: Y1 */
    public int f67609Y1;

    /* JADX INFO: renamed from: t */
    public static C18191b m77265t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C18191b c18191b = new C18191b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c18191b.f66871a = jSONObject.optInt("f_t");
            c18191b.f66874b = jSONObject.optInt("v_c");
            c18191b.f66877c = jSONObject.optInt("s_b_t");
            c18191b.f66883e = jSONObject.optInt("e_c_a");
            c18191b.f66886f = jSONObject.optInt("v_m");
            c18191b.f66889g = jSONObject.optInt("s_c_t");
            c18191b.f66916p = jSONObject.optInt("m_t");
            c18191b.f66919q = jSONObject.optLong("o_c_t", 86400000L);
            c18191b.f66892h = jSONObject.optInt("ak_cfm");
            c18191b.f66904l = jSONObject.optLong("ctdown_time");
            c18191b.f66901k = jSONObject.optInt("sk_able");
            c18191b.f66907m = jSONObject.optInt("orient");
            c18191b.f66910n = jSONObject.optString("size");
            c18191b.f66913o = jSONObject.optInt("cl_btn");
            c18191b.f66928t = jSONObject.optInt("ec_r");
            c18191b.f66931u = jSONObject.optInt("ec_s_t");
            c18191b.f66934v = jSONObject.optInt("ec_l_t");
            c18191b.f66937w = jSONObject.optString(C4813k.f14651aF);
            c18191b.f67609Y1 = jSONObject.optInt("spl_type");
            c18191b.f66940x = jSONObject.optLong("or_t");
            c18191b.f66943y = jSONObject.optInt("rv_fail_reward");
            c18191b.f66946z = jSONObject.optInt("cl_sz");
            c18191b.f66795A = jSONObject.optInt("si_fit");
            if (jSONObject.has("at_cl_sw")) {
                jSONObject.optInt("at_cl_sw");
            }
            if (jSONObject.has("at_ct_ti")) {
                jSONObject.optInt("at_ct_ti");
            }
            if (jSONObject.has("int_cl_sw")) {
                c18191b.f66798B = jSONObject.optInt("int_cl_sw");
            }
            if (jSONObject.has("int_cl_ti")) {
                c18191b.f66801C = jSONObject.optInt("int_cl_ti");
            }
            if (jSONObject.has("sh_ec")) {
                c18191b.f66804D = jSONObject.optInt("sh_ec");
            }
            if (jSONObject.has("ipua")) {
                c18191b.f66807E = jSONObject.optInt("ipua");
            }
            if (jSONObject.has("clua")) {
                c18191b.f66810F = jSONObject.optInt("clua");
            }
            if (jSONObject.has("ap_arpt")) {
                c18191b.f66813G = jSONObject.optInt("ap_arpt");
            }
            if (jSONObject.has("ap_pasbl")) {
                c18191b.f66816H = jSONObject.optInt("ap_pasbl");
            }
            if (jSONObject.has("shk_sw")) {
                c18191b.f66825K = jSONObject.optInt("shk_sw");
            }
            if (jSONObject.has("shk_strength_and")) {
                c18191b.f66828L = jSONObject.optInt("shk_strength_and");
            }
            if (jSONObject.has("shk_time")) {
                c18191b.f66831M = jSONObject.optLong("shk_time");
            }
            if (jSONObject.has("click_cache_time")) {
                c18191b.f66837O = jSONObject.optInt("click_cache_time");
            } else {
                c18191b.f66837O = BaseConstants.Time.HOUR;
            }
            if (jSONObject.has("click_nt_sw")) {
                c18191b.f66840P = jSONObject.optInt("click_nt_sw");
            } else {
                c18191b.f66840P = 1;
            }
            if (jSONObject.has("ft_cl_sz")) {
                c18191b.f66843Q = jSONObject.optInt("ft_cl_sz");
            } else {
                c18191b.f66843Q = 1;
            }
            if (jSONObject.has("sh_cl_itp")) {
                c18191b.f66846R = jSONObject.optInt("sh_cl_itp");
            } else {
                c18191b.f66846R = 2;
            }
            c18191b.f66849S = jSONObject.optInt("shm_t", -1);
            if (jSONObject.has(C4594s.a.f12187d)) {
                c18191b.f66852T = jSONObject.optInt(C4594s.a.f12187d);
            } else {
                c18191b.f66852T = 100;
            }
            if (jSONObject.has("rsdl_rate")) {
                c18191b.f66855U = jSONObject.optInt("rsdl_rate");
            } else {
                c18191b.f66855U = 0;
            }
            if (jSONObject.has("video_ctn_type")) {
                c18191b.f66858V = jSONObject.optInt("video_ctn_type");
            } else {
                c18191b.f66858V = 2;
            }
            c18191b.f66881d0 = jSONObject.optInt("at_cl_img", 2) == 1;
            c18191b.f66884e0 = jSONObject.optInt("at_cl_video", 2) == 1;
            c18191b.f66887f0 = jSONObject.optInt("at_cl_ec", 2) == 1;
            c18191b.f66890g0 = jSONObject.optLong("at_cl_pt", 5000L);
            c18191b.f66893h0 = jSONObject.optLong("at_cl_pct", 5000L);
            c18191b.f66896i0 = jSONObject.optLong("at_cl_ec_pt", 5000L);
            c18191b.f66899j0 = jSONObject.optLong("at_cl_ec_pct", 5000L);
            c18191b.f66808E0 = jSONObject.optLong("sub_splash_time", 0L);
            c18191b.f66811F0 = jSONObject.optLong("s_b_t_top", 2000L);
            c18191b.f66814G0 = jSONObject.optLong("s_b_d_top", 5000L);
            c18191b.f66947z0 = jSONObject.optInt(AbstractC19251o.f71014a, 1);
            c18191b.f66796A0 = jSONObject.optInt(AbstractC19251o.f71015b, 2);
            c18191b.f66799B0 = jSONObject.optInt(AbstractC19251o.f71016c, 1);
            c18191b.f66805D0 = jSONObject.optInt("click_close", 2);
            c18191b.f66802C0 = jSONObject.optInt("cta_type", 1);
            c18191b.f66817H0 = jSONObject.optInt("cd_play_sw", 2);
            c18191b.f66839O1 = 2;
            int i = c18191b.f66828L;
            if (i <= 0) {
                i = 10;
            }
            c18191b.f66848R1 = i;
            c18191b.f66842P1 = 800;
            ArrayList arrayList = new ArrayList();
            arrayList.add(Double.valueOf(15.0d));
            arrayList.add(Double.valueOf(10.0d));
            c18191b.f66845Q1 = arrayList;
            return c18191b;
        } catch (JSONException e) {
            e.printStackTrace();
            return c18191b;
        }
    }
}
