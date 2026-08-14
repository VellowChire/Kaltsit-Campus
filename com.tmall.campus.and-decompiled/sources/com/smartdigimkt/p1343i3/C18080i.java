package com.smartdigimkt.p1343i3;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4594s;
import com.smartdigimkt.p1442y4.AbstractC19251o;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.i3.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18080i extends AbstractC18075d {

    /* JADX INFO: renamed from: Y1 */
    public int f67016Y1;

    /* JADX INFO: renamed from: Z1 */
    public int f67017Z1;

    /* JADX INFO: renamed from: a2 */
    public int f67018a2;

    /* JADX INFO: renamed from: a */
    public static C18080i m77165a(JSONObject jSONObject) {
        int i;
        int i2;
        C18080i c18080i = new C18080i();
        if (jSONObject == null) {
            return c18080i;
        }
        try {
            c18080i.f66871a = jSONObject.optInt("f_t");
            int iOptInt = jSONObject.optInt("v_c");
            if (iOptInt == 1) {
                iOptInt = 0;
            } else if (iOptInt == 2) {
                iOptInt = 1;
            }
            c18080i.f66874b = iOptInt;
            c18080i.f66877c = jSONObject.optInt("s_b_t");
            if (jSONObject.has("s_b_d")) {
                c18080i.f66880d = jSONObject.optInt("s_b_d");
            }
            int iOptInt2 = jSONObject.optInt("e_c_a");
            if (iOptInt2 == 1) {
                iOptInt2 = 0;
            } else if (iOptInt2 == 2) {
                iOptInt2 = 1;
            } else if (iOptInt2 == 3) {
                iOptInt2 = 2;
            }
            c18080i.f66883e = iOptInt2;
            int iOptInt3 = jSONObject.optInt("ak_cfm");
            if (iOptInt3 == 1) {
                iOptInt3 = 0;
            } else if (iOptInt3 == 2) {
                iOptInt3 = 1;
            }
            c18080i.f66892h = iOptInt3;
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ak_cfm_c");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                        int iOptInt4 = jSONObject2.optInt("link_type");
                        int iOptInt5 = jSONObject2.optInt("scene");
                        if (iOptInt4 == 4) {
                            c18080i.m77107b(iOptInt5);
                        }
                        if (iOptInt4 == 1) {
                            c18080i.m77156v(iOptInt5);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            c18080i.f66916p = jSONObject.optInt("m_t");
            int iOptInt6 = jSONObject.optInt("cm");
            if (iOptInt6 == 1) {
                iOptInt6 = 0;
            } else if (iOptInt6 == 2) {
                iOptInt6 = 1;
            }
            c18080i.m77166M(iOptInt6);
            c18080i.f66807E = jSONObject.optInt("ipua");
            c18080i.f66810F = jSONObject.optInt("clua");
            c18080i.m77138l(jSONObject.optInt("dp_cm"));
            c18080i.m77167N(jSONObject.optInt("l_o_num"));
            c18080i.m77155u(jSONObject.optInt("ld_t"));
            c18080i.f66928t = jSONObject.optInt("ec_r");
            c18080i.f66931u = jSONObject.optInt("ec_s_t");
            c18080i.f66934v = jSONObject.optInt("ec_l_t");
            c18080i.f66940x = jSONObject.optLong("or_t");
            c18080i.f66943y = jSONObject.optInt("rv_fail_reward");
            c18080i.f66946z = jSONObject.optInt("cl_sz");
            c18080i.f66795A = jSONObject.optInt("si_fit");
            if (jSONObject.has("at_cl_sw")) {
                jSONObject.optInt("at_cl_sw");
            }
            if (jSONObject.has("at_ct_ti")) {
                jSONObject.optInt("at_ct_ti");
            }
            if (jSONObject.has("int_cl_sw")) {
                c18080i.f66798B = jSONObject.optInt("int_cl_sw");
            }
            if (jSONObject.has("int_cl_ti")) {
                c18080i.f66801C = jSONObject.optInt("int_cl_ti");
            }
            if (jSONObject.has("sh_ec")) {
                c18080i.f66804D = jSONObject.optInt("sh_ec");
            }
            if (jSONObject.has("ap_arpt")) {
                c18080i.f66813G = jSONObject.optInt("ap_arpt");
            }
            if (jSONObject.has("ap_pasbl")) {
                c18080i.f66816H = jSONObject.optInt("ap_pasbl");
            }
            if (jSONObject.has(C4813k.f14651aF)) {
                c18080i.f66937w = jSONObject.optString(C4813k.f14651aF);
            }
            if (jSONObject.has("shk_sw")) {
                c18080i.f66825K = jSONObject.optInt("shk_sw");
            }
            if (jSONObject.has("shk_strength_and")) {
                c18080i.f66828L = jSONObject.optInt("shk_strength_and");
            }
            if (jSONObject.has("shk_time")) {
                c18080i.f66831M = jSONObject.optLong("shk_time");
            }
            if (jSONObject.has("c_dp_i")) {
                c18080i.f66834N = jSONObject.optInt("c_dp_i");
            } else {
                c18080i.f66834N = 2;
            }
            if (jSONObject.has("click_cache_time")) {
                c18080i.f66837O = jSONObject.optInt("click_cache_time");
            }
            if (jSONObject.has("click_nt_sw")) {
                c18080i.f66840P = jSONObject.optInt("click_nt_sw");
            }
            if (jSONObject.has("ft_cl_sz")) {
                c18080i.f66843Q = jSONObject.optInt("ft_cl_sz");
            } else {
                c18080i.f66843Q = 1;
            }
            if (jSONObject.has("sh_cl_itp")) {
                c18080i.f66846R = jSONObject.optInt("sh_cl_itp");
            } else {
                c18080i.f66846R = 2;
            }
            c18080i.f66849S = jSONObject.optInt("shm_t", -1);
            if (jSONObject.has(C4594s.a.f12187d)) {
                c18080i.f66852T = jSONObject.optInt(C4594s.a.f12187d);
            } else {
                c18080i.f66852T = 100;
            }
            if (jSONObject.has("rsdl_rate")) {
                c18080i.f66855U = jSONObject.optInt("rsdl_rate");
            } else {
                c18080i.f66855U = 0;
            }
            if (jSONObject.has("video_ctn_type")) {
                c18080i.f66858V = jSONObject.optInt("video_ctn_type");
            } else {
                c18080i.f66858V = 2;
            }
            if (jSONObject.has("a_m_l_t")) {
                c18080i.f66861W = jSONObject.optInt("a_m_l_t");
            } else {
                c18080i.f66861W = 2;
            }
            if (jSONObject.has("c_t_a_r")) {
                i = 1;
                c18080i.f66864X = jSONObject.optInt("c_t_a_r", 1);
            } else {
                i = 1;
                c18080i.f66864X = 1;
            }
            if (jSONObject.has("s_t_a_r")) {
                c18080i.f66867Y = jSONObject.optInt("s_t_a_r", i);
            } else {
                c18080i.f66867Y = i;
            }
            if (jSONObject.has("i_a_b_r_l")) {
                c18080i.f66869Z = jSONObject.optInt("i_a_b_r_l", 0);
            } else {
                c18080i.f66869Z = 0;
            }
            if (jSONObject.has("preload_offer_html")) {
                c18080i.f66872a0 = jSONObject.optInt("preload_offer_html") == 1;
            } else {
                c18080i.f66872a0 = true;
            }
            if (jSONObject.has("re_monitor")) {
                c18080i.f66875b0 = jSONObject.optInt("re_monitor") == 1;
                i2 = 0;
            } else {
                i2 = 0;
                c18080i.f66875b0 = false;
            }
            c18080i.m77168O(jSONObject.optInt(C4813k.f14689ar, i2));
            c18080i.f66881d0 = jSONObject.optInt("at_cl_img", 2) == 1;
            c18080i.f66884e0 = jSONObject.optInt("at_cl_video", 2) == 1;
            c18080i.f66887f0 = jSONObject.optInt("at_cl_ec", 2) == 1;
            c18080i.f66890g0 = jSONObject.optLong("at_cl_pt", 5000L);
            c18080i.f66893h0 = jSONObject.optLong("at_cl_pct", 5000L);
            c18080i.f66896i0 = jSONObject.optLong("at_cl_ec_pt", 5000L);
            c18080i.f66899j0 = jSONObject.optLong("at_cl_ec_pct", 5000L);
            c18080i.m77133j(jSONObject.optLong("or_img_t", 5000L));
            c18080i.m77087B(jSONObject.optInt("animate_type", -1));
            c18080i.m77088C(jSONObject.optInt("render_wv_ld", 2));
            c18080i.m77123g(jSONObject.optInt("cl_invalid_sw", 2));
            c18080i.f66914o0 = jSONObject.optInt("stc_sw", 1);
            c18080i.f66917p0 = jSONObject.optInt("close_button_m", 0);
            c18080i.f66920q0 = jSONObject.optInt("cgf_sw", 1);
            c18080i.m77102a(jSONObject.optLong("cgf_t", 0L));
            c18080i.m77103a(jSONObject.optString("cgf_list", ""));
            c18080i.m77109b(jSONObject.optString("qa_po", ""));
            c18080i.m77097L(jSONObject.optInt("lp_pop", 2));
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shk_obj");
                if (jSONObjectOptJSONObject != null) {
                    c18080i.m77090E(jSONObjectOptJSONObject.optInt("shk_type", 3));
                    c18080i.m77145o(jSONObjectOptJSONObject.optString("shk_icon", ""));
                    c18080i.m77147p(jSONObjectOptJSONObject.optString("shk_text_l", ""));
                    c18080i.m77149q(jSONObjectOptJSONObject.optString("shk_text_m", ""));
                    c18080i.m77151r(jSONObjectOptJSONObject.optString("shk_text_s", ""));
                }
            } catch (Throwable unused2) {
            }
            c18080i.f66889g = jSONObject.optInt("s_c_t", 0);
            c18080i.m77158x(jSONObject.optInt("v_cls", 1));
            c18080i.f66808E0 = jSONObject.optLong("sub_splash_time", 0L);
            c18080i.f66811F0 = jSONObject.optLong("s_b_t_top", 2000L);
            c18080i.f66814G0 = jSONObject.optLong("s_b_d_top", 5000L);
            c18080i.f66817H0 = jSONObject.optInt("cd_play_sw", 2);
            c18080i.f66947z0 = jSONObject.optInt(AbstractC19251o.f71014a, 1);
            c18080i.f66796A0 = jSONObject.optInt(AbstractC19251o.f71015b, 2);
            c18080i.f66799B0 = jSONObject.optInt(AbstractC19251o.f71016c, 1);
            c18080i.f66805D0 = jSONObject.optInt("click_close", 2);
            c18080i.f66802C0 = jSONObject.optInt("cta_type", 1);
            c18080i.f66839O1 = jSONObject.optInt("a_s_way", 1);
            c18080i.f66842P1 = jSONObject.optInt("s_m_t", 800);
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("s_m_a");
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                        arrayList.add(Double.valueOf(jSONArrayOptJSONArray2.getDouble(i4)));
                    }
                } else {
                    arrayList.add(Double.valueOf(15.0d));
                    arrayList.add(Double.valueOf(10.0d));
                }
            } catch (Throwable unused3) {
                arrayList.clear();
                arrayList.add(Double.valueOf(15.0d));
                arrayList.add(Double.valueOf(10.0d));
            }
            c18080i.f66845Q1 = arrayList;
            c18080i.f66848R1 = jSONObject.optInt("s_s_a", 10);
            c18080i.m77105a(jSONObject.optInt("cta_pause", 2) == 1);
            if (c18080i.f66826K0) {
                c18080i.f66816H = 1;
            }
            c18080i.f66820I0 = jSONObject.optInt("nv_tmpt", -1);
            c18080i.m77129i(jSONObject.optInt("cta_style", 1));
            try {
                String string = jSONObject.getString("dcta_txt");
                if (!TextUtils.isEmpty(string)) {
                    c18080i.m77113c(new JSONObject(string).optString("lb_txt", ""));
                }
            } catch (Throwable unused4) {
            }
            int iOptInt7 = jSONObject.optInt("ec_style", 1);
            c18080i.f66835N0 = iOptInt7;
            int i5 = iOptInt7 != 2 ? (iOptInt7 == 3 || iOptInt7 == 4) ? 5 : 0 : 3;
            c18080i.m77112c(jSONObject.optInt("ec_cd_n", i5));
            c18080i.m77086A(jSONObject.optInt("ec_rp_style", 1));
            c18080i.m77160z(jSONObject.optInt("ec_rp_ca", 0));
            try {
                String string2 = jSONObject.getString("ec_rp_txt");
                if (!TextUtils.isEmpty(string2)) {
                    JSONObject jSONObject3 = new JSONObject(string2);
                    c18080i.m77134j(jSONObject3.optString("rp_t", ""));
                    c18080i.m77125g(jSONObject3.optString("rp_g", ""));
                    c18080i.m77128h(jSONObject3.optString("dl", ""));
                    c18080i.m77131i(jSONObject3.optString("n", ""));
                }
            } catch (Throwable unused5) {
            }
            c18080i.m77136k(jSONObject.optInt("sec_cd", i5));
            c18080i.m77089D(jSONObject.optInt("sec_ca", 1));
            c18080i.m77159y(jSONObject.optInt("ec_wd_ca", 1));
            try {
                String string3 = jSONObject.getString("ec_wd_txt");
                if (!TextUtils.isEmpty(string3)) {
                    JSONObject jSONObject4 = new JSONObject(string3);
                    c18080i.m77122f(jSONObject4.optString("wd_v", ""));
                    c18080i.m77139l(jSONObject4.optString("wd_i", ""));
                    c18080i.m77143n(jSONObject4.optString("wd_c_t", ""));
                    c18080i.m77141m(jSONObject4.optString("wd_c_i", ""));
                    c18080i.m77137k(jSONObject4.optString("wd_c_b_t", ""));
                }
            } catch (Throwable unused6) {
            }
            c18080i.f66888f1 = jSONObject.optInt("cls_style", 1);
            c18080i.m77153s(jSONObject.optString("cls_style_cw", ""));
            c18080i.m77108b(jSONObject.optLong("v_cd_style", 1L));
            c18080i.m77130i(jSONObject.optLong("rv_reward_tip", 0L));
            jSONObject.optInt("wf_dl_sw", 1);
            c18080i.m77132j(jSONObject.optInt("dp_b_sw", 2));
            c18080i.m77117e(jSONObject.optInt("ac_b", 1));
            c18080i.f66897i1 = jSONObject.optInt("it_cfg_type", 1);
            c18080i.m77124g(jSONObject.optLong("it_cfg_d_t", 5000L));
            c18080i.m77127h(jSONObject.optLong("it_cfg_r_t", 10000L));
            c18080i.m77121f(jSONObject.optLong("it_cfg_h_t", 5000L));
            c18080i.m77101a(jSONObject.optInt("p_a_style", 1));
            c18080i.m77114d(jSONObject.optInt("s_style", 1));
            c18080i.m77091F(jSONObject.optInt("s_cta_style", 1));
            c18080i.m77111c(jSONObject.optInt("ins_m_sw", 1));
            c18080i.m77099a(jSONObject.optDouble("o_c_b", 1.0d));
            c18080i.f66924r1 = jSONObject.optLong("s_d_t", 50L);
            c18080i.m77135k(jSONObject.optInt("deeplink_c_sw", 2));
            try {
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("ic_link_list");
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                        arrayList2.add(jSONArrayOptJSONArray3.getString(i6));
                    }
                }
                c18080i.m77104a(arrayList2);
            } catch (Throwable unused7) {
            }
            c18080i.m77148q(jSONObject.optInt("h5_ad_sw", 2));
            c18080i.m77150r(jSONObject.optInt("h5_n_f", 2));
            c18080i.m77144o(jSONObject.optInt("h5_ad_pre", 2));
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("h5_ad_t");
                if (jSONObjectOptJSONObject2 != null) {
                    c18080i.m77119e(jSONObjectOptJSONObject2.optString("t_url"));
                    c18080i.m77142n(jSONObjectOptJSONObject2.optInt("id"));
                    c18080i.m77116d(jSONObjectOptJSONObject2.optString("settings"));
                }
            } catch (Throwable unused8) {
            }
            c18080i.m77140m(jSONObject.optInt("x_cl", 0));
            c18080i.f66803C1 = 1;
            c18080i.m77157w(jSONObject.optInt("o_h_w_load_sw", 2));
            c18080i.m77115d(jSONObject.optLong("h5_l_l", 5000L));
            c18080i.m77118e(jSONObject.optLong("h5_r_t", C3774b.f5560a));
            c18080i.m77126h(jSONObject.optInt("offer_d_c", 1));
            c18080i.m77096K(jSONObject.optInt("check_w_f", 1));
            c18080i.m77152s(jSONObject.optInt("s_full", 2));
            c18080i.m77094I(jSONObject.optInt("dps_tk_up", 2));
            StringBuilder sb = new StringBuilder();
            String str = AbstractC19251o.f71020g;
            sb.append(str);
            sb.append("_o_m_e");
            c18080i.f66919q = jSONObject.optInt(sb.toString(), 86400000);
            c18080i.m77095J(jSONObject.optInt(str + "_i_c_u", 2));
            c18080i.m77120f(jSONObject.optInt("b_dp_i", 2));
            c18080i.m77146p(jSONObject.optInt("h5_pre_l_c", 2));
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("interaction");
                if (jSONObjectOptJSONObject3 != null) {
                    c18080i.m77154t(jSONObjectOptJSONObject3.optInt("interaction_type", 0));
                    if (jSONObjectOptJSONObject3.has("a_s_way_n")) {
                        c18080i.f66839O1 = jSONObjectOptJSONObject3.optInt("a_s_way_n", 1);
                    }
                    if (jSONObjectOptJSONObject3.has("s_m_t_n")) {
                        c18080i.f66842P1 = jSONObjectOptJSONObject3.optInt("s_m_t_n", 800);
                    }
                    if (jSONObjectOptJSONObject3.has("s_m_a_n")) {
                        ArrayList arrayList3 = new ArrayList();
                        try {
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject3.optJSONArray("s_m_a_n");
                            if (jSONArrayOptJSONArray4 != null) {
                                for (int i7 = 0; i7 < jSONArrayOptJSONArray4.length(); i7++) {
                                    arrayList3.add(Double.valueOf(jSONArrayOptJSONArray4.getDouble(i7)));
                                }
                            } else {
                                arrayList3.add(Double.valueOf(15.0d));
                                arrayList3.add(Double.valueOf(10.0d));
                            }
                        } catch (Throwable unused9) {
                            arrayList3.clear();
                            arrayList3.add(Double.valueOf(15.0d));
                            arrayList3.add(Double.valueOf(10.0d));
                        }
                        c18080i.f66845Q1 = arrayList3;
                    }
                    if (jSONObjectOptJSONObject3.has("s_s_a_n")) {
                        c18080i.f66848R1 = jSONObjectOptJSONObject3.optInt("s_s_a_n", 10);
                    }
                    if (jSONObjectOptJSONObject3.has("shk_time_n")) {
                        c18080i.f66831M = jSONObjectOptJSONObject3.optLong("shk_time_n", 0L);
                    }
                    if (jSONObjectOptJSONObject3.has("s_d_t_n")) {
                        c18080i.f66924r1 = jSONObjectOptJSONObject3.optLong("s_d_t_n", 50L);
                    }
                    c18080i.m77093H(jSONObjectOptJSONObject3.optInt("swipe_type", 1));
                    c18080i.m77092G(jSONObjectOptJSONObject3.optInt("swipe_n", 10));
                    c18080i.m77100a((float) jSONObjectOptJSONObject3.optDouble("degree_x", 30.0d));
                    c18080i.m77106b((float) jSONObjectOptJSONObject3.optDouble("degree_y", 30.0d));
                    c18080i.m77110c((float) jSONObjectOptJSONObject3.optDouble("degree_z", 30.0d));
                }
            } catch (Throwable unused10) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c18080i;
    }

    /* JADX INFO: renamed from: M */
    public final void m77166M(int i) {
        this.f67016Y1 = i;
    }

    /* JADX INFO: renamed from: N */
    public final void m77167N(int i) {
        this.f67017Z1 = i;
    }

    /* JADX INFO: renamed from: O */
    public final void m77168O(int i) {
        this.f67018a2 = i;
    }
}
