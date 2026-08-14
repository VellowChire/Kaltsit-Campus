package com.anythink.core.common.p114a;

import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4640bl;
import com.anythink.core.common.p121h.C4641bm;
import com.anythink.core.common.p121h.C4676r;
import com.anythink.core.common.p202v.C5202p;
import com.meishu.sdk.core.view.DownloadView;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.anythink.core.common.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4525e {
    /* JADX INFO: renamed from: a */
    private static C4676r m7842a(String str, JSONObject jSONObject, int i) {
        return m7843b(str, jSONObject, i);
    }

    /* JADX INFO: renamed from: b */
    private static C4676r m7843b(String str, JSONObject jSONObject, int i) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C4559i.e.f11384e);
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            } else if (!jSONObject.has("seatbid")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONArray("seatbid").optJSONObject(0);
            C4676r c4676r = new C4676r();
            c4676r.m10459I(jSONObjectOptJSONObject2.toString());
            c4676r.m10473Q(jSONObject.toString());
            c4676r.m10372b(str);
            c4676r.m10500j(jSONObjectOptJSONObject2.optString(C4813k.f14679ah));
            c4676r.m10503k(jSONObjectOptJSONObject2.optString("c_id"));
            c4676r.m10531w(jSONObjectOptJSONObject2.optString("pkg"));
            c4676r.m10506l(jSONObjectOptJSONObject2.optString("title"));
            c4676r.m10509m(jSONObjectOptJSONObject2.optString("desc"));
            c4676r.m10496i(jSONObjectOptJSONObject2.optInt("rating"));
            c4676r.m10512n(jSONObjectOptJSONObject2.optString("icon_u"));
            c4676r.m10518p(jSONObjectOptJSONObject2.optString("full_u"));
            c4676r.m10491g(jSONObjectOptJSONObject2.optInt("unit_type"));
            c4676r.m10520q(jSONObjectOptJSONObject2.optString("tp_logo_u"));
            c4676r.m10522r(jSONObjectOptJSONObject2.optString("cta"));
            c4676r.m10524s(jSONObjectOptJSONObject2.optString("video_u"));
            c4676r.m9286a(jSONObjectOptJSONObject2.optInt("video_l"));
            c4676r.m9283X(jSONObjectOptJSONObject2.optString("video_r"));
            c4676r.m9284Y(jSONObjectOptJSONObject2.optString("ec_u"));
            c4676r.m10526t(jSONObjectOptJSONObject2.optString("store_u"));
            c4676r.m10493h(jSONObjectOptJSONObject2.optInt("link_type"));
            c4676r.m10530v(jSONObjectOptJSONObject2.optString("click_u"));
            c4676r.m10528u(jSONObjectOptJSONObject2.optString("deeplink"));
            c4676r.m9292s(jSONObjectOptJSONObject2.optInt("crt_type", 1));
            c4676r.m9285Z(jSONObjectOptJSONObject2.optString("img_list"));
            c4676r.m9288aa(jSONObjectOptJSONObject2.optString("banner_xhtml"));
            c4676r.m10488f(jSONObjectOptJSONObject2.optInt("offer_firm_id"));
            c4676r.m10497i(jSONObjectOptJSONObject2.optString("jump_url"));
            try {
                String strOptString = jSONObjectOptJSONObject2.optString("sdk_resp");
                if (!TextUtils.isEmpty(strOptString)) {
                    c4676r.m10370a(new JSONObject(strOptString).optString("data"));
                }
            } catch (Throwable unused) {
            }
            c4676r.m9289ab(jSONObjectOptJSONObject2.optString("app_name"));
            c4676r.m10534x(jSONObjectOptJSONObject2.optString("publisher"));
            c4676r.m10536y(jSONObjectOptJSONObject2.optString("app_version"));
            c4676r.m10538z(jSONObjectOptJSONObject2.optString(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY));
            c4676r.m10443A(jSONObjectOptJSONObject2.optString(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION));
            c4676r.m10480c(jSONObjectOptJSONObject2.optString(C4582g.a.f12047N));
            c4676r.m10494h(jSONObjectOptJSONObject2.optString("mtr_ver"));
            int i2 = 2;
            c4676r.m9293t(jSONObjectOptJSONObject2.optInt("o_im_cap_sw", 2));
            c4676r.m9294u(jSONObjectOptJSONObject2.optInt("o_cl_cap_sw", 2));
            c4676r.m9295v(jSONObjectOptJSONObject2.optInt("c_im_cap_sw", 2));
            c4676r.m9296w(jSONObjectOptJSONObject2.optInt("c_cl_cap_sw", 2));
            if (i == 67) {
                c4676r.m10369a(2);
            } else {
                c4676r.m10369a(1);
            }
            c4676r.m10476a((AbstractC4683y) C4640bl.m9303u(jSONObjectOptJSONObject2.optString("ctrl")));
            c4676r.m9287a(C4641bm.m9338a(jSONObjectOptJSONObject2.optString(Common.tkStr)));
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject2.optString("nw_info"));
                c4676r.m9275S(jSONObject2.optString("app_id"));
                c4676r.m9277T(jSONObject2.optString("app_key"));
                c4676r.m9279U(jSONObject2.optString("unit_id"));
            } catch (Throwable unused2) {
            }
            c4676r.m9281V(jSONObjectOptJSONObject2.optString("dsp_id", ""));
            c4676r.m9282W(jSONObjectOptJSONObject2.optString("dsp_oid", ""));
            c4676r.m9290q(jSONObjectOptJSONObject2.optInt("fca", -1));
            c4676r.m9291r(jSONObjectOptJSONObject2.optInt("install_sw", -1));
            c4676r.m10453F(jSONObjectOptJSONObject2.optString("wv_ctrl"));
            c4676r.m10484e(jSONObjectOptJSONObject2.optInt("adp_type"));
            c4676r.m10489f(jSONObjectOptJSONObject2.optString("offer_html"));
            c4676r.m10492g(jSONObjectOptJSONObject2.optString("offer_url"));
            c4676r.m10483d(jSONObjectOptJSONObject2.optString("wx_username"));
            c4676r.m10485e(jSONObjectOptJSONObject2.optString("wx_path"));
            c4676r.m10479c(jSONObjectOptJSONObject2.optInt("o_w"));
            c4676r.m10482d(jSONObjectOptJSONObject2.optInt("o_h"));
            c4676r.m10371b(jSONObjectOptJSONObject2.optInt(C4676r.f13486c));
            c4676r.m10455G(jSONObjectOptJSONObject2.optString("mraid_u"));
            if (i == 66 && !TextUtils.isEmpty(c4676r.m10521r())) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("dp_package", "");
                c4676r.m10445B(strOptString2);
                if (TextUtils.isEmpty(strOptString2)) {
                    i2 = 3;
                } else if (C5202p.m14666b(C4569s.m8182b().m8317g(), strOptString2)) {
                    i2 = 1;
                }
                c4676r.m10499j(i2);
            }
            c4676r.m10457H(jSONObjectOptJSONObject2.optString("adm"));
            c4676r.m10514o(jSONObjectOptJSONObject2.optInt("cr_m", 1));
            c4676r.m10517p(jSONObjectOptJSONObject2.optInt("scr_m", 1));
            c4676r.m10508m(jSONObjectOptJSONObject2.optInt("img_w", 0));
            c4676r.m10511n(jSONObjectOptJSONObject2.optInt("img_h", 0));
            c4676r.m10502k(jSONObjectOptJSONObject2.optInt("video_w", 0));
            c4676r.m10505l(jSONObjectOptJSONObject2.optInt("video_h", 0));
            c4676r.m10463K(jSONObjectOptJSONObject2.optString("a_info", ""));
            c4676r.m10465L(jSONObjectOptJSONObject2.optString("a_privacy", ""));
            c4676r.m10461J(jSONObjectOptJSONObject2.optString("a_info_url", ""));
            c4676r.m10469N(jSONObjectOptJSONObject2.optString("fast_u", ""));
            c4676r.m10467M(jSONObjectOptJSONObject2.optString("market_u", ""));
            c4676r.m10471O(jSONObjectOptJSONObject2.optString("d_c_u", ""));
            c4676r.m10472P(jSONObjectOptJSONObject2.optString("om_ids", ""));
            c4676r.m10474R(jSONObjectOptJSONObject2.optString("p_pkg", ""));
            return c4676r;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
