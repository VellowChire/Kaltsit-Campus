package com.smartdigimkt.p1297b3;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p121h.C4676r;
import com.meishu.sdk.core.view.DownloadView;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18080i;
import com.smartdigimkt.p1343i3.C18081j;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19251o;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.smartdigimkt.b3.l */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17545l {
    /* JADX INFO: renamed from: a */
    public static C18073b m76511a(String str, JSONObject jSONObject, String str2, int i, boolean z) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            } else if (!jSONObject.has("seatbid")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONArray("seatbid").optJSONObject(0);
            C18073b c18073b = new C18073b();
            if (TextUtils.isEmpty(str2)) {
                c18073b.f66770c0 = jSONObject.toString();
            } else {
                c18073b.f66770c0 = str2;
            }
            c18073b.f66765a = jSONObjectOptJSONObject2.optString(C4813k.f14679ah);
            c18073b.f66767b = jSONObjectOptJSONObject2.optString("c_id");
            c18073b.f66781m = jSONObjectOptJSONObject2.optString("pkg");
            c18073b.f66769c = jSONObjectOptJSONObject2.optString("title");
            c18073b.f66771d = jSONObjectOptJSONObject2.optString("desc");
            jSONObjectOptJSONObject2.optInt("rating");
            c18073b.f66773e = jSONObjectOptJSONObject2.optString("icon_u");
            c18073b.f66774f = jSONObjectOptJSONObject2.optString("full_u");
            c18073b.f66782n = jSONObjectOptJSONObject2.optInt("unit_type");
            c18073b.f66775g = jSONObjectOptJSONObject2.optString("tp_logo_u");
            c18073b.f66776h = jSONObjectOptJSONObject2.optString("cta");
            c18073b.f66777i = jSONObjectOptJSONObject2.optString("video_u");
            c18073b.f67000e0 = jSONObjectOptJSONObject2.optInt("video_l");
            jSONObjectOptJSONObject2.optString("video_r");
            c18073b.f67001f0 = jSONObjectOptJSONObject2.optString("ec_u");
            c18073b.f66778j = jSONObjectOptJSONObject2.optString("store_u");
            c18073b.f66783o = jSONObjectOptJSONObject2.optInt("link_type");
            c18073b.f66780l = jSONObjectOptJSONObject2.optString("click_u");
            c18073b.f66779k = jSONObjectOptJSONObject2.optString("deeplink");
            c18073b.f67002g0 = jSONObjectOptJSONObject2.optInt("crt_type", 1);
            c18073b.f67003h0 = jSONObjectOptJSONObject2.optString("img_list");
            jSONObjectOptJSONObject2.optString("banner_xhtml");
            c18073b.f66784p = jSONObjectOptJSONObject2.optInt("offer_firm_id");
            c18073b.f66785q = jSONObjectOptJSONObject2.optString("jump_url");
            try {
                String strOptString = jSONObjectOptJSONObject2.optString("sdk_resp");
                if (!TextUtils.isEmpty(strOptString)) {
                    c18073b.f66736u0 = new JSONObject(strOptString).optString("data");
                }
            } catch (Throwable unused) {
            }
            c18073b.f67005j0 = jSONObjectOptJSONObject2.optString("app_name");
            c18073b.f66786r = jSONObjectOptJSONObject2.optString("publisher");
            c18073b.f66787s = jSONObjectOptJSONObject2.optString("app_version");
            c18073b.f66788t = jSONObjectOptJSONObject2.optString(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY);
            c18073b.f66789u = jSONObjectOptJSONObject2.optString(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION);
            c18073b.f66790v = jSONObjectOptJSONObject2.optString(C4582g.a.f12047N);
            jSONObjectOptJSONObject2.optString("mtr_ver");
            int i2 = 2;
            c18073b.f67006k0 = jSONObjectOptJSONObject2.optInt("o_im_cap_sw", 2);
            c18073b.f67007l0 = jSONObjectOptJSONObject2.optInt("o_cl_cap_sw", 2);
            c18073b.f67008m0 = jSONObjectOptJSONObject2.optInt("c_im_cap_sw", 2);
            c18073b.f67009n0 = jSONObjectOptJSONObject2.optInt("c_cl_cap_sw", 2);
            if (i == 67) {
                c18073b.f66737v0 = 2;
            } else {
                c18073b.f66737v0 = 1;
            }
            c18073b.f66791w = C18080i.m77165a(jSONObjectOptJSONObject2.optJSONObject("ctrl"));
            c18073b.f67004i0 = C18081j.m77169a(jSONObjectOptJSONObject2.optJSONObject(Common.tkStr));
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("nw_info");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.optString("app_id");
                    jSONObjectOptJSONObject3.optString("app_key");
                    jSONObjectOptJSONObject3.optString("unit_id");
                }
            } catch (Throwable unused2) {
            }
            c18073b.f67010o0 = jSONObjectOptJSONObject2.optString("dsp_id", "");
            c18073b.f67011p0 = jSONObjectOptJSONObject2.optString("dsp_oid", "");
            c18073b.f67012q0 = jSONObjectOptJSONObject2.optInt("fca", -1);
            c18073b.f67013r0 = jSONObjectOptJSONObject2.optInt(AbstractC19251o.f71017d, -1);
            c18073b.f66793y = jSONObjectOptJSONObject2.optString("wv_ctrl");
            c18073b.f66794z = jSONObjectOptJSONObject2.optInt("adp_type");
            c18073b.f66739A = jSONObjectOptJSONObject2.optString("offer_html");
            c18073b.f66740B = jSONObjectOptJSONObject2.optString("offer_url");
            c18073b.f66741C = jSONObjectOptJSONObject2.optString("wx_username");
            c18073b.f66742D = jSONObjectOptJSONObject2.optString("wx_path");
            c18073b.f66743E = jSONObjectOptJSONObject2.optInt("o_w");
            c18073b.f66744F = jSONObjectOptJSONObject2.optInt("o_h");
            if (z) {
                jSONObjectOptJSONObject2.put(C4676r.f13486c, 1);
            }
            c18073b.f66738w0 = jSONObjectOptJSONObject2.optInt(C4676r.f13486c);
            c18073b.f66754P = jSONObjectOptJSONObject2.optString("mraid_u");
            if (i == 66 && !TextUtils.isEmpty(c18073b.f66779k)) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("dp_package", "");
                c18073b.f66753O = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    c18073b.f66752N = 3;
                } else {
                    Context contextM78225d = C19229g.m78213f().m78225d();
                    char[] cArr = AbstractC19247k.f70998a;
                    if (!TextUtils.isEmpty(strOptString2)) {
                        try {
                            if (contextM78225d.getPackageManager().getPackageInfo(strOptString2, 256) != null) {
                                i2 = 1;
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    c18073b.f66752N = i2;
                }
            }
            c18073b.f66755Q = jSONObjectOptJSONObject2.optString("adm");
            jSONObjectOptJSONObject2.optInt("cr_m", 1);
            int iOptInt = jSONObjectOptJSONObject2.optInt("img_w", 0);
            synchronized (c18073b) {
                c18073b.f66747I = iOptInt;
            }
            c18073b.m77074a(jSONObjectOptJSONObject2.optInt("img_h", 0));
            c18073b.f66749K = jSONObjectOptJSONObject2.optInt("video_w", 0);
            c18073b.f66750L = jSONObjectOptJSONObject2.optInt("video_h", 0);
            c18073b.f66759U = jSONObjectOptJSONObject2.optString("a_info", "");
            c18073b.f66760V = jSONObjectOptJSONObject2.optString("a_privacy", "");
            c18073b.f66758T = jSONObjectOptJSONObject2.optString("a_info_url", "");
            c18073b.f66764Z = jSONObjectOptJSONObject2.optString("fast_u", "");
            c18073b.f66763Y = jSONObjectOptJSONObject2.optString("market_u", "");
            c18073b.f66766a0 = jSONObjectOptJSONObject2.optString("d_c_u", "");
            c18073b.f66768b0 = jSONObjectOptJSONObject2.optString("om_ids", "");
            c18073b.f66772d0 = jSONObjectOptJSONObject2.optString("p_pkg", "");
            return c18073b;
        } catch (Throwable unused4) {
            return null;
        }
    }
}
