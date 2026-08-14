package p007cj.mobile;

import android.text.TextUtils;
import com.anythink.core.common.p115b.C4541e;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ck {

    /* JADX INFO: renamed from: _A */
    public Set<String> f578_A;

    /* JADX INFO: renamed from: _B */
    public Set<String> f579_B;

    /* JADX INFO: renamed from: _C */
    public Set<String> f580_C;

    /* JADX INFO: renamed from: _D */
    public Set<String> f581_D;

    /* JADX INFO: renamed from: _E */
    public Set<String> f582_E;

    /* JADX INFO: renamed from: _F */
    public Set<String> f583_F;

    /* JADX INFO: renamed from: _G */
    public Set<String> f584_G;

    /* JADX INFO: renamed from: _H */
    public Set<String> f585_H;

    /* JADX INFO: renamed from: _I */
    public Set<String> f586_I;

    /* JADX INFO: renamed from: _J */
    public Set<String> f587_J;

    /* JADX INFO: renamed from: _K */
    public Set<String> f588_K;

    /* JADX INFO: renamed from: _L */
    public String f589_L;

    /* JADX INFO: renamed from: _M */
    public int f590_M;

    /* JADX INFO: renamed from: _N */
    public int f591_N;

    /* JADX INFO: renamed from: _O */
    public int f592_O;

    /* JADX INFO: renamed from: _P */
    public int f593_P;

    /* JADX INFO: renamed from: _Q */
    public int f594_Q;

    /* JADX INFO: renamed from: _R */
    public int f595_R;

    /* JADX INFO: renamed from: _S */
    public List<String> f596_S;

    /* JADX INFO: renamed from: _a */
    public String f597_a;

    /* JADX INFO: renamed from: _b */
    public String f598_b;

    /* JADX INFO: renamed from: _c */
    public String f599_c;

    /* JADX INFO: renamed from: _d */
    public int f600_d;

    /* JADX INFO: renamed from: _e */
    public String f601_e;

    /* JADX INFO: renamed from: _f */
    public String f602_f;

    /* JADX INFO: renamed from: _g */
    public String f603_g;

    /* JADX INFO: renamed from: _h */
    public String f604_h;

    /* JADX INFO: renamed from: _i */
    public long f605_i;

    /* JADX INFO: renamed from: _j */
    public int f606_j;

    /* JADX INFO: renamed from: _k */
    public int f607_k;

    /* JADX INFO: renamed from: _l */
    public long f608_l;

    /* JADX INFO: renamed from: _m */
    public int f609_m;

    /* JADX INFO: renamed from: _p */
    public String f612_p;

    /* JADX INFO: renamed from: _q */
    public long f613_q;

    /* JADX INFO: renamed from: _r */
    public HashMap f614_r;

    /* JADX INFO: renamed from: _s */
    public HashMap f615_s;

    /* JADX INFO: renamed from: _t */
    public String f616_t;

    /* JADX INFO: renamed from: _u */
    public String f617_u;

    /* JADX INFO: renamed from: _v */
    public List<String> f618_v;

    /* JADX INFO: renamed from: _w */
    public String f619_w;

    /* JADX INFO: renamed from: _y */
    public int f621_y;

    /* JADX INFO: renamed from: _z */
    public Set<String> f622_z;

    /* JADX INFO: renamed from: _n */
    public HashMap f610_n = new HashMap();

    /* JADX INFO: renamed from: _o */
    public HashMap f611_o = new HashMap();

    /* JADX INFO: renamed from: _x */
    public List<String> f620_x = new ArrayList();

    /* JADX INFO: renamed from: _a */
    public static HashSet m521_a(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            hashSet.add(str);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: _a */
    public final void m522_a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("baseTracking");
        this.f589_L = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            try {
                this.f589_L = URLDecoder.decode("http%3A%2F%2Ft2.fancyapi.com%2F__ACTION__%3Fct%3D__CLIENTTYPE__%26dt%3D__DATA__%26mo%3D__OS__%26m11%3D__OAID__%26m1a%3D__ANDROIDID__%26m2%3D__IMEI__%26m5%3D__IDFA__%26m70%3D__CAID__%26tr%3D__REQUESTID__%26ver%3D0%26o%3D+", "UTF-8");
            } catch (Exception unused) {
            }
        }
        String strM523_b = m523_b("initTracking");
        if (!TextUtils.isEmpty(strM523_b)) {
            this.f602_f = strM523_b;
        }
        String strM523_b2 = m523_b("bidSelectedTracking");
        if (!TextUtils.isEmpty(strM523_b2)) {
            this.f583_F = m521_a(strM523_b2);
        }
        String strM523_b3 = m523_b("bidSucTracking");
        if (!TextUtils.isEmpty(strM523_b3)) {
            this.f582_E = m521_a(strM523_b3);
        }
        String strM523_b4 = m523_b("bidTracking");
        if (!TextUtils.isEmpty(strM523_b4)) {
            this.f622_z = m521_a(strM523_b4);
        }
        String strM523_b5 = m523_b("clickTracking");
        if (!TextUtils.isEmpty(strM523_b5)) {
            this.f579_B = m521_a(strM523_b5);
        }
        String strM523_b6 = m523_b("rewardTracking");
        if (!TextUtils.isEmpty(strM523_b6)) {
            this.f580_C = m521_a(strM523_b6);
        }
        String strM523_b7 = m523_b("dpTracking");
        if (!TextUtils.isEmpty(strM523_b7)) {
            this.f584_G = m521_a(strM523_b7);
        }
        String strM523_b8 = m523_b("errorTracking");
        if (!TextUtils.isEmpty(strM523_b8)) {
            this.f581_D = m521_a(strM523_b8);
        }
        String strM523_b9 = m523_b("impTracking");
        if (!TextUtils.isEmpty(strM523_b9)) {
            this.f578_A = m521_a(strM523_b9);
        }
        String strM523_b10 = m523_b("vpTracking");
        if (!TextUtils.isEmpty(strM523_b10)) {
            this.f585_H = m521_a(strM523_b10);
        }
        String strM523_b11 = m523_b("filterTracking");
        if (!TextUtils.isEmpty(strM523_b11)) {
            this.f586_I = m521_a(strM523_b11);
        }
        String strM523_b12 = m523_b("noticeBidLossTracking");
        if (!TextUtils.isEmpty(strM523_b12)) {
            this.f587_J = m521_a(strM523_b12);
        }
        String strM523_b13 = m523_b("noticeBidWinTracking");
        if (TextUtils.isEmpty(strM523_b13)) {
            return;
        }
        this.f588_K = m521_a(strM523_b13);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX INFO: renamed from: _b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m523_b(String str) {
        String str2;
        if (TextUtils.isEmpty(this.f589_L)) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            str.hashCode();
            switch (str) {
                case "dpTracking":
                    str2 = C13009t.f54756q;
                    break;
                case "rewardTracking":
                    str2 = "reward";
                    break;
                case "vpTracking":
                    str2 = "vp";
                    break;
                case "initTracking":
                    str2 = AtomString.ATOM_in;
                    break;
                case "bidSucTracking":
                    str2 = "s";
                    break;
                case "bidSelectedTracking":
                    str2 = "bs";
                    break;
                case "errorTracking":
                    str2 = C4541e.f11120a;
                    break;
                case "filterTracking":
                    str2 = AtomString.ATOM_EXT_filter;
                    break;
                case "impTracking":
                    str2 = "i";
                    break;
                case "clickTracking":
                    str2 = "c";
                    break;
                case "noticeBidLossTracking":
                    str2 = "noticeBidLoss";
                    break;
                case "bidTracking":
                    str2 = "b";
                    break;
                case "noticeBidWinTracking":
                    str2 = "noticeBidWin";
                    break;
            }
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return this.f589_L.replace("__ACTION__", str2);
    }

    /* JADX INFO: renamed from: _c */
    public final boolean m525_c(String str) {
        try {
            boolean zM524_b = m524_b(new JSONObject(str));
            if (zM524_b) {
                this.f597_a = str;
            }
            return zM524_b;
        } catch (JSONException e) {
            Logger.m1202d(e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m524_b(JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        int length;
        JSONArray jSONArrayNames2;
        int length2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WeexContainerFragment.KEY_CONFIG);
        if (jSONObjectOptJSONObject == null) {
            return true;
        }
        this.f598_b = jSONObject.optString("packageName");
        this.f600_d = jSONObject.optInt("mediaStatus", 0);
        this.f599_c = jSONObject.optString("vendorId");
        this.f601_e = jSONObjectOptJSONObject.optString("ptgApiUrl");
        this.f619_w = jSONObjectOptJSONObject.optString("wechatAppId");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("qaList");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            try {
                int length3 = jSONArrayOptJSONArray.length();
                if (length3 > 0) {
                    for (int i = 0; i < length3; i++) {
                        if (i < 10) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        this.f620_x = arrayList;
        this.f603_g = jSONObjectOptJSONObject.optString("policyVersion");
        this.f608_l = jSONObjectOptJSONObject.optLong("fetchInterval");
        this.f612_p = jSONObjectOptJSONObject.optString("rtbLogUrl");
        this.f613_q = jSONObjectOptJSONObject.optLong("rtbLogInterval");
        this.f604_h = jSONObjectOptJSONObject.optString("detectRule");
        this.f605_i = jSONObjectOptJSONObject.optLong("detectRuleInterval");
        this.f606_j = jSONObjectOptJSONObject.optInt("fdRule", 0);
        this.f607_k = jSONObjectOptJSONObject.optInt("qaNRTime", 0);
        this.f609_m = jSONObjectOptJSONObject.optInt("imageUpgrade", 0);
        this.f621_y = jSONObjectOptJSONObject.optInt("lessThanVc", 24);
        this.f617_u = jSONObjectOptJSONObject.optString("reportUrl");
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("hostWhiteList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            try {
                int length4 = jSONArrayOptJSONArray2.length();
                if (length4 > 0) {
                    for (int i2 = 0; i2 < length4; i2++) {
                        arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                    }
                }
            } catch (Exception unused2) {
            }
        }
        this.f618_v = arrayList2;
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("lisAct");
        if (jSONObjectOptJSONObject2 != null) {
            this.f591_N = jSONObjectOptJSONObject2.optInt("blin", 0);
            this.f590_M = jSONObjectOptJSONObject2.optInt("lin", 0);
            this.f594_Q = jSONObjectOptJSONObject2.optInt("slin", 0);
            this.f592_O = jSONObjectOptJSONObject2.optInt("linc", 0);
            this.f593_P = jSONObjectOptJSONObject2.optInt("lind", 0);
            this.f595_R = jSONObjectOptJSONObject2.optInt("delayLin", 60);
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("wlist");
            if (jSONArrayOptJSONArray3 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    arrayList3.add(jSONArrayOptJSONArray3.optString(i3));
                }
                this.f596_S = arrayList3;
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("whitelist");
            if (jSONArrayOptJSONArray4 != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray4.getJSONObject(i4);
                    if (jSONObject2 != null) {
                        _aw _awVarM424_a = new _aw().m424_a(jSONObject2);
                        if (_awVarM424_a.m425_a()) {
                            if (this.f610_n == null) {
                                this.f610_n = new LinkedHashMap();
                            }
                            this.f610_n.put(_awVarM424_a.f322_b, _awVarM424_a);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Logger.m1205e("parse white list error," + e.getMessage());
        }
        try {
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("blockPacket");
            if (jSONArrayOptJSONArray5 != null) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray5.getJSONObject(i5);
                    if (jSONObject3 != null) {
                        _aw _awVarM424_a2 = new _aw().m424_a(jSONObject3);
                        if (_awVarM424_a2.m425_a()) {
                            if (this.f611_o == null) {
                                this.f611_o = new LinkedHashMap();
                            }
                            this.f611_o.put(_awVarM424_a2.f322_b, _awVarM424_a2);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Logger.m1205e("parse block packets app list error," + e2.getMessage());
        }
        m522_a(jSONObjectOptJSONObject);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("appId");
            if (jSONObjectOptJSONObject3 != null && (jSONArrayNames2 = jSONObjectOptJSONObject3.names()) != null && (length2 = jSONArrayNames2.length()) > 0) {
                this.f614_r = new HashMap();
                for (int i6 = 0; i6 < length2; i6++) {
                    String strOptString = jSONArrayNames2.optString(i6);
                    this.f614_r.put(strOptString, jSONObjectOptJSONObject3.optString(strOptString));
                }
            }
        } catch (Exception unused3) {
        }
        try {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("appKey");
            if (jSONObjectOptJSONObject4 != null && (jSONArrayNames = jSONObjectOptJSONObject4.names()) != null && (length = jSONArrayNames.length()) > 0) {
                this.f615_s = new HashMap();
                for (int i7 = 0; i7 < length; i7++) {
                    String strOptString2 = jSONArrayNames.optString(i7);
                    this.f615_s.put(strOptString2, jSONObjectOptJSONObject4.optString(strOptString2));
                }
            }
        } catch (Exception unused4) {
        }
        try {
            this.f616_t = jSONObjectOptJSONObject.optString("pUrl", "");
        } catch (Exception unused5) {
        }
        return true;
    }
}
