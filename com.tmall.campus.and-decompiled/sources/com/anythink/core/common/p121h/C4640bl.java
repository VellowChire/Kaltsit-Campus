package com.anythink.core.common.p121h;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.p549nr.BaseConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.bl */
/* JADX INFO: loaded from: classes2.dex */
public final class C4640bl extends AbstractC4683y {

    /* JADX INFO: renamed from: o */
    private int f12751o;

    /* JADX INFO: renamed from: p */
    private int f12752p;

    /* JADX INFO: renamed from: q */
    private int f12753q;

    /* JADX INFO: renamed from: ae */
    private int m9300ae() {
        return this.f12752p;
    }

    /* JADX INFO: renamed from: aG */
    private void m9297aG(int i) {
        this.f12752p = i;
    }

    /* JADX INFO: renamed from: af */
    private int m9301af() {
        return this.f12751o;
    }

    /* JADX INFO: renamed from: aH */
    private void m9298aH(int i) {
        this.f12751o = i;
    }

    /* JADX INFO: renamed from: ag */
    private int m9302ag() {
        return this.f12753q;
    }

    /* JADX INFO: renamed from: aI */
    private void m9299aI(int i) {
        this.f12753q = i;
    }

    /* JADX INFO: renamed from: u */
    public static C4640bl m9303u(String str) {
        int i;
        C4640bl c4640bl = new C4640bl();
        if (TextUtils.isEmpty(str)) {
            return c4640bl;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4640bl.m10798r(jSONObject.optInt("f_t"));
            int iOptInt = jSONObject.optInt("v_c");
            if (iOptInt == 1) {
                iOptInt = 0;
            } else if (iOptInt == 2) {
                iOptInt = 1;
            }
            c4640bl.m10802s(iOptInt);
            c4640bl.m10806t(jSONObject.optInt("s_b_t"));
            if (jSONObject.has("s_b_d")) {
                c4640bl.m10810u(jSONObject.optInt("s_b_d"));
            }
            int iOptInt2 = jSONObject.optInt("e_c_a");
            if (iOptInt2 == 1) {
                iOptInt2 = 0;
            } else if (iOptInt2 == 2) {
                iOptInt2 = 1;
            } else if (iOptInt2 == 3) {
                iOptInt2 = 2;
            }
            c4640bl.m10813v(iOptInt2);
            int iOptInt3 = jSONObject.optInt("ak_cfm");
            if (iOptInt3 == 1) {
                iOptInt3 = 0;
            } else if (iOptInt3 == 2) {
                iOptInt3 = 1;
            }
            c4640bl.m10782n(iOptInt3);
            c4640bl.m10778m(jSONObject.optInt("m_t"));
            int iOptInt4 = jSONObject.optInt("cm");
            if (iOptInt4 == 1) {
                iOptInt4 = 0;
            } else if (iOptInt4 == 2) {
                iOptInt4 = 1;
            }
            c4640bl.f12751o = iOptInt4;
            c4640bl.m10739d(jSONObject.optInt("ipua"));
            c4640bl.m10744e(jSONObject.optInt("clua"));
            c4640bl.m10774l(jSONObject.optInt("dp_cm"));
            c4640bl.f12752p = jSONObject.optInt("l_o_num");
            c4640bl.m10770k(jSONObject.optInt("ld_t"));
            c4640bl.m10821y(jSONObject.optInt("ec_r"));
            c4640bl.m10823z(jSONObject.optInt("ec_s_t"));
            c4640bl.m10633A(jSONObject.optInt("ec_l_t"));
            c4640bl.m10687a(jSONObject.optLong("or_t"));
            c4640bl.m10749f(jSONObject.optInt("rv_fail_reward"));
            c4640bl.m10754g(jSONObject.optInt("cl_sz"));
            c4640bl.m10766j(jSONObject.optInt("si_fit"));
            if (jSONObject.has("at_cl_sw")) {
                c4640bl.m10635B(jSONObject.optInt("at_cl_sw"));
            }
            if (jSONObject.has("at_ct_ti")) {
                c4640bl.m10636C(jSONObject.optInt("at_ct_ti"));
            }
            if (jSONObject.has("int_cl_sw")) {
                c4640bl.m10639D(jSONObject.optInt("int_cl_sw"));
            }
            if (jSONObject.has("int_cl_ti")) {
                c4640bl.m10640E(jSONObject.optInt("int_cl_ti"));
            }
            if (jSONObject.has("sh_ec")) {
                c4640bl.m10643F(jSONObject.optInt("sh_ec"));
            }
            if (jSONObject.has("ap_arpt")) {
                c4640bl.m10645G(jSONObject.optInt("ap_arpt"));
            }
            if (jSONObject.has("ap_pasbl")) {
                c4640bl.m10647H(jSONObject.optInt("ap_pasbl"));
            }
            if (jSONObject.has(C4813k.f14651aF)) {
                c4640bl.m10751f(jSONObject.optString(C4813k.f14651aF));
            }
            if (jSONObject.has("shk_sw")) {
                c4640bl.m10649I(jSONObject.optInt("shk_sw"));
            }
            if (jSONObject.has("shk_strength_and")) {
                c4640bl.m10650J(jSONObject.optInt("shk_strength_and"));
            }
            if (jSONObject.has("shk_time")) {
                c4640bl.m10740d(jSONObject.optLong("shk_time"));
            }
            if (jSONObject.has("click_cache_time")) {
                c4640bl.m10653K(jSONObject.optInt("click_cache_time"));
            }
            if (jSONObject.has("click_nt_sw")) {
                c4640bl.m10655L(jSONObject.optInt("click_nt_sw"));
            }
            if (jSONObject.has("ft_cl_sz")) {
                c4640bl.m10758h(jSONObject.optInt("ft_cl_sz"));
            } else {
                c4640bl.m10758h(1);
            }
            if (jSONObject.has("sh_cl_itp")) {
                c4640bl.m10762i(jSONObject.optInt("sh_cl_itp"));
            } else {
                c4640bl.m10762i(2);
            }
            c4640bl.m10657M(jSONObject.optInt("shm_t", -1));
            if (jSONObject.has(C4594s.a.f12187d)) {
                c4640bl.m10659N(jSONObject.optInt(C4594s.a.f12187d));
            } else {
                c4640bl.m10659N(100);
            }
            if (jSONObject.has("rsdl_rate")) {
                c4640bl.m10661O(jSONObject.optInt("rsdl_rate"));
            } else {
                c4640bl.m10661O(0);
            }
            if (jSONObject.has("video_ctn_type")) {
                c4640bl.m10663P(jSONObject.optInt("video_ctn_type"));
            } else {
                c4640bl.m10663P(2);
            }
            if (jSONObject.has("preload_offer_html")) {
                c4640bl.m10690a(jSONObject.optInt("preload_offer_html") == 1);
            } else {
                c4640bl.m10690a(true);
            }
            if (jSONObject.has("re_monitor")) {
                c4640bl.m10732b(jSONObject.optInt("re_monitor") == 1);
                i = 0;
            } else {
                i = 0;
                c4640bl.m10732b(false);
            }
            c4640bl.f12753q = jSONObject.optInt(C4813k.f14689ar, i);
            c4640bl.m10737c(jSONObject.optInt("at_cl_img", 2) == 1);
            c4640bl.m10742d(jSONObject.optInt("at_cl_video", 2) == 1);
            c4640bl.m10747e(jSONObject.optInt("at_cl_ec", 2) == 1);
            c4640bl.m10745e(jSONObject.optLong("at_cl_pt", 5000L));
            c4640bl.m10750f(jSONObject.optLong("at_cl_pct", 5000L));
            c4640bl.m10755g(jSONObject.optLong("at_cl_ec_pt", 5000L));
            c4640bl.m10759h(jSONObject.optLong("at_cl_ec_pct", 5000L));
            c4640bl.m10763i(jSONObject.optLong("or_img_t", 5000L));
            c4640bl.m10667R(jSONObject.optInt("animate_type", -1));
            c4640bl.m10665Q(jSONObject.optInt("render_wv_ld", 2));
            c4640bl.m10669S(jSONObject.optInt("cl_invalid_sw", 2));
            c4640bl.m10671T(jSONObject.optInt("stc_sw", 1));
            c4640bl.m10673U(jSONObject.optInt("close_button_m", 0));
            c4640bl.m10675V(jSONObject.optInt("cgf_sw", 1));
            c4640bl.m10767j(jSONObject.optLong("cgf_t", 0L));
            c4640bl.m10756g(jSONObject.optString("cgf_list", ""));
            c4640bl.m10760h(jSONObject.optString("qa_po", ""));
            c4640bl.m10734c(jSONObject.optInt("lp_pop", 2));
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shk_obj");
                if (jSONObjectOptJSONObject != null) {
                    c4640bl.m10728b(jSONObjectOptJSONObject.optInt("shk_type", 3));
                    c4640bl.m10688a(jSONObjectOptJSONObject.optString("shk_icon", ""));
                    c4640bl.m10730b(jSONObjectOptJSONObject.optString("shk_text_l", ""));
                    c4640bl.m10736c(jSONObjectOptJSONObject.optString("shk_text_m", ""));
                    c4640bl.m10741d(jSONObjectOptJSONObject.optString("shk_text_s", ""));
                }
            } catch (Throwable unused) {
            }
            c4640bl.m10819x(jSONObject.optInt("s_c_t", 0));
            c4640bl.m10683Z(jSONObject.optInt("v_cls", 1));
            c4640bl.m10771k(jSONObject.optLong("sub_splash_time", 0L));
            c4640bl.m10775l(jSONObject.optLong("s_b_t_top", 2000L));
            c4640bl.m10779m(jSONObject.optLong("s_b_d_top", 5000L));
            c4640bl.m10702ac(jSONObject.optInt("cd_play_sw", 2));
            c4640bl.m10677W(jSONObject.optInt(C4582g.a.f12058j, 1));
            c4640bl.m10679X(jSONObject.optInt("apk_redown", 2));
            c4640bl.m10681Y(jSONObject.optInt("install_bg", 1));
            c4640bl.m10735c(jSONObject.optInt("adx_cache_time", BaseConstants.Time.WEEK));
            c4640bl.m10698aa(jSONObject.optInt("click_close", 2));
            c4640bl.m10700ab(jSONObject.optInt("cta_type", 1));
            c4640bl.m10704ad(jSONObject.optInt("a_s_way", 1));
            c4640bl.m10705ae(jSONObject.optInt("s_m_t", 800));
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("s_m_a");
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(Double.valueOf(jSONArrayOptJSONArray.getDouble(i2)));
                    }
                } else {
                    arrayList.add(Double.valueOf(15.0d));
                    arrayList.add(Double.valueOf(10.0d));
                }
            } catch (Throwable unused2) {
                arrayList.clear();
                arrayList.add(Double.valueOf(15.0d));
                arrayList.add(Double.valueOf(10.0d));
            }
            c4640bl.m10689a(arrayList);
            c4640bl.m10706af(jSONObject.optInt("s_s_a", 10));
            c4640bl.m10752f(jSONObject.optInt("cta_pause", 2) == 1);
            if (c4640bl.m10651J()) {
                c4640bl.m10647H(1);
            }
            c4640bl.m10713am(jSONObject.optInt("nv_tmpt", -1));
            c4640bl.m10707ag(jSONObject.optInt("cta_style", 1));
            try {
                String string = jSONObject.getString("dcta_txt");
                if (!TextUtils.isEmpty(string)) {
                    c4640bl.m10780m(new JSONObject(string).optString("lb_txt", ""));
                }
            } catch (Throwable unused3) {
            }
            c4640bl.m10708ah(jSONObject.optInt("ec_style", 1));
            int iM10652K = c4640bl.m10652K();
            int i3 = iM10652K != 2 ? (iM10652K == 3 || iM10652K == 4) ? 5 : 0 : 3;
            c4640bl.m10783n(jSONObject.optInt("ec_cd_n", i3));
            c4640bl.m10709ai(jSONObject.optInt("ec_rp_style", 1));
            c4640bl.m10710aj(jSONObject.optInt("ec_rp_ca", 0));
            try {
                String string2 = jSONObject.getString("ec_rp_txt");
                if (!TextUtils.isEmpty(string2)) {
                    JSONObject jSONObject2 = new JSONObject(string2);
                    c4640bl.m10764i(jSONObject2.optString("rp_t", ""));
                    c4640bl.m10768j(jSONObject2.optString("rp_g", ""));
                    c4640bl.m10772k(jSONObject2.optString("dl", ""));
                    c4640bl.m10776l(jSONObject2.optString("n", ""));
                }
            } catch (Throwable unused4) {
            }
            c4640bl.m10787o(jSONObject.optInt("sec_cd", i3));
            c4640bl.m10711ak(jSONObject.optInt("sec_ca", 1));
            c4640bl.m10712al(jSONObject.optInt("ec_wd_ca", 1));
            try {
                String string3 = jSONObject.getString("ec_wd_txt");
                if (!TextUtils.isEmpty(string3)) {
                    JSONObject jSONObject3 = new JSONObject(string3);
                    c4640bl.m10784n(jSONObject3.optString("wd_v", ""));
                    c4640bl.m10788o(jSONObject3.optString("wd_i", ""));
                    c4640bl.m10792p(jSONObject3.optString("wd_c_t", ""));
                    c4640bl.m10796q(jSONObject3.optString("wd_c_i", ""));
                    c4640bl.m10800r(jSONObject3.optString("wd_c_b_t", ""));
                }
            } catch (Throwable unused5) {
            }
            c4640bl.m10714an(jSONObject.optInt("cls_style", 1));
            c4640bl.m10804s(jSONObject.optString("cls_style_cw", ""));
            c4640bl.m10795q(jSONObject.optLong("v_cd_style", 1L));
            c4640bl.m10791p(jSONObject.optLong("rv_reward_tip", 0L));
            c4640bl.m10715ao(jSONObject.optInt("wf_dl_sw", 1));
            c4640bl.m10716ap(jSONObject.optInt("dp_b_sw", 2));
            c4640bl.m10717aq(jSONObject.optInt("ac_b", 1));
            c4640bl.m10718ar(jSONObject.optInt("it_cfg_type", 1));
            c4640bl.m10799r(jSONObject.optLong("it_cfg_d_t", 5000L));
            c4640bl.m10803s(jSONObject.optLong("it_cfg_r_t", 10000L));
            c4640bl.m10807t(jSONObject.optLong("it_cfg_h_t", 5000L));
            c4640bl.m10719as(jSONObject.optInt("p_a_style", 1));
            c4640bl.m10720at(jSONObject.optInt("s_style", 1));
            c4640bl.m10721au(jSONObject.optInt("s_cta_style", 1));
            c4640bl.m10722av(jSONObject.optInt("ins_m_sw", 1));
            c4640bl.m10685a(jSONObject.optDouble("o_c_b", 1.0d));
            c4640bl.m10811u(jSONObject.optLong("s_d_t", 50L));
            c4640bl.m10723aw(jSONObject.optInt("deeplink_c_sw", 2));
            try {
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ic_link_list");
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                        arrayList2.add(jSONArrayOptJSONArray2.getString(i4));
                    }
                }
                c4640bl.m10731b(arrayList2);
            } catch (Throwable unused6) {
            }
            c4640bl.m10724ax(jSONObject.optInt("h5_ad_sw", 2));
            c4640bl.m10726az(jSONObject.optInt("h5_n_f", 2));
            c4640bl.m10725ay(jSONObject.optInt("h5_ad_pre", 2));
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("h5_ad_t");
                if (jSONObjectOptJSONObject2 != null) {
                    c4640bl.m10808t(jSONObjectOptJSONObject2.optString("t_url"));
                    c4640bl.m10691aA(jSONObjectOptJSONObject2.optInt("id"));
                }
            } catch (Throwable unused7) {
            }
            c4640bl.m10692aB(jSONObject.optInt("x_cl", 0));
            c4640bl.m10699ab();
            c4640bl.m10693aC(jSONObject.optInt("o_h_w_load_sw", 2));
            c4640bl.m10814v(jSONObject.optLong("h5_l_l", 5000L));
            c4640bl.m10817w(jSONObject.optLong("h5_r_t", C3774b.f5560a));
            c4640bl.m10694aD(jSONObject.optInt("offer_d_c", 1));
            c4640bl.m10695aE(jSONObject.optInt("check_w_f", 1));
            c4640bl.m10696aF(jSONObject.optInt("s_full", 2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c4640bl;
    }
}
